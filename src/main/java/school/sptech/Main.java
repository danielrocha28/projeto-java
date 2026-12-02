package school.sptech;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Banco Digital");

        Cliente cliente1 = new Cliente("Ana Silva", "111.222.333-44");
        Cliente cliente2 = new Cliente("Carlos Souza", "555.666.777-88");
        Cliente menor = new Cliente("Lucas Silva", "999.888.777-66");

        ContaCorrente cc1 = new ContaCorrente(1001, cliente1, 1000.00, 500.00);
        ContaPoupanca cp1 = new ContaPoupanca(2001, cliente2, 2000.00, 0.005);
        ContaMenorIdade cm1 = new ContaMenorIdade(3001, menor, cliente1, 1000.00);

        banco.adicionarConta(cc1);
        banco.adicionarConta(cp1);
        banco.adicionarConta(cm1);

        cc1.depositar(300.00);
        cc1.sacar(1400.00);

        cp1.aplicarRendimento();
        cp1.transferir(cc1, 400.00);

        cm1.depositar(1500.00);
        cm1.depositar(1000.00);
        cm1.sacar(600.00);
        cm1.sacar(300.00);

        banco.listarContas();
        banco.exibirBalancoTotal();
    }
}
