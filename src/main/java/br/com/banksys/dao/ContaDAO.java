package br.com.banksys.dao;

import br.com.banksys.config.ConexaoMySQL;
import br.com.banksys.model.Cliente;
import br.com.banksys.model.Conta;
import br.com.banksys.model.ContaCorrente;
import br.com.banksys.model.ContaPoupanca;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ContaDAO {

    private static final String SELECT_BASE =
        "SELECT c.id_conta, c.id_cliente, c.agencia, c.numero, c.tipo, c.saldo, c.chave_pix, " +
        "       cl.nome, cl.cpf, cl.contato, cl.email " +
        "FROM conta c " +
        "INNER JOIN cliente cl ON cl.id_cliente = c.id_cliente ";

    public Conta autenticar(String agencia, String numero, String senha) throws SQLException {
        String sql = SELECT_BASE +
            "WHERE c.agencia = ? AND c.numero = ? AND c.senha = ?";

        try (Connection conn = ConexaoMySQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, agencia.trim());
            ps.setString(2, numero.trim());
            ps.setString(3, senha);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearConta(rs);
                }
            }
        }
        return null;
    }

    public Conta buscarPorChavePix(String chavePix) throws SQLException {
        String sql = SELECT_BASE + "WHERE c.chave_pix = ?";

        try (Connection conn = ConexaoMySQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, chavePix.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearConta(rs);
                }
            }
        }
        return null;
    }

    public Conta buscarPorAgenciaENumero(String agencia, String numero) throws SQLException {
        String sql = SELECT_BASE + "WHERE c.agencia = ? AND c.numero = ?";

        try (Connection conn = ConexaoMySQL.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, agencia.trim());
            ps.setString(2, numero.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearConta(rs);
                }
            }
        }
        return null;
    }

    public void atualizarSaldo(Connection conn, int idConta, BigDecimal novoSaldo) throws SQLException {
        String sql = "UPDATE conta SET saldo = ? WHERE id_conta = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, novoSaldo);
            ps.setInt(2, idConta);
            int afetadas = ps.executeUpdate();
            if (afetadas == 0) {
                throw new SQLException("Conta não encontrada para atualizar saldo: " + idConta);
            }
        }
    }

    private Conta mapearConta(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente(
            rs.getInt("id_cliente"),
            rs.getString("nome"),
            rs.getString("cpf"),
            rs.getString("contato"),
            rs.getString("email")
        );

        int numero = parseIntSeguro(rs.getString("numero"));
        int agencia = parseIntSeguro(rs.getString("agencia"));
        double saldo = rs.getDouble("saldo");
        String tipo = rs.getString("tipo");

        Conta conta;
        if ("POUPANCA".equalsIgnoreCase(tipo)) {
            conta = new ContaPoupanca(numero, agencia, saldo, cliente, 0.0, 1);
        } else {
            conta = new ContaCorrente(numero, agencia, saldo, cliente, 0.0, 0.0);
        }

        cliente.adicionarConta(conta);
        return conta;
    }

    private int parseIntSeguro(String valor) {
        if (valor == null) {
            return 0;
        }
        String digitos = valor.replaceAll("\\D+", "");
        if (digitos.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(digitos);
    }
    public int buscarIdConta(String agencia, String numero) throws java.sql.SQLException {
    String sql = "SELECT id_conta FROM conta WHERE agencia = ? AND numero = ?";
    try (java.sql.Connection conn = ConexaoMySQL.getConnection();
         java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, agencia.trim());
        ps.setString(2, numero.trim());
        try (java.sql.ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("id_conta");
            }
        }
    }
    return -1;
}
    public boolean transferir(
        String agenciaOrigem,
        String numeroOrigem,
        String modoAtual,
        String destino,
        java.math.BigDecimal valor
) throws java.sql.SQLException {
        if (valor == null || valor.compareTo(java.math.BigDecimal.ZERO) <= 0) {
    return false;

    }

    

    String agenciaDestino = agenciaOrigem;
    String numeroDestino = destino.trim();
    if (numeroDestino.contains(";")) {
        String[] partes = numeroDestino.split(";", 2);
        agenciaDestino = partes[0].trim();
        numeroDestino = partes[1].trim();
    } else if (numeroDestino.contains("-")) {
        // Opcional: se não usares hífen no número da conta, ajusta conforme o teu padrão
    }

    String tipoTx = (modoAtual != null && modoAtual.toUpperCase().contains("PIX"))
            ? "PIX"
            : "TRANSFERENCIA";

    String sqlBuscaConta = "SELECT id_conta, saldo FROM conta WHERE agencia = ? AND numero = ? FOR UPDATE";
    String sqlAtualizaSaldo = "UPDATE conta SET saldo = ? WHERE id_conta = ?";
    String sqlInsereTx = "INSERT INTO transacao (tipo, valor, conta_origem_id, conta_destino_id) VALUES (?, ?, ?, ?)";

    try (java.sql.Connection conn = ConexaoMySQL.getConnection()) {
        conn.setAutoCommit(false);
        try {
            int idOrigem = -1;
            java.math.BigDecimal saldoOrigem = null;

            try (java.sql.PreparedStatement ps = conn.prepareStatement(sqlBuscaConta)) {
                ps.setString(1, agenciaOrigem);
                ps.setString(2, numeroOrigem);
                try (java.sql.ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        conn.rollback();
                        return false;
                    }
                    idOrigem = rs.getInt("id_conta");
                    saldoOrigem = rs.getBigDecimal("saldo");
                }
            }

            int idDestino = -1;
            java.math.BigDecimal saldoDestino = null;

            try (java.sql.PreparedStatement ps = conn.prepareStatement(sqlBuscaConta)) {
                ps.setString(1, agenciaDestino);
                ps.setString(2, numeroDestino);
                try (java.sql.ResultSet rs = ps.executeQuery()) {
                   if (rs.next()) {
                    idDestino = rs.getInt("id_conta");
                    saldoDestino = rs.getBigDecimal("saldo");
                   }
                }
            }
            if (idDestino == -1 && "PIX".equals(modoAtual)) {
    String sqlPorPix = "SELECT id_conta, saldo FROM conta WHERE chave_pix = ? FOR UPDATE";
    try (java.sql.PreparedStatement ps = conn.prepareStatement(sqlPorPix)) {
        ps.setString(1, destino.trim());
        try (java.sql.ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                idDestino = rs.getInt("id_conta");
                saldoDestino = rs.getBigDecimal("saldo");
            }
        }
    }
}

if (idDestino == -1) {
    conn.rollback();
    return false;
}
            

            if (idOrigem == idDestino || saldoOrigem.compareTo(valor) < 0) {
                conn.rollback();
                return false;
            }

            try (java.sql.PreparedStatement ps = conn.prepareStatement(sqlAtualizaSaldo)) {
                ps.setBigDecimal(1, saldoOrigem.subtract(valor));
                ps.setInt(2, idOrigem);
                ps.executeUpdate();

                ps.setBigDecimal(1, saldoDestino.add(valor));
                ps.setInt(2, idDestino);
                ps.executeUpdate();
            }

            try (java.sql.PreparedStatement ps = conn.prepareStatement(sqlInsereTx)) {
                ps.setString(1, tipoTx);
                ps.setBigDecimal(2, valor);
                ps.setInt(3, idOrigem);
                ps.setInt(4, idDestino);
                ps.executeUpdate();
            }

            conn.commit();
            return true;
        } catch (java.sql.SQLException ex) {
            conn.rollback();
            throw ex;
        } finally {
            conn.setAutoCommit(true);
        }
    }
}
}