
package br.com.banksys.model;

public class ContaPoupanca extends Conta {
    private double taxaRendimento;
    private int diaAniversario;

    public ContaPoupanca(int numero, int agencia, double saldoInicial, Cliente titular,
                         double taxaRendimento, int diaAniversario) {
        super(numero, agencia, saldoInicial, "POUPANCA", titular);
        this.taxaRendimento = taxaRendimento;
        this.diaAniversario = diaAniversario;
    }

    public void aplicarRendimento() {
        double rendimento = consultarSaldo() * taxaRendimento;
        if (rendimento > 0) {
            depositar(rendimento);
        }
    }
}