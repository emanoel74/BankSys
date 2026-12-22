
package br.com.banksys.model;

import java.time.LocalDateTime;

public class Transacao {
    private int idTransacao;
    private String tipo;
    private double valor;
    private LocalDateTime dataHora;
    private Conta contaOrigem;
    private Conta contaDestino;

    public Transacao(int idTransacao, String tipo, double valor, Conta contaOrigem, Conta contaDestino) {
        this.idTransacao = idTransacao;
        this.tipo = tipo;
        this.valor = valor;
        this.dataHora = LocalDateTime.now();
        this.contaOrigem = contaOrigem;
        this.contaDestino = contaDestino;
    }

    public String gerarComprovante() {
        String origem = (contaOrigem != null) ? String.valueOf(contaOrigem.getNumero()) : "-";
        String destino = (contaDestino != null) ? String.valueOf(contaDestino.getNumero()) : "-";
        return "TX#" + idTransacao + " | " + tipo + " | R$ " + String.format("%.2f", valor)
                + " | " + origem + " -> " + destino + " | " + dataHora;
    }
}