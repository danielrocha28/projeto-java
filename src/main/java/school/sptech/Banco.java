package school.sptech;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Banco {
    private Long id;
    private String nome;
    private List<Conta> contas;

    public Banco(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do banco é obrigatório.");
        }
        this.nome = nome.trim();
        this.contas = new ArrayList<>();
    }

    public boolean adicionarConta(Conta conta) {
        if (conta != null && buscarConta(conta.getNumero()) == null) {
            contas.add(conta);
            return true;
        }
        return false;
    }

    public Conta buscarConta(int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }

    public double calcularBalancoTotal() {
        double total = 0.0;
        for (Conta c : contas) {
            total += c.getSaldo();
        }
        return total;
    }

    public void exibirBalancoTotal() {
        System.out.printf("=== Balanço Total (%s): R$ %.2f ===%n", this.nome, calcularBalancoTotal());
    }

    public void listarContas() {
        System.out.printf("%n--- Extratos das Contas (%s) ---%n", this.nome);
        for (Conta c : contas) {
            c.imprimirExtrato();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public List<Conta> getContas() {
        return Collections.unmodifiableList(contas);
    }
}
