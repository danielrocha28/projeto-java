# Sistema Bancário — Documentação

Projeto Java (`school.sptech:projeto-java`) que modela um sistema bancário orientado a objetos com diferentes tipos de conta, regras de saque, depósito, transferência, rendimento e consolidação de extratos.

---

## Diagrama de Classes

> Também disponível em formato visual interativo no arquivo [`diagrama-classes.html`](./diagrama-classes.html).

```mermaid
classDiagram
    class Banco {
        - nome: String
        - contas: List~Conta~
        + Banco(nome: String)
        + adicionarConta(conta: Conta): void
        + buscarConta(numero: int): Conta
        + exibirBalancoTotal(): void
        + listarContas(): void
    }

    class Conta {
        <<abstract>>
        - numero: int
        - titular: Cliente
        # saldo: double
        + Conta(numero: int, titular: Cliente, saldoInicial: double)
        + depositar(valor: double): void
        + sacar(valor: double)* boolean
        + transferir(destino: Conta, valor: double): boolean
        + imprimirExtrato(): void
        + getNumero(): int
        + getTitular(): Cliente
        + getSaldo(): double
    }

    class Cliente {
        - nome: String
        - cpf: String
        + Cliente(nome: String, cpf: String)
        + getNome(): String
        + getCpf(): String
    }

    class ContaCorrente {
        - limiteChequeEspecial: double
        - TAXA_SAQUE: double$ = 2.50
        + ContaCorrente(numero: int, titular: Cliente, saldoInicial: double, limiteChequeEspecial: double)
        + sacar(valor: double): boolean
        + imprimirExtrato(): void
        + getLimiteChequeEspecial(): double
    }

    class ContaPoupanca {
        - taxaRendimento: double
        + ContaPoupanca(numero: int, titular: Cliente, saldoInicial: double, taxaRendimento: double)
        + sacar(valor: double): boolean
        + aplicarRendimento(): void
        + imprimirExtrato(): void
        + getTaxaRendimento(): double
    }

    class ContaMenorIdade {
        - responsavel: Cliente
        - LIMITE_MAXIMO_SALDO: double$ = 3000.00
        - LIMITE_SAQUE_UNICO: double$ = 500.00
        + ContaMenorIdade(numero: int, titular: Cliente, responsavel: Cliente, saldoInicial: double)
        + depositar(valor: double): void
        + sacar(valor: double): boolean
        + imprimirExtrato(): void
        + getResponsavel(): Cliente
    }

    Banco "1" o-- "0..*" Conta : contas
    Conta "0..*" o-- "1" Cliente : titular
    Conta <|-- ContaCorrente
    Conta <|-- ContaPoupanca
    ContaCorrente <|-- ContaMenorIdade
    ContaMenorIdade "0..*" o-- "1" Cliente : responsavel
```

---

## Classe `Cliente`

A classe representa um cliente (titular ou responsável legal) e possui os atributos privados `nome` (`String`) e `cpf` (`String`).

Possui o construtor `Cliente(String nome, String cpf)` para inicializar os dois atributos e apenas métodos de leitura (getters):

- `getNome()`
  - Retorna o nome do cliente (`String`).
- `getCpf()`
  - Retorna o CPF do cliente (`String`).

---

## Classe `Conta` (abstrata)

Classe base abstrata (`abstract`) que define os dados e comportamentos comuns das contas bancárias.

Possui os atributos privados `numero` (`int`) e `titular` (`Cliente`), além do atributo protegido (`protected`) `saldo` (`double`), acessível diretamente pelas subclasses.

O construtor `Conta(int numero, Cliente titular, double saldoInicial)` recebe e inicializa os três atributos.

### Métodos

- `depositar(double valor)`
  - Verifica se `valor > 0`.
  - Se positivo, soma `valor` ao `saldo` e exibe a confirmação do depósito no console.
  - Caso contrário, exibe `"Valor de depósito inválido."`.
- `sacar(double valor)` *(abstrato)*
  - Método `abstract` que retorna `boolean`, obrigando cada subclasse a implementar sua própria regra de saque.
- `transferir(Conta destino, double valor)`
  - Verifica se `destino == null`; caso seja nulo, exibe `"Conta de destino inválida."` e retorna `false`.
  - Tenta realizar o saque na conta de origem chamando `this.sacar(valor)`.
  - Se o saque for bem-sucedido, chama `destino.depositar(valor)`, exibe a confirmação da transferência e retorna `true`.
  - Caso contrário, exibe mensagem de falha por saldo/limite insuficiente e retorna `false`.
