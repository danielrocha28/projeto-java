package school.sptech;

import java.util.Objects;

public abstract class Conta {
    private Long id;
    private int numero;
    private Cliente titular;
    protected double saldo;

    public Conta(int numero, Cliente titular, double saldoInicial) {
        if (numero <= 0) {
            throw new IllegalArgumentException("Número da conta deve ser positivo.");
        }
        this.numero = numero;
        this.titular = Objects.requireNonNull(titular, "Titular da conta é obrigatório.");
        this.saldo = saldoInicial;
    }

    public boolean depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.printf("Depósito de R$ %.2f realizado na conta %d.%n", valor, this.numero);
            return true;
        }
        System.out.println("Valor de depósito inválido.");
        return false;
    }

    public abstract boolean sacar(double valor);

    public abstract TipoConta getTipoConta();

    public boolean transferir(Conta destino, double valor) {
        if (destino == null || destino.getNumero() == this.numero) {
            System.out.println("Conta de destino inválida.");
            return false;
        }
        if (valor <= 0) {
            System.out.println("Valor de transferência inválido.");
            return false;
        }
        if (this.sacar(valor)) {
            if (destino.depositar(valor)) {
                System.out.printf("Transferência de R$ %.2f da conta %d para a conta %d concluída.%n",
                        valor, this.numero, destino.getNumero());
                return true;
            }
            // Estorna se o depósito no destino for bloqueado (ex: limite máximo em ContaMenorIdade)
            this.saldo += valor;
            System.out.printf("Transferência cancelada: conta de destino %d recusou o depósito.%n", destino.getNumero());
            return false;
        }
        System.out.printf("Falha na transferência da conta %d: saldo/limite insuficiente.%n", this.numero);
        return false;
    }

    public void imprimirExtrato() {
        System.out.printf("Conta: %d | Titular: %s (CPF: %s) | Saldo: R$ %.2f%n",
                this.numero, this.titular.getNome(), this.titular.getCpf(), this.saldo);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
