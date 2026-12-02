package school.sptech;

public class ContaCorrente extends Conta {
    public static final double TAXA_SAQUE = 2.50;
    private double limiteChequeEspecial;

    public ContaCorrente(int numero, Cliente titular, double saldoInicial, double limiteChequeEspecial) {
        super(numero, titular, saldoInicial);
        if (limiteChequeEspecial < 0) {
            throw new IllegalArgumentException("Limite de cheque especial não pode ser negativo.");
        }
        if (saldoInicial < -limiteChequeEspecial) {
            throw new IllegalArgumentException("Saldo inicial não pode ultrapassar o limite do cheque especial.");
        }
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
            return false;
        }

        double valorTotal = valor + TAXA_SAQUE;
        if (this.saldo + this.limiteChequeEspecial >= valorTotal) {
            this.saldo -= valorTotal;
            System.out.printf("Saque de R$ %.2f (+ R$ %.2f de taxa) na CC %d.%n", valor, TAXA_SAQUE, getNumero());
            return true;
        }

        System.out.printf("Saldo e limite insuficientes na CC %d.%n", getNumero());
        return false;
    }

    @Override
    public TipoConta getTipoConta() {
        return TipoConta.CORRENTE;
    }

    @Override
    public void imprimirExtrato() {
        System.out.printf("[CC] Conta: %d | Titular: %s | Saldo: R$ %.2f | Limite Cheque Especial: R$ %.2f%n",
                getNumero(), getTitular().getNome(), this.saldo, this.limiteChequeEspecial);
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }
}
