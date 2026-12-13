# Grimório de Registros — Cadastro de Viajantes

* **Aluno:** JOÃO VITOR SANTIAGO PIMENTEL
* **Turma:** G101662
* **Tema:** Registro de Aventureiros / Viajantes (Dark Fantasy)

---

## Requisitos Funcionais

* **RF01:** O app deve permitir cadastrar um novo viajante informando nome (mínimo 3 caracteres) e telefone de contato (mínimo 8 dígitos numéricos), persistindo os dados no SQLite.
* **RF02:** O app deve listar todos os viajantes cadastrados em ordem alfabética na tela principal utilizando `RecyclerView`.
* **RF03:** O app deve permitir selecionar um viajante da lista e abrir a tela de detalhes carregando seus dados pelo ID.
* **RF04:** O app deve permitir editar o nome e o telefone de um viajante cadastrado, aplicando as mesmas regras de validação do cadastro.
* **RF05:** O app deve permitir excluir um viajante do banco de dados somente após confirmação explícita do usuário em caixa de diálogo (`AlertDialog`).
* **RF06:** O app deve impedir o salvamento de dados inválidos, exibindo feedback visual na tela e lançando exceção própria (`DadosInvalidosException`).

---

## Matriz de Rastreabilidade

| Requisito | Classe(s) Responsável(is) | Método(s) de Teste (JUnit) |
| :--- | :--- | :--- |
| **RF01** (Cadastrar viajante) | `MainActivity`, `ClienteDAO`, `ClienteValidador` | `ClienteValidadorTest#deveValidarComSucessoQuandoDadosForemValidos` |
| **RF02** (Listar viajantes) | `MainActivity`, `ClienteAdapter`, `ClienteDAO` | — *(Testado via interface/SQLite)* |
| **RF03** (Buscar por ID) | `DetalhesActivity`, `ClienteDAO` | — *(Testado via navegação por Intent)* |
| **RF04** (Editar viajante) | `DetalhesActivity`, `ClienteDAO`, `ClienteValidador` | `ClienteValidadorTest#deveValidarComSucessoQuandoDadosForemValidos` |
| **RF05** (Excluir com confirmação) | `DetalhesActivity`, `ClienteDAO` | — *(Testado via AlertDialog)* |
| **RF06** (Validar dados inválidos) | `ClienteValidador`, `DadosInvalidosException` | `ClienteValidadorTest#deveLancarExcecaoQuandoNomeForVazio`<br>`ClienteValidadorTest#deveLancarExcecaoQuandoNomeTiverMenosDeTresLetras`<br>`ClienteValidadorTest#deveLancarExcecaoQuandoTelefoneTiverMenosDeOitoDigitos` |

---

## Como Rodar o Projeto

1. Clone este repositório:
   ```bash
   git clone [https://github.com/joaovitorsantiagopimentel/grimorio-viajantes.git](https://github.com/joaovitorsantiagopimentel/grimorio-viajantes.git)