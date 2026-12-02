package school.sptech;

public abstract class Conta {
    private int numero;
    private Cliente titular;
    protected double saldo;

    public Conta(int numero, Cliente titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.printf("Depósito de R$ %.2f realizado na conta %d.%n", valor, this.numero);
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public abstract boolean sacar(double valor);

    public boolean transferir(Conta destino, double valor) {
        if (destino == null) {
            System.out.println("Conta de destino inválida.");
            return false;
        }
        if (this.sacar(valor)) {
            destino.depositar(valor);
            System.out.printf("Transferência de R$ %.2f da conta %d para a conta %d concluída.%n", valor, this.numero, destino.getNumero());
            return true;
        }
        System.out.printf("Falha na transferência da conta %d: saldo/limite insuficiente.%n", this.numero);
        return false;
    }

    public void imprimirExtrato() {
        System.out.printf("Conta: %d | Titular: %s (CPF: %s) | Saldo: R$ %.2f%n",
                this.numero, this.titular.getNome(), this.titular.getCpf(), this.saldo);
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
}
