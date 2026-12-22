
package br.com.banksys.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private int id;
    private String nome;
    private String cpf;
    private String contato;
    private String email;
    private List<Conta> contas = new ArrayList<>();

    public Cliente(int id, String nome, String cpf, String contato, String email) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.contato = contato;
        this.email = email;
    }

    public void adicionarConta(Conta conta) {
        if (conta != null && !contas.contains(conta)) {
            contas.add(conta);
        }
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getContato() { return contato; }
    public String getEmail() { return email; }
    public List<Conta> getContas() { return contas; }
}