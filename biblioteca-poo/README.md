# Sistema de Gestão de Biblioteca (POO em Java)

Trabalho de Programação Orientada a Objetos. O sistema roda no **terminal**, com menu numérico, e guarda tudo **em memória** (`ArrayList`). Não usa banco de dados, arquivos, frameworks, lambdas nem streams.

Com ele é possível:

- cadastrar, listar, buscar, atualizar e remover **livros**;
- cadastrar, listar, buscar, atualizar e remover **usuários** (Aluno, Professor e Comunidade);
- registrar **empréstimos**, listar, buscar pelo código, atualizar a situação e registrar a **devolução**.

## Como executar

Requisito: **JDK 17 ou superior** (testado com o JDK 21).

### Opção 1 — Pela IDE (Eclipse, IntelliJ, VS Code, NetBeans)
1. Abra a pasta `biblioteca-poo` como projeto Maven (ou "Open Folder", no VS Code).
2. Execute a classe `biblioteca.Main` (arquivo `src/main/java/biblioteca/Main.java`).

### Opção 2 — Maven (como na aula)
```
mvn clean package
java -jar target/biblioteca-poo-1.0.0.jar
```

### Opção 3 — Só com o JDK (sem Maven)
```
javac -encoding UTF-8 -d out src/main/java/biblioteca/*.java
java -cp out biblioteca.Main
```

> **Acentos no Windows:** se aparecerem símbolos estranhos no CMD, rode `chcp 65001` antes do `java`, ou use o terminal da IDE.

## Estrutura do projeto

```
biblioteca-poo/
├── pom.xml
├── README.md
└── src/main/java/biblioteca/
    ├── Main.java                  menu e leitura de dados (Scanner)
    ├── Biblioteca.java            coordena livros, usuários e empréstimos
    ├── Livro.java                 dados e regras de estoque do livro
    ├── Usuario.java               classe ABSTRATA de usuário
    ├── Aluno.java                 subclasse de Usuario
    ├── Professor.java             subclasse de Usuario
    ├── Comunidade.java            subclasse de Usuario
    ├── Emprestimo.java            liga um Livro a um Usuario; regras de emprestar/devolver
    ├── SituacaoEmprestimo.java    enum: ATIVO, ATRASADO, DEVOLVIDO
    ├── Identificavel.java         interface genérica (tem um id)
    ├── Repositorio.java           interface genérica (adicionar, listar, buscar...)
    ├── RepositorioEmMemoria.java  implementação com ArrayList
    ├── Validador.java             validações básicas (texto vazio, número negativo)
    └── BibliotecaException.java   exceção das regras de negócio
```

## O que cada classe faz

| Classe | Responsabilidade |
|---|---|
| `Main` | Só conversa com o usuário: mostra menus, lê com `Scanner` e imprime mensagens. Captura `BibliotecaException` e mostra a mensagem. |
| `Biblioteca` | Guarda os três repositórios e coordena as operações (cadastrar, buscar, emprestar...). Verifica duplicidade de ISBN/CPF e existência de códigos. |
| `Livro` | Título, autor, ISBN, quantidade total e disponível. Tem `emprestar()`, `devolver()` e a regra de não reduzir o estoque abaixo dos exemplares emprestados. |
| `Usuario` (abstrata) | Nome e CPF. Define o que todo usuário tem e deixa `getTipo()`, `getLimiteEmprestimos()` e `getPrazoDias()` para as subclasses. |
| `Aluno`, `Professor`, `Comunidade` | Cada um define seu tipo, limite de livros e prazo. |
| `Emprestimo` | Código, `Livro`, `Usuario`, datas e situação. Ao ser criado, retira um exemplar do livro. `devolver()` devolve o exemplar e impede devolver duas vezes. |
| `Repositorio<T, ID>` | Interface genérica de armazenamento. |
| `RepositorioEmMemoria<T, ID>` | Implementação que usa `ArrayList`. Serve para livros, usuários e empréstimos. |

## Conceitos de POO utilizados (e onde aparecem)

