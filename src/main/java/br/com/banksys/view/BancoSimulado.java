
package br.com.banksys.view;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BancoSimulado {

    public static class Atividade {
        public final String descricao;
        public final String valorFormatado;

        public Atividade(String descricao, String valorFormatado) {
            this.descricao = descricao;
            this.valorFormatado = valorFormatado;
        }
    }

    public static String usuarioNome = "Emanoel";
    public static String agencia = "0001";
    public static String conta = "12345-6";
    public static BigDecimal saldo = new BigDecimal("2450.00");
    public static final List<Atividade> atividades = new ArrayList<>();

    static {
        atividades.add(new Atividade("PIX recebido", "+ R$ 300,00"));
        atividades.add(new Atividade("Transferência", "- R$ 120,00"));
        atividades.add(new Atividade("Pagamento", "- R$ 45,00"));
    }

    public static boolean transferir(String tipo, String destino, BigDecimal valor) {
        if (destino == null || destino.trim().isEmpty() || valor == null) {
            return false;
        }
        if (valor.compareTo(BigDecimal.ZERO) <= 0 || saldo.compareTo(valor) < 0) {
            return false;
        }

        saldo = saldo.subtract(valor);
        String prefixo = "Pix".equalsIgnoreCase(tipo) ? "PIX enviado" : "Transferência";
        String desc = prefixo + " (" + destino.trim() + ")";
        String valorFmt = "- R$ " + valor.setScale(2).toString().replace('.', ',');
        atividades.add(0, new Atividade(desc, valorFmt));
        return true;
    }
}