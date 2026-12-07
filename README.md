# Sistema de Gerenciamento da Pousada Serra Azul

**Projeto Prático de Software Orientado a Objetos — N2**

**Integrantes:** Adryan Gabriel Borges Rocha, Kauan Oliveira Dalat, Guilherme Rodrigues Dias

## 1. Visão geral

O sistema auxilia no controle de reservas da **Pousada Serra Azul**. Em uma interface gráfica feita com Java Swing, o usuário cria reservas escolhendo o nome do hóspede responsável e o tipo de acomodação, consulta as reservas em uma tabela e remove reservas pelo código. Os dados são gravados em arquivos CSV, de modo que as reservas continuam existindo quando o programa é fechado e aberto de novo.

A modelagem usa herança, classe abstrata, interface e exceções personalizadas. A classe abstrata `Acomodacao` dá origem a `QuartoStandard`, `Suite` e `Chale`. A interface `Faturavel` define o que pode ser cobrado: `Consumo` a implementa, `Conta` herda de `Consumo` e `Reserva` herda de `Conta`.

## 2. Descrição do problema

Administrar uma pousada exige acompanhar quem está hospedado, em qual acomodação, desde quando e quanto já foi consumido. Sem um controle central, as reservas se perdem, os códigos se repetem e o valor da hospedagem fica difícil de conferir.

Este sistema resolve isso com um cadastro simples de reservas, no qual cada reserva já nasce com a acomodação escolhida, o hóspede responsável, o horário de check-in e uma conta aberta com a cobrança da diária.

## 3. Requisitos funcionais

**RF01** — O sistema deve permitir adicionar uma reserva informando o nome do hóspede responsável e o tipo de acomodação (Chalé, Quarto Standard ou Suíte).

**RF02** — O sistema deve gerar automaticamente o código de cada reserva, reaproveitando códigos que ficaram livres depois de remoções.

**RF03** — O sistema deve registrar o check-in automaticamente, com a data e a hora do momento em que a reserva é criada.

**RF04** — O sistema deve criar uma conta para cada reserva e lançar nela, no momento da criação, a cobrança da diária da acomodação escolhida.

**RF05** — O sistema deve permitir lançar consumos adicionais na conta da reserva, somando o valor de cada consumo ao valor total.

**RF06** — O sistema deve permitir remover uma reserva informando o seu código e avisar quando o código não existir.

**RF07** — O sistema deve listar as reservas em uma tabela com código, nome, status, valor total, acomodação, capacidade, check-in e check-out.

**RF08** — O sistema deve permitir encerrar uma reserva, registrando a data e a hora do check-out, alterando o status para inativo e fechando a conta.

**RF09** — O sistema deve salvar as reservas e as acomodações nos arquivos `reservas.csv` e `acomodacao.csv` sempre que uma reserva for adicionada ou removida, e carregá-las ao iniciar o programa.

**RF10** — O sistema deve trabalhar com três tipos de acomodação já definidos: Quarto Standard (capacidade 2, diária de R$ 100), Chalé (capacidade 3, diária de R$ 120) e Suíte (capacidade 5, diária de R$ 200).

## 4. Regras de negócio

**RN01** — Não pode existir mais de uma reserva com o mesmo código. Ao tentar criar uma, a `ReservaConflitanteException` é lançada e a nova reserva não é registrada.

**RN02** — Toda reserva começa com o status ativo e passa a inativo quando é encerrada.

**RN03** — O hóspede responsável é sempre o primeiro da lista de hóspedes da reserva, e a lista comporta no máximo a capacidade da acomodação.

**RN04** — O valor total da conta é a soma de todos os consumos lançados, incluindo a diária cobrada na criação da reserva.

**RN05** — Uma conta fechada não aceita novos consumos nem pode ser fechada outra vez. Nesses casos a `ContaFechadaException` é lançada e sua mensagem é exibida.

**RN06** — O nome do hóspede e o tipo de acomodação são obrigatórios para criar uma reserva pela interface.

**RN07** — Ao encerrar uma reserva, ela deixa de constar na lista de reservas ativas e a conta é fechada.

**RN08** — A reserva que ainda não tem check-out é gravada no CSV com a data de saída zerada (`0,0,0,0,0,0`), e o sistema entende esse valor como "sem check-out".

## 5. Requisitos não funcionais

**RNF01** — O sistema é desenvolvido em Java, com o projeto gerenciado pelo Gradle.

**RNF02** — A interface com o usuário usa a biblioteca Swing.

**RNF03** — A persistência é feita em arquivos CSV na pasta de execução do programa. Se os arquivos não existirem, eles são criados.

**RNF04** — O sistema exige JDK 14 ou superior, por causa do uso de expressões `switch` com seta na interface gráfica.

## 6. Estrutura do projeto

O código-fonte fica em `src/main/java/me/trabalho/poo`, dividido em quatro pacotes.

O pacote `app` contém a classe `Main`, que inicia o sistema, e o subpacote `app.gui` com a `GUIControladora`, responsável pelas telas.

O pacote `modelo` contém `Faturavel`, `Consumo`, `Conta`, `Reserva`, `Hospede` e `Arquivo`, além do subpacote `modelo.acomodacao` com `Acomodacao`, `QuartoStandard`, `Suite` e `Chale`.

O pacote `execao` contém `PousadaException`, `DadosInvalidosException`, `RegistroNaoEncontradoException`, `ReservaConflitanteException` e `ContaFechadaException`, todas estendendo `Exception`.

Na raiz ficam ainda o `build.gradle.kts`, o wrapper do Gradle, o diagrama de classes (`Diagrama.drawio.png`) e os arquivos `reservas.csv` e `acomodacao.csv`.

## 7. Resumo das classes e relacionamentos

### Classes

**Main:** ponto de entrada. Inicializa a interface gráfica e carrega as reservas salvas.

**GUIControladora:** monta as telas do sistema (menu principal, gerenciar, adicionar, remover e listar reservas) e trata os eventos dos botões.

**Arquivo:** lê e grava os arquivos CSV de reservas e de acomodações.

**Faturavel:** interface com o método `calcularValor()`, que representa tudo o que pode ser cobrado.

**Consumo:** item ou serviço lançado na conta. Implementa `Faturavel`.

**Conta:** acumula o valor total dos consumos e pode ser fechada. Herda de `Consumo`.

**Reserva:** guarda o código, o hóspede responsável, o status, o check-in, o check-out, a acomodação e a lista de hóspedes. Herda de `Conta` e mantém o mapa estático `Reservas` com todas as reservas ativas.

**Hospede:** guarda os dados do cliente. No momento, o sistema utiliza apenas o nome.

**Acomodacao:** classe abstrata com código, identificação, capacidade e valor da diária.

**QuartoStandard, Suite e Chale:** subclasses de `Acomodacao`, cada uma com um atributo próprio (`possuiArCondicionado`, `possuiHidromassagem` e `possuiCozinha`) e um construtor que já define capacidade e diária padrão.

**Exceções:** `PousadaException`, `DadosInvalidosException`, `RegistroNaoEncontradoException`, `ReservaConflitanteException` e `ContaFechadaException`, cada uma com sua própria mensagem.

### Relacionamentos

**Acomodacao e seus três tipos:** herança. `QuartoStandard`, `Suite` e `Chale` herdam de `Acomodacao`.

**Consumo, Conta e Reserva:** herança em cadeia. `Conta` herda de `Consumo` e `Reserva` herda de `Conta`.

**Faturavel:** realizada por `Consumo`, e portanto também por `Conta` e `Reserva`.

**Reserva — Acomodacao:** associação, cada reserva tem 1 acomodação.

**Reserva — Conta:** cada reserva tem 1 conta própria.

**Reserva — Hospede:** cada reserva tem 1 hóspede responsável e uma lista de 0 a vários hóspedes.

**Arquivo:** persiste `Reserva`, `Conta` e `Acomodacao` nos arquivos CSV.

**GUIControladora:** gerencia as reservas e aciona o `Arquivo` para salvar. A `Main` inicia a `GUIControladora` e manda o `Arquivo` carregar os dados.

**Exceções:** `Reserva` lança `ReservaConflitanteException` e `Conta` lança `ContaFechadaException`. Todas as exceções estendem `Exception`.

## 8. Formato dos arquivos CSV

O arquivo `reservas.csv` guarda uma reserva por linha, com os campos separados por vírgula na seguinte ordem: código, nome do hóspede, status (`true` para ativo), valor total, tipo da acomodação, capacidade, check-in (dia, mês, ano, hora, minuto, segundo) e check-out (no mesmo formato).

O arquivo `acomodacao.csv` guarda uma acomodação por linha: código, tipo, capacidade e valor da diária. O código da acomodação é o mesmo da reserva à qual ela pertence.

## 9. Como compilar e executar

Na raiz do projeto, com o Gradle Wrapper que já vem no repositório:

```bash
./gradlew run          # Linux / macOS
gradlew.bat run        # Windows
```

A classe principal (`me.trabalho.poo.app.Main`) já está configurada no `build.gradle.kts`. Execute sempre a partir da raiz, pois os arquivos CSV são lidos e gravados na pasta atual.

## 10. Pontos ainda em evolução

Alguns itens estão modelados, mas ainda não aparecem na interface ou foram simplificados nesta versão. O encerramento da reserva (`fecharReserva`) e o lançamento de consumos (`consumir`) existem nas classes, mas ainda não têm botão na tela. O `Hospede` usa só o nome, embora a classe já tenha campos de código, documento e telefone. O `calcularValor()` das três subclasses de `Acomodacao` ainda devolve a diária base, sem acréscimo por tipo, e os atributos `possuiArCondicionado`, `possuiHidromassagem` e `possuiCozinha` ainda não influenciam o valor. A verificação de disponibilidade por período não faz parte desta versão: o controle de conflito é feito pelo código da reserva.
