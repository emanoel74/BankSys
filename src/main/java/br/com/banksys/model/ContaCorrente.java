package br.com.banksys.model;

public class ContaCorrente extends Conta {
    private double limiteChequeEspecial;
    private double taxaManutencao;

    public ContaCorrente(int numero, int agencia, double saldoInicial, Cliente titular,
                         double limiteChequeEspecial, double taxaManutencao) {
        super(numero, agencia, saldoInicial, "CORRENTE", titular);
        this.limiteChequeEspecial = limiteChequeEspecial;
        this.taxaManutencao = taxaManutencao;
    }

    public void cobrarTaxa() {
        sacar(taxaManutencao);
    }
}