package dafaultpackage;

import java.util.ArrayList;
import java.util.List;

public class Banco {

    private String nome;
    private List<Cliente> clientes;

    public Banco(String nome) {
        this.nome = nome;
        this.clientes = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public void adicionarCliente(String nome, int idade) {
        Cliente novoCliente = new Cliente(nome, idade);
        clientes.add(novoCliente);
        System.out.println("Cliente " + nome + " adicionado com sucesso.");
    }


    public void imprimirClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Não há clientes cadastrados no momento.");
        } else {
            System.out.println("--- Lista de Clientes do " + this.nome + " ---");
            for (int i = 0; i < clientes.size(); i++) {
                Cliente cliente = clientes.get(i);
                System.out.println((i + 1) + ". Nome: " + cliente.getNome() + ", Idade: " + cliente.getIdade());
            }
            System.out.println("------------------------------------------");
        }
    }
}