| Conceito | Onde |
|---|---|
| **Encapsulamento** | Todos os atributos são `private`. O estoque do livro só muda por `emprestar()`, `devolver()` e `atualizarQuantidadeTotal()`; a situação do empréstimo só muda por `devolver()` e `atualizarSituacao()`. Não existe `setQuantidadeDisponivel` nem `setSituacao`. |
| **Herança** | `Aluno`, `Professor` e `Comunidade` estendem `Usuario`. |
| **Abstração** | `Usuario` é `abstract` e tem métodos abstratos. Não existe "usuário genérico". |
| **Polimorfismo** | `Biblioteca` e `Emprestimo` só enxergam `Usuario`. Em `usuario.getPrazoDias()` ou `usuario.verificarLimite(...)`, a JVM usa a regra do tipo real (Aluno, Professor ou Comunidade). |
| **Associação / Composição** | `Emprestimo` tem um `Livro` e um `Usuario`. `Biblioteca` é composta pelos três repositórios. |
| **Interfaces** | `Identificavel<ID>` e `Repositorio<T, ID>`. |
| **Collections** | `List` e `ArrayList` dentro de `RepositorioEmMemoria`. `listarTodos()` devolve uma **cópia** da lista para proteger o estado interno. |
| **Generics** | `Repositorio<T, ID>`, `RepositorioEmMemoria<T extends Identificavel<ID>, ID>` e `Identificavel<ID>`. |
| **Modelo rico** | As regras ficam nos objetos: `livro.emprestar()`, `emprestimo.devolver()`, `usuario.verificarLimite()`. Livro e Emprestimo não têm setters para o que é regra de negócio. |
| **Exceções** | `BibliotecaException` é lançada quando uma regra é violada (como `SaldoInsuficiente` no exemplo do banco). |

## Regras implementadas

- Campos obrigatórios não podem ficar vazios; a quantidade de livros não pode ser negativa.
- ISBN e CPF não podem se repetir.
- Não é possível emprestar livro sem exemplar disponível, nem para usuário não cadastrado.
- Não é possível devolver um empréstimo já devolvido.
- A quantidade disponível do livro é atualizada automaticamente (empréstimo tira 1, devolução devolve 1).
- Não é possível excluir livro que tenha exemplar emprestado.
- Códigos de empréstimo, ISBN e CPF inexistentes geram mensagem clara.

**Regras extras** (coerentes com o tema e usadas para mostrar o polimorfismo):

| Tipo | Livros ao mesmo tempo | Prazo |
|---|---|---|
| Aluno | 3 | 14 dias |
| Professor | 5 | 30 dias |
| Comunidade | 1 | 7 dias |

- Não é possível excluir usuário nem mudar o tipo dele se tiver empréstimo em aberto.
- Na atualização de livro/usuário, apertar **Enter** mantém o valor atual.
- Ao atualizar a quantidade do livro, informe o **total** de exemplares; os emprestados continuam contando.
- A situação do empréstimo pode ser ATIVO ou ATRASADO (escolhida manualmente). Marcar DEVOLVIDO equivale a registrar a devolução.

## Exemplos para testar

Digite as opções na ordem abaixo (menu → opção → dados).

**1. Cadastros**
1. `1` (livros) → `1` cadastrar → `Dom Casmurro` / `Machado de Assis` / `111` / `2`
2. `1` → `Java Básico` / `Fulano` / `222` / `1` → `0` para voltar
3. `2` (usuários) → `1` → `Ana` / `123` / tipo `1` (Aluno)
4. `1` → `Bruno` / `456` / tipo `3` (Comunidade) → `0` para voltar

**2. Empréstimo e devolução**
1. `3` (empréstimos) → `1` → CPF `123` / ISBN `222` → empréstimo **1** criado; "Java Básico" fica com 0 disponíveis
2. `1` → CPF `456` / ISBN `222` → erro: **sem exemplares disponíveis**
3. `1` → CPF `000` / ISBN `111` → erro: **usuário não cadastrado**
4. `1` → CPF `456` / ISBN `111` → ok (código 2); repita → erro: **limite da Comunidade (1 livro)**
5. `2` lista os empréstimos, `3` busca pelo código `1`
6. `4` → código `2` → situação `2` (Atrasado)
7. Volte ao menu principal e escolha `4` (devolução) → código `1` → ok; repita o `1` → erro: **já devolvido**
8. `1` (livros) → `2` listar: "Java Básico" voltou a ter 1 disponível

**3. Validações**
- Cadastrar livro com ISBN `111` de novo → ISBN duplicado
- Cadastrar livro com quantidade `-3` → quantidade negativa
- Cadastrar livro com autor vazio (só Enter) → campo obrigatório
- Livros → remover `111` enquanto o empréstimo 2 está aberto → **bloqueado**; depois de devolver, a remoção funciona
- Digitar letras onde se pede número → "Digite um número inteiro válido."
