package school.sptech;

public class ContaPoupanca extends Conta {
    private double taxaRendimento;

    public ContaPoupanca(int numero, Cliente titular, double saldoInicial, double taxaRendimento) {
        super(numero, titular, saldoInicial);
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("Saldo inicial da poupança não pode ser negativo.");
        }
        if (taxaRendimento < 0) {
            throw new IllegalArgumentException("Taxa de rendimento não pode ser negativa.");
        }
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
            return false;
        }

        if (this.saldo >= valor) {
            this.saldo -= valor;
            System.out.printf("Saque de R$ %.2f na CP %d.%n", valor, getNumero());
            return true;
        }

        System.out.printf("Saldo insuficiente na CP %d.%n", getNumero());
        return false;
    }

    public double aplicarRendimento() {
        if (this.saldo > 0) {
            double rendimento = this.saldo * this.taxaRendimento;
            this.saldo += rendimento;
            System.out.printf("Rendimento de R$ %.2f aplicado na CP %d.%n", rendimento, getNumero());
            return rendimento;
        }
        return 0.0;
    }

    @Override
    public TipoConta getTipoConta() {
        return TipoConta.POUPANCA;
    }

    @Override
    public void imprimirExtrato() {
        System.out.printf("[CP] Conta: %d | Titular: %s | Saldo: R$ %.2f | Taxa Rendimento: %.2f%%%n",
                getNumero(), getTitular().getNome(), this.saldo, this.taxaRendimento * 100);
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }
}
