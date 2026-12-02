package school.sptech;

public class ContaMenorIdade extends ContaCorrente {
    private Cliente responsavel;
    private static final double LIMITE_MAXIMO_SALDO = 3000.00;
    private static final double LIMITE_SAQUE_UNICO = 500.00;

    public ContaMenorIdade(int numero, Cliente titular, Cliente responsavel, double saldoInicial) {
        super(numero, titular, saldoInicial, 0.0);
        this.responsavel = responsavel;
    }

    @Override
    public void depositar(double valor) {
        if (valor > 0 && (this.saldo + valor) <= LIMITE_MAXIMO_SALDO) {
            super.depositar(valor);
        } else {
            System.out.printf("Depósito bloqueado na Conta Menor %d: limite máximo de saldo de R$ %.2f excedido.%n",
                    getNumero(), LIMITE_MAXIMO_SALDO);
        }
    }

    @Override
    public boolean sacar(double valor) {
        if (valor > LIMITE_SAQUE_UNICO) {
            System.out.printf("Saque bloqueado na Conta Menor %d: valor excede o limite de R$ %.2f por operação.%n",
                    getNumero(), LIMITE_SAQUE_UNICO);
            return false;
        }
        return super.sacar(valor);
    }

    @Override
    public void imprimirExtrato() {
        System.out.printf("[CM] Conta: %d | Titular: %s | Responsável: %s | Saldo: R$ %.2f%n",
                getNumero(), getTitular().getNome(), this.responsavel.getNome(), this.saldo);
    }

    public Cliente getResponsavel() {
        return responsavel;
    }
}
