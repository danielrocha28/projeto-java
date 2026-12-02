package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
    private List<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        if (conta != null && buscarConta(conta.getNumero()) == null) {
            contas.add(conta);
        }
    }

    public Conta buscarConta(int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }

    public void exibirBalancoTotal() {
        double total = 0.0;
        for (Conta c : contas) {
            total += c.getSaldo();
        }
        System.out.printf("=== Balanço Total (%s): R$ %.2f ===%n", this.nome, total);
    }

    public void listarContas() {
        System.out.printf("%n--- Extratos das Contas (%s) ---%n", this.nome);
        for (Conta c : contas) {
            c.imprimirExtrato();
        }
    }
}
