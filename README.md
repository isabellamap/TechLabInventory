# TechLab Inventory

Projeto desenvolvido em Java para a disciplina de Programação Orientada a Objetos, com foco no gerenciamento de ativos de TI e chamados de suporte, aplicando conceitos de POO e persistência de dados.

O projeto reúne duas abordagens de armazenamento: persistência em banco de dados SQLite utilizando JDBC e persistência em arquivos nos formatos CSV, TXT e JSON.

## Objetivos

- Aplicar conceitos de Programação Orientada a Objetos (POO).
- Trabalhar com encapsulamento, construtores, getters e setters.
- Implementar herança e polimorfismo.
- Desenvolver operações de cadastro, consulta, atualização e exclusão de ativos e chamados.
- Compreender a conexão entre Java e banco de dados utilizando JDBC.
- Trabalhar com coleções, filtros e ordenação de dados.
- Desenvolver operações de leitura e escrita de arquivos.
- Aplicar validação de dados e tratamento de exceções.

## Tecnologias utilizadas

- **Java:** linguagem de programação utilizada no desenvolvimento.
- **JDBC:** API utilizada para conectar a aplicação Java ao banco de dados.
- **SQLite:** banco de dados utilizado para armazenamento relacional.
- **SQLite JDBC Driver:** biblioteca utilizada para integração entre Java e SQLite.
- **CSV, TXT e JSON:** formatos utilizados para persistência em arquivos.
- **Git e GitHub:** ferramentas utilizadas para versionamento e armazenamento do projeto.

## Estrutura do projeto

```text
TechLabInventory/
│
├── dao/
│   ├── AtivoDAO.java
│   └── ChamadoDAO.java
│
├── domain/
│   └── AtivoTI.java
│
├── dto/
│   ├── AtivoDTO.java
│   └── ChamadoDTO.java
│
├── model/
│   ├── AtivoTI.java
│   ├── Servidor.java
│   ├── EstacaoTrabalho.java
│   ├── DispositivoRede.java
│   ├── ChamadoSuporte.java
│   ├── INotificavel.java
│   ├── EquipamentoNaoEncontradoException.java
│   └── StatusAtivoInvalidoException.java
│
├── repository/
│   ├── AtivoArquivoRepository.java
│   ├── AtivoJsonRepository.java
│   ├── ChamadoArquivoRepository.java
│   └── IPersistencia.java
│
├── service/
│   └── AtivoService.java
│
├── lib/
│   └── sqlite-jdbc-3.53.4.0.jar
│
├── ConexaoBanco.java
├── IConexaoBD.java
├── FalhaConexaoBDException.java
├── Main.java
├── MainArquivos.java
├── MainHeranca.java
└── .gitignore
```

## Funcionalidades desenvolvidas

### 1. Persistência com JDBC e SQLite

Implementação da conexão entre Java e SQLite, com operações de gerenciamento de ativos de TI e chamados de suporte.

Principais funcionalidades:

- Cadastro, consulta, listagem, atualização e exclusão de ativos.
- Cadastro, consulta, atualização e exclusão de chamados.
- Relacionamento entre chamados e ativos.
- Recuperação dos dados dos ativos relacionados aos chamados.
- Utilização de comandos SQL e operações CRUD.
- Utilização de `PreparedStatement` nas operações com o banco de dados.
- Proteção contra exclusão de ativos que possuem chamados vinculados.

### 2. Herança e polimorfismo

Implementação de uma classe abstrata `AtivoTI`, utilizada como base para os diferentes tipos de equipamentos.

Subclasses desenvolvidas:

- **Servidor:** possui IP estático e sistema operacional.
- **EstacaoTrabalho:** possui setor e monitor.
- **DispositivoRede:** possui tipo de dispositivo e quantidade de portas.

Também foram aplicados encapsulamento, construtores, métodos sobrescritos e validação dos atributos.

### 3. Coleções e DTOs

Utilização de coleções e estruturas para organizar e consultar os dados dos ativos.

Funcionalidades implementadas:

- Listagem e busca de ativos por ID e modelo.
- Filtros por status e valor mínimo.
- Ordenação por valor, modelo e data de aquisição.
- Utilização de listas, `ArrayList`, Streams e `Comparator`.
- Criação de DTOs para organizar os dados apresentados:
  - `AtivoDTO`
  - `ChamadoDTO`

### 4. Persistência em arquivos

Implementação de métodos para armazenar e recuperar informações utilizando arquivos físicos.

