# TechLab Inventory

Projeto desenvolvido em Java para a disciplina de Programação, com foco no gerenciamento de ativos de TI e na persistência de dados.

O projeto reúne duas abordagens de armazenamento: persistência em banco de dados SQLite utilizando JDBC e persistência em arquivos nos formatos CSV, TXT e JSON.

## Objetivos

- Aplicar conceitos de Programação Orientada a Objetos (POO).
- Trabalhar com encapsulamento, construtores, getters e setters.
- Implementar operações de cadastro, consulta, atualização e exclusão de ativos.
- Compreender a conexão entre Java e banco de dados utilizando JDBC.
- Desenvolver operações de leitura e escrita de arquivos.
- Aplicar tratamento de exceções e boas práticas de organização do código.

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
├── model/
│   ├── AtivoTI.java
│   └── ChamadoSuporte.java
│
├── repository/
│   ├── AtivoArquivoRepository.java
│   ├── AtivoJsonRepository.java
│   └── ChamadoArquivoRepository.java
│
├── lib/
│   └── sqlite-jdbc-3.53.4.0.jar
│
├── ConexaoBanco.java
├── Main.java
├── MainArquivos.java
└── .gitignore
```

## Funcionalidades desenvolvidas

### 1. Persistência com JDBC e SQLite

Implementação da conexão entre Java e SQLite, com operações de gerenciamento de ativos e chamados de suporte.

Principais funcionalidades:

- Cadastro de ativos de TI.
- Consulta e listagem de ativos.
- Atualização e exclusão de registros.
- Registro de chamados vinculados aos ativos.
- Utilização de comandos SQL e operações CRUD.

### 2. Persistência em arquivos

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

## Organização e conceitos aplicados

Durante o desenvolvimento foram utilizados conceitos como:

- Programação Orientada a Objetos.
- Encapsulamento e validação de dados.
- Separação de responsabilidades entre classes.
- Persistência e recuperação de dados.
- Tratamento de exceções (`IOException` e outras exceções).
- Utilização de `try-with-resources`.
- Manipulação de arquivos com `java.io` e `java.nio.file`.
- Operações CRUD com JDBC.
- Versionamento com Git.

## Como executar

É necessário ter o JDK instalado e utilizar um terminal na pasta raiz do projeto.

### Executar a parte de persistência em arquivos

Compilar:

```bash
mkdir -p bin

javac -d bin MainArquivos.java domain/AtivoTI.java repository/*.java
```

Executar:

```bash
java -cp bin MainArquivos
```

A execução realiza os testes de exportação e importação dos dados em CSV e JSON, além do registro de chamados em TXT.

### Executar a parte de JDBC e SQLite

Compilar:

```bash
mkdir -p bin

javac -cp "lib/sqlite-jdbc-3.53.4.0.jar" -d bin ConexaoBanco.java Main.java dao/*.java model/*.java
```

Executar no Linux ou GitHub Codespaces:

```bash
java -cp "bin:lib/sqlite-jdbc-3.53.4.0.jar" Main
```

No Windows, substitua o separador `:` do classpath por `;`.

## Observações

Os arquivos gerados durante a execução, como arquivos de dados, banco de dados local e arquivos compilados, são ignorados pelo Git por meio do `.gitignore`.

## Autoria

Projeto acadêmico desenvolvido como atividade prática de programação, com o objetivo de aplicar conceitos de Java, orientação a objetos e persistência de dados.

**Repositório:** [TechLabInventory](https://github.com/isabellamap/TechLabInventory)