- `imprimirExtrato()`
  - Exibe no console o número da conta, o nome e CPF do `titular` e o `saldo` formatado.
- `getNumero()`, `getTitular()`, `getSaldo()`
  - Retornam respectivamente `numero` (`int`), `titular` (`Cliente`) e `saldo` (`double`).

---

## Classe `ContaCorrente`

Herda de `Conta` e representa uma conta corrente com limite de cheque especial e cobrança de taxa por saque.

Possui o atributo privado `limiteChequeEspecial` (`double`) e a constante estática privada `TAXA_SAQUE` (`double`) fixada em `2.50`.

O construtor `ContaCorrente(int numero, Cliente titular, double saldoInicial, double limiteChequeEspecial)` repassa os dados básicos para `super(...)` e inicializa `limiteChequeEspecial`.

### Métodos

- `sacar(double valor)` *(sobrescrito)*
  - Se `valor <= 0`, exibe `"Valor de saque inválido."` e retorna `false`.
  - Calcula `valorTotal = valor + TAXA_SAQUE` (`valor + 2.50`).
  - Se `saldo + limiteChequeEspecial >= valorTotal`, subtrai `valorTotal` do `saldo`, exibe a confirmação informando o valor e a taxa, e retorna `true`.
  - Caso contrário, exibe mensagem de saldo e limite insuficientes e retorna `false`.
- `imprimirExtrato()` *(sobrescrito)*
  - Exibe o extrato no formato `[CC]` contendo número da conta, nome do titular, `saldo` e `limiteChequeEspecial`.
- `getLimiteChequeEspecial()`
  - Retorna `limiteChequeEspecial` (`double`).

---

## Classe `ContaPoupanca`

Herda de `Conta` e representa uma conta poupança com aplicação de rendimento percentual sobre o saldo.

Possui o atributo privado `taxaRendimento` (`double`).

O construtor `ContaPoupanca(int numero, Cliente titular, double saldoInicial, double taxaRendimento)` inicializa a superclasse via `super(...)` e define `taxaRendimento`.

### Métodos

- `sacar(double valor)` *(sobrescrito)*
  - Se `valor <= 0`, exibe `"Valor de saque inválido."` e retorna `false`.
  - Se `saldo >= valor`, subtrai `valor` do `saldo` (sem cobrança de taxa), exibe a confirmação e retorna `true`.
  - Caso contrário, exibe mensagem de saldo insuficiente e retorna `false`.
- `aplicarRendimento()`
  - Se `saldo > 0`, calcula `rendimento = saldo * taxaRendimento`, soma ao `saldo` e exibe o valor do rendimento aplicado.
- `imprimirExtrato()` *(sobrescrito)*
  - Exibe o extrato no formato `[CP]` contendo número da conta, nome do titular, `saldo` e `taxaRendimento * 100` em porcentagem.
- `getTaxaRendimento()`
  - Retorna `taxaRendimento` (`double`).

---

## Classe `ContaMenorIdade`

Herda de `ContaCorrente` e representa uma conta voltada a titulares menores de idade, vinculada a um responsável legal, sem cheque especial e com limites operacionais.

Possui o atributo privado `responsavel` (`Cliente`) e as constantes estáticas privadas:
- `LIMITE_MAXIMO_SALDO` (`double`) = `3000.00`
- `LIMITE_SAQUE_UNICO` (`double`) = `500.00`

O construtor `ContaMenorIdade(int numero, Cliente titular, Cliente responsavel, double saldoInicial)` chama `super(numero, titular, saldoInicial, 0.0)` (zerando o cheque especial) e inicializa `responsavel`.

### Métodos

- `depositar(double valor)` *(sobrescrito)*
  - Permite o depósito via `super.depositar(valor)` somente se `valor > 0` e `(saldo + valor) <= LIMITE_MAXIMO_SALDO` (`3000.00`).
  - Caso contrário, bloqueia a operação informando que o limite máximo de saldo foi excedido.
- `sacar(double valor)` *(sobrescrito)*
  - Se `valor > LIMITE_SAQUE_UNICO` (`500.00`), bloqueia a operação informando o limite por saque e retorna `false`.
  - Caso contrário, delega para `super.sacar(valor)` (mantendo a validação de valor positivo e a cobrança de `TAXA_SAQUE = 2.50` de `ContaCorrente`).
- `imprimirExtrato()` *(sobrescrito)*
  - Exibe o extrato no formato `[CM]` contendo número da conta, nome do titular, nome do `responsavel` e `saldo`.
- `getResponsavel()`
  - Retorna `responsavel` (`Cliente`).

---

## Classe `Banco`

Centraliza o cadastro e a consulta das contas bancárias.

Possui os atributos privados `nome` (`String`) e `contas` (`List<Conta>`).

O construtor `Banco(String nome)` inicializa `nome` e instancia `contas` como `new ArrayList<>()`.

### Métodos

- `adicionarConta(Conta conta)`
  - Adiciona `conta` à lista somente se `conta != null` e não existir outra conta com o mesmo número (`buscarConta(conta.getNumero()) == null`).
- `buscarConta(int numero)`
  - Percorre `contas` e retorna a `Conta` cujo `getNumero()` seja igual a `numero`, ou `null` caso não exista.
- `exibirBalancoTotal()`
  - Soma `c.getSaldo()` de todas as contas em `contas` e imprime o balanço total do banco.
- `listarContas()`
  - Percorre `contas` e chama `c.imprimirExtrato()` para cada conta cadastrada.

---

## Classe `Main`

Classe executável (`main(String[] args)`) que utiliza `BancoService` para demonstrar o funcionamento integrado ao MySQL:

- Inicializa o schema (`banco_digital`) e carrega/cria o `Banco` (`"Banco Digital"`).
- Sincroniza os três objetos `Cliente` (`Ana Silva`, `Carlos Souza` e `Lucas Silva`) e as contas (`1001`, `2001`, `3001`).
- Executa depósitos, saques (incluindo bloqueios por limite na `ContaMenorIdade`), rendimento e transferência entre contas com persistência transacional no MySQL.
- Recarrega o banco diretamente do MySQL e exibe os extratos, o balanço total e as últimas transações registradas na tabela `transacao`.

---

## Persistência em MySQL (`db`, `dao` e `service`)

- **Dependência (`pom.xml`)**: `com.mysql:mysql-connector-j:9.0.0`.
- **Configuração (`src/main/resources/db.properties`)**:
  - Define `db.url`, `db.user` e `db.password` (também sobrescrevíveis pelas variáveis de ambiente `DB_URL`, `DB_USER` e `DB_PASSWORD`).
  - A URL padrão usa `createDatabaseIfNotExist=true` para criar automaticamente o schema `banco_digital`.
- **Schema SQL (`src/main/resources/schema.sql`)**:
  - `banco`: armazena bancos (`id`, `nome` único).
  - `cliente`: armazena clientes (`id`, `nome`, `cpf` único).
  - `conta`: armazena contas (`numero` único, `banco_id`, `titular_id`, `responsavel_id`, `tipo_conta`, `saldo`, `limite_cheque_especial`, `taxa_rendimento`).
  - `transacao`: histórico de operações (`DEPOSITO`, `SAQUE`, `TRANSFERENCIA`, `RENDIMENTO`, `valor`, `taxa`, `descricao`, `data_hora`).
- **Camada de infraestrutura e serviço**:
  - `school.sptech.db.ConnectionFactory`: lê `db.properties`/variáveis de ambiente e abre conexões JDBC.
  - `school.sptech.db.SchemaInitializer`: executa `schema.sql` automaticamente ao iniciar.
  - `school.sptech.dao.*` (`BancoDao`, `ClienteDao`, `ContaDao`, `TransacaoDao`): consultas e gravações parametrizadas com `PreparedStatement` e reconstrução polimórfica via `TipoConta`.
  - `school.sptech.service.BancoService`: orquestra operações usando transações JDBC (`setAutoCommit(false)`, `commit()`, `rollback()`) garantindo atomicidade entre saldo e histórico (com rollback em memória em caso de falha de SQL).

---

## Estrutura e Configuração do Projeto

- **Grupo / Artefato Maven (`pom.xml`)**: `school.sptech:projeto-java:1.0-SNAPSHOT`
- **Versão do Java**: `25` (`UTF-8`)
- **Pacotes**:
  - `school.sptech` (domínio e `Main`)
  - `school.sptech.db` (conexão e inicialização de schema)
  - `school.sptech.dao` (persistência JDBC)
  - `school.sptech.service` (regras transacionais)
