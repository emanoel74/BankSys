package br.com.banksys.main;

import br.com.banksys.model.*;

public class Main {
    public static void main(String[] args) {
        Cliente ana = new Cliente(1, "Ana Silva", "11122233344", "11999999999", "ana@email.com");
        Cliente bruno = new Cliente(2, "Bruno Costa", "55566677788", "11988888888", "bruno@email.com");

        ContaCorrente contaAna = new ContaCorrente(1001, 1, 1500.0, ana, 500.0, 15.0);
        ContaPoupanca contaBruno = new ContaPoupanca(2002, 1, 800.0, bruno, 0.01, 10);

        boolean ok = contaAna.transferir(contaBruno, 200.0);
        System.out.println("Transferência realizada? " + ok);
        System.out.println("Saldo Ana: R$ " + contaAna.consultarSaldo());
        System.out.println("Saldo Bruno: R$ " + contaBruno.consultarSaldo());

        for (Transacao t : contaAna.gerarExtrato()) {
            System.out.println(t.gerarComprovante());
        }
    }
}