**CSV — Ativos de TI**

- Exportação de uma lista de ativos para `ativos.csv`.
- Importação dos registros para reconstrução dos objetos.
- Utilização de UTF-8 e formatação decimal com `Locale.US`.

**TXT — Registro de chamados**

- Gravação do histórico de finalização de chamados em `chamados.txt`.
- Utilização do modo de anexação (`APPEND`), preservando os registros anteriores.
- Inclusão de data, horário, identificação, descrição e status do chamado.

**JSON — Ativos de TI**

- Exportação dos ativos para `ativos.json`.
- Importação e reconstrução dos objetos a partir do arquivo.
- Implementação manual da leitura e escrita, sem bibliotecas externas de JSON.

## Arquitetura do projeto

O projeto foi organizado em pacotes, separando as responsabilidades das classes:

- **model:** contém as classes principais do sistema, incluindo ativos e chamados.
- **dao:** realiza as operações de acesso e manipulação dos dados no banco SQLite.
- **service:** reúne operações de busca, filtragem e ordenação dos ativos em memória.
- **dto:** organiza os dados dos ativos e chamados para transporte.
- **repository:** reúne as operações de persistência e recuperação de dados em arquivos.
- **domain:** contém a classe utilizada na persistência de ativos em arquivos.

### Diagrama de classes — Herança

```mermaid
classDiagram
    class AtivoTI {
        <<abstract>>
        -int id
        -String codigoPatrimonio
        -String modelo
        -LocalDate dataAquisicao
        -String status
        -double valor
        +calcularCustoManutencaoMensal()*
    }

    class Servidor {
        -String ipEstatico
        -String sistemaOperacional
    }

    class EstacaoTrabalho {
        -String setor
        -String monitor
    }

    class DispositivoRede {
        -String tipoDispositivo
        -int quantidadePortas
    }

    AtivoTI <|-- Servidor
    AtivoTI <|-- EstacaoTrabalho
    AtivoTI <|-- DispositivoRede
```

### Diagrama de funcionamento — Persistência com SQLite

```mermaid
flowchart TD
    A[Main] --> B[Service]
    A --> C[DAO]
    B --> D[Model]
    C --> E[ConexaoBanco]
    E --> F[(Banco SQLite)]
    C --> D
    A --> G[DTO]
```

### Diagrama de persistência em arquivos

```mermaid
flowchart TD
    A[MainArquivos] --> B[Repository]
    B --> C[Arquivo CSV]
    B --> D[Arquivo JSON]
    B --> E[Arquivo TXT]
```

## Organização e conceitos aplicados

Durante o desenvolvimento foram utilizados conceitos como:

- Programação Orientada a Objetos.
- Classes abstratas, herança e polimorfismo.
- Encapsulamento e validação de dados.
- Separação de responsabilidades entre classes.
- Interfaces e tratamento de exceções.
- Coleções e manipulação de dados.
- Persistência e recuperação de dados.
- Utilização de `try-with-resources`.
- Manipulação de arquivos com `java.io` e `java.nio.file`.
- Operações CRUD com JDBC.
- Utilização de `PreparedStatement`.
- Versionamento com Git.

## Como executar

É necessário ter o JDK instalado e utilizar um terminal na pasta raiz do projeto.

### Executar a parte de persistência em arquivos

**Compilar:**

```bash
mkdir -p bin

javac -d bin MainArquivos.java domain/AtivoTI.java repository/*.java
```

**Executar:**

```bash
java -cp bin MainArquivos
```

A execução realiza os testes de exportação e importação dos dados em CSV e JSON, além do registro de chamados em TXT.

### Executar a parte de JDBC e SQLite

**Compilar todos os arquivos Java:**

```bash
javac -cp "lib/sqlite-jdbc-3.53.4.0.jar" $(find . -name "*.java" -not -path "./.git/*" -not -path "./bin/*")
```

**Executar:**

```bash
java -cp ".:lib/sqlite-jdbc-3.53.4.0.jar" Main
```

No Windows, substitua o separador `:` do classpath por `;`.

## Observações

Os arquivos gerados durante a execução, como arquivos de dados, banco de dados local e arquivos compilados, são ignorados pelo Git por meio do `.gitignore`.

## Autoria

Projeto acadêmico desenvolvido como atividade prática de programação, com o objetivo de aplicar conceitos de Java, orientação a objetos e persistência de dados.

**Repositório:** [TechLabInventory](https://github.com/isabellamap/TechLabInventory)
