package br.com.banksys.dao;

import br.com.banksys.config.ConexaoMySQL;
import br.com.banksys.model.Conta;
import br.com.banksys.model.Transacao;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class TransacaoDAO {

    private final ContaDAO contaDAO = new ContaDAO();

    public Transacao registrarTransferenciaOuPix(
            int idContaOrigem,
            Conta contaOrigem,
            int idContaDestino,
            Conta contaDestino,
            BigDecimal valor,
            String tipo,
            String descricao) throws SQLException {

        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor da operação deve ser maior que zero.");
        }
        if (idContaOrigem == idContaDestino) {
            throw new IllegalArgumentException("A conta de origem e destino não podem ser iguais.");
        }

        String sqlSaldo = "SELECT saldo FROM conta WHERE id_conta = ? FOR UPDATE";
        String sqlInsert =
            "INSERT INTO transacao (id_conta_origem, id_conta_destino, tipo, valor, descricao, data_hora) " +
            "VALUES (?, ?, ?, ?, ?, NOW())";

        Connection conn = null;
        try {
            conn = ConexaoMySQL.getConnection();
            conn.setAutoCommit(false);

            BigDecimal saldoOrigem = consultarSaldoParaAtualizar(conn, sqlSaldo, idContaOrigem);
            BigDecimal saldoDestino = consultarSaldoParaAtualizar(conn, sqlSaldo, idContaDestino);

            if (saldoOrigem.compareTo(valor) < 0) {
                throw new SQLException("Saldo insuficiente na conta de origem.");
            }

            BigDecimal novoSaldoOrigem = saldoOrigem.subtract(valor);
            BigDecimal novoSaldoDestino = saldoDestino.add(valor);

            contaDAO.atualizarSaldo(conn, idContaOrigem, novoSaldoOrigem);
            contaDAO.atualizarSaldo(conn, idContaDestino, novoSaldoDestino);

            int idTransacao = 0;
            try (PreparedStatement ps = conn.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, idContaOrigem);
                ps.setInt(2, idContaDestino);
                ps.setString(3, tipo);
                ps.setBigDecimal(4, valor);
                if (descricao == null || descricao.isBlank()) {
                    ps.setNull(5, Types.VARCHAR);
                } else {
                    ps.setString(5, descricao.trim());
                }

                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        idTransacao = rs.getInt(1);
                    }
                }
            }

            conn.commit();

            return new Transacao(
                idTransacao,
                tipo,
                valor.doubleValue(),
                contaOrigem,
                contaDestino
            );
        } catch (SQLException | RuntimeException ex) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackEx) {
                    ex.addSuppressed(rollbackEx);
                }
            }
            throw ex;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException closeEx) {
                    // Ignora falha ao repor autoCommit no fecho
                }
            }
        }
    }

    public List<Transacao> listarRecentesPorConta(int idConta, int limite, Conta contaReferencia) throws SQLException {
        String sql =
    "SELECT id_transacao, conta_origem_id, conta_destino_id, tipo, valor, data_hora " +
    "FROM transacao " +
    "WHERE conta_origem_id = ? OR conta_destino_id = ? " +
    "ORDER BY data_hora DESC, id_transacao DESC " +
    "LIMIT ?";

        List<Transacao> lista = new ArrayList<>();
        try (Connection conn = ConexaoMySQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idConta);
            ps.setInt(2, idConta);
            ps.setInt(3, Math.max(1, limite));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int idTx = rs.getInt("id_transacao");
                   int origemId = rs.getInt("conta_origem_id");
                   int destinoId = rs.getInt("conta_destino_id");
                    String tipo = rs.getString("tipo");
                    double valor = rs.getDouble("valor");

                    Conta origem = (origemId == idConta) ? contaReferencia : null;
                    Conta destino = (destinoId == idConta) ? contaReferencia : null;

                    lista.add(new Transacao(idTx, tipo, valor, origem, destino));
                }
            }
        }
        return lista;
    }

    private BigDecimal consultarSaldoParaAtualizar(Connection conn, String sql, int idConta) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idConta);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBigDecimal("saldo");
                }
            }
        }
        throw new SQLException("Conta não encontrada: " + idConta);
    }
}