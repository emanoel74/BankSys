package br.com.banksys.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Conta {
    private int numero;
    private int agencia;
    private double saldo;
    private String tipo;
    private Cliente titular;
    private List<Transacao> transacoes = new ArrayList<>();

    public Conta(int numero, int agencia, double saldoInicial, String tipo, Cliente titular) {
        this.numero = numero;
        this.agencia = agencia;
        this.saldo = saldoInicial;
        this.tipo = tipo;
        this.titular = titular;
        if (titular != null) {
            titular.adicionarConta(this);
        }
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            transacoes.add(new Transacao(transacoes.size() + 1, "DEPOSITO", valor, null, this));
        }
    }

    public boolean sacar(double valor) {
        if (valor <= 0 || valor > saldo) {
            return false;
        }
        saldo -= valor;
        transacoes.add(new Transacao(transacoes.size() + 1, "SAQUE", valor, this, null));
        return true;
    }

    public double consultarSaldo() {
        return saldo;
    }

    public boolean transferir(Conta destino, double valor) {
        if (destino == null || destino == this || valor <= 0 || valor > saldo) {
            return false;
        }
        saldo -= valor;
        destino.saldo += valor;
        Transacao tx = new Transacao(transacoes.size() + 1, "TRANSFERENCIA/PIX", valor, this, destino);
        transacoes.add(tx);
        destino.transacoes.add(tx);
        return true;
    }

    public List<Transacao> gerarExtrato() {
        return transacoes;
    }

    public int getNumero() { return numero; }
    public int getAgencia() { return agencia; }
    public String getTipo() { return tipo; }
    public Cliente getTitular() { return titular; }
}