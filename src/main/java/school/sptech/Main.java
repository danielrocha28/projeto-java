package school.sptech;

import school.sptech.dao.TransacaoDao.RegistroTransacao;
import school.sptech.service.BancoService;

import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        BancoService service = new BancoService();

        try {
            Banco banco = service.inicializarBanco("Banco Digital");

            Cliente cliente1 = new Cliente("Ana Silva", "111.222.333-44");
            Cliente cliente2 = new Cliente("Carlos Souza", "555.666.777-88");
            Cliente menor = new Cliente("Lucas Silva", "999.888.777-66");

            Conta cc1 = service.registrarOuSincronizarConta(
                    banco, new ContaCorrente(1001, cliente1, 1000.00, 500.00));
            ContaPoupanca cp1 = (ContaPoupanca) service.registrarOuSincronizarConta(
                    banco, new ContaPoupanca(2001, cliente2, 2000.00, 0.005));
            Conta cm1 = service.registrarOuSincronizarConta(
                    banco, new ContaMenorIdade(3001, menor, cliente1, 1000.00));

            service.depositar(cc1, 300.00);
            service.sacar(cc1, 1400.00);

            service.aplicarRendimento(cp1);
            service.transferir(cp1, cc1, 400.00);

            service.depositar(cm1, 1500.00);
            service.depositar(cm1, 1000.00);
            service.sacar(cm1, 600.00);
            service.sacar(cm1, 300.00);

            // Recarrega do MySQL para confirmar que os saldos foram persistidos
            Banco bancoPersistido = service.carregarBancoDoMysql("Banco Digital");
            bancoPersistido.listarContas();
            bancoPersistido.exibirBalancoTotal();

            System.out.println("\n--- Últimas Transações no MySQL ---");
            List<RegistroTransacao> transacoes = service.listarUltimasTransacoes(10);
            for (RegistroTransacao t : transacoes) {
                String destino = t.numeroDestino() != null ? " -> conta " + t.numeroDestino() : "";
                System.out.printf("#%d [%s] Conta %d%s | Valor: R$ %.2f | Taxa: R$ %.2f | %s%n",
                        t.id(), t.tipo(), t.numeroConta(), destino, t.valor(), t.taxa(), t.descricao());
            }
        } catch (SQLException e) {
            System.err.println("Erro ao conectar ou persistir no MySQL: " + e.getMessage());
            System.err.println("Verifique se o serviço MySQL está ativo e ajuste db.user/db.password em src/main/resources/db.properties (ou variáveis DB_USER/DB_PASSWORD).");
        }
    }
}
