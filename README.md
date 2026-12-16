# AppOtica — Rastreio de Ordens de Serviço e Serviços de Ótica

- **Aluno:** Frederiko de Jesus Souza
- **Turma:** G101662
- **Tema:** Rastreio de Ordens de Serviço (OS) e serviços de ótica (consertos e venda de conjunto de armação e lente)

## Requisitos Funcionais

- **RF01:** O app deve permitir cadastrar uma ordem de serviço informando cliente, telefone, tipo de serviço (conserto ou conjunto de armação e lente), descrição e valor.
- **RF02:** O app deve listar as ordens de serviço cadastradas em um `RecyclerView` e manter os dados persistidos em SQLite após girar a tela ou fechar o aplicativo.
- **RF03:** O app deve validar os dados obrigatórios e impedir cadastro ou edição com nome vazio, telefone fora de 10 ou 11 dígitos ou valor menor ou igual a zero, lançando `DadosInvalidosException`.
- **RF04:** O app deve permitir buscar uma ordem de serviço por ID e editar seus dados em uma segunda tela (`EditarActivity`) via `Intent` explícita.
- **RF05:** O app deve solicitar confirmação ao usuário antes de excluir uma ordem de serviço e removê-la do banco quando confirmado.
- **RF06:** O app deve tratar falhas do banco de dados exibindo mensagem ao usuário e registrando o erro no `Logcat` sem encerrar o aplicativo sozinho.

## Matriz de Rastreabilidade

| Requisito | Classe / Método | Teste |
| :--- | :--- | :--- |
| RF01 | `OrdemServicoDao.adicionar`, `MainActivity.salvarOrdemServico` | Manual: preencher campos válidos, tocar em Salvar OS e conferir registro na lista e no SQLite |
| RF02 | `DbHelper.onCreate`, `DbHelper.onUpgrade`, `OrdemServicoDao.listar`, `OrdemServicoAdapter` | Manual: cadastrar OS, girar a tela e fechar/reabrir o app conferindo a permanência dos itens |
| RF03 | `OrdemServicoValidador.validar`, `DadosInvalidosException` | `OrdemServicoValidadorTest.rf03_dadosValidosTelefone11Digitos_passa`, `OrdemServicoValidadorTest.rf03_dadosValidosTelefone10DigitosLimiteInferior_passa`, `OrdemServicoValidadorTest.rf03_clienteEmBranco_lancaExcecao`, `OrdemServicoValidadorTest.rf03_telefoneCom9DigitosAbaixoDoLimite_lancaExcecao`, `OrdemServicoValidadorTest.rf03_valorZeroOuNegativo_lancaExcecao` |
| RF04 | `OrdemServicoDao.buscarPorId`, `OrdemServicoDao.atualizar`, `MainActivity`, `EditarActivity` | Manual: tocar em uma OS na lista, alterar dados na tela de edição, salvar e verificar atualização na lista |
| RF05 | `OrdemServicoDao.excluir`, `MainActivity.confirmarExclusao` | Manual: pressionar e segurar uma OS, cancelar e depois confirmar exclusão verificando remoção |
| RF06 | `OrdemServicoDao` (`try/catch` + `Logcat`), `MainActivity`, `EditarActivity` | Manual: simular entrada numérica inválida/falha e conferir mensagem de aviso ao usuário e registro no `Logcat` |

## Como Rodar o App

1. Clone o repositório público no computador:
   `git clone https://github.com/[SEU_USUARIO]/[SEU_REPOSITORIO].git`
2. Abra o projeto no **Android Studio** e aguarde a sincronização do Gradle.
3. Conecte um dispositivo físico via USB (com **Depuração USB** e **Instalar via USB** ativos, se aplicável) ou inicie um emulador (AVD) no **Device Manager**.
4. Selecione o alvo na barra superior e clique em **Run** (`▶`).

## Capturas de Tela

- **Tela Principal (Cadastro e Lista):** `[Inserir imagem da MainActivity]`
- **Tela de Edição:** `[Inserir imagem da EditarActivity]`
- **Confirmação de Exclusão:** `[Inserir imagem do diálogo de confirmação]`

## Defeito Encontrado e Corrigido com o Depurador

- **Sintoma:** ao tentar abrir a tela de edição com um ID inválido/inexistente, a aplicação poderia tentar acessar um objeto nulo e falhar ao iniciar a tela.
- **Onde estava o problema:** na `EditarActivity`, o fluxo após `dao.buscarPorId(idOs)` precisava interromper a execução com `finish()` quando o ID fosse `-1` ou o registro retornasse `null` antes de preencher os campos.
- **Como foi corrigido:** utilizando breakpoint e inspeção de variáveis no depurador do Android Studio, foi adicionada a verificação de `idOs == -1` e `os == null` com `Logcat`, `Toast` e `finish()`, impedindo o encerramento inesperado do app.
**Defeito 02 Encontrado e Corrigido**
- **Sintoma:** quando eu estava fazendo o adapter nao me liguei que sem querer tinha botado a variavel tipoServico com ç e não estava reconhecendo a variavel no adapter
- **Onde estava o problema:** na  calsse OrdemServico onde a variavel tipoServico estava escrito com ç.
- **Como foi corrigido:**  utilizei o console e fui rastreando o erro ate a classe OrdemServico onde fiz a alteração e refatorei o restante das classe que estavam com o mesmo erro.

## Capturas de Tela

- **Tela Principal (Cadastro e Lista):**
  ![Tela Principal](prints/tela_cadastro_os.jpg)

- **Tela de Edição:**
  ![Tela de Edição](prints/tela_editar.jpg)

- **Confirmação de Exclusão:**
  ![Confirmação de Exclusão](prints/confirmar_exclusao.jpg)