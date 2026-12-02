package school.sptech;

import java.util.Objects;

public class ContaMenorIdade extends ContaCorrente {
    public static final double LIMITE_MAXIMO_SALDO = 3000.00;
    public static final double LIMITE_SAQUE_UNICO = 500.00;
    private Cliente responsavel;

    public ContaMenorIdade(int numero, Cliente titular, Cliente responsavel, double saldoInicial) {
        super(numero, titular, saldoInicial, 0.0);
        this.responsavel = Objects.requireNonNull(responsavel, "Responsável legal é obrigatório.");
        if (responsavel.equals(titular)) {
            throw new IllegalArgumentException("O responsável legal deve ser diferente do titular menor de idade.");
        }
        if (saldoInicial < 0 || saldoInicial > LIMITE_MAXIMO_SALDO) {
            throw new IllegalArgumentException("Saldo inicial deve estar entre R$ 0,00 e R$ %.2f.".formatted(LIMITE_MAXIMO_SALDO));
        }
    }

    @Override
    public boolean depositar(double valor) {
        if (valor > 0 && (this.saldo + valor) <= LIMITE_MAXIMO_SALDO) {
            return super.depositar(valor);
        }
        System.out.printf("Depósito bloqueado na Conta Menor %d: limite máximo de saldo de R$ %.2f excedido.%n",
                getNumero(), LIMITE_MAXIMO_SALDO);
        return false;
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
    public TipoConta getTipoConta() {
        return TipoConta.MENOR_IDADE;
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
