# Guia completo do projeto: Produtos, Categorias e Preços (Java, MVP e State)

10/10/2026

## 1. Visão geral: o que o programa faz e como ler este guia

O programa é uma aplicação desktop em Java 21 que cadastra **categorias** e **produtos**, calcula o **preço de venda** de cada produto a partir da margem de lucro da categoria e guarda o **histórico** desses cálculos. Tudo vive na memória do computador enquanto o programa está aberto: ao fechar, os dados somem.

Este guia foi escrito para ensinar. Ele não só diz *o que* cada linha faz, mas *por que* ela existe e o que acontece por dentro quando o Java executa. Você pode ler do começo ao fim ou pular para a classe que quiser entender, porque cada seção de código é independente.

### O que o usuário consegue fazer

- **Incluir produtos:** abre a tela de produto já no modo de inclusão.
- **Buscar produtos:** pesquisa por nome ou por categoria, abre um produto para visualizar, editar ou ver o histórico de preços, e exclui produtos.
- **Categorias:** cadastro de categorias com os modos de visualização, inclusão e edição, mais a exclusão.
- **Calcular margem de lucro:** calcula o preço de venda de todos os produtos de uma só vez, no máximo uma vez a cada 10 dias.

### As camadas e os pacotes

O código é dividido em pacotes (pastas) e cada pacote tem **uma responsabilidade**. Essa separação é a ideia central do projeto: quem desenha a tela não decide regra de negócio, e quem guarda dados não sabe que existe uma tela.

| Pacote (`br.ufes.…`) | Papel | Classes |
| --- | --- | --- |
| `model` | Os dados do negócio e o que eles sabem fazer sozinhos | `Categoria`, `Produto`, `HistoricoPreco` |
| `repository` | Onde os objetos ficam guardados (listas em memória) | `ICategoriaRepository`, `CategoriaRepository`, `IProdutoRepository`, `ProdutoRepository`, `IHistoricoPrecoRepository`, `HistoricoPrecoRepository` |
| `service` | Regras de negócio: validações e cálculos | `CategoriaService`, `ProdutoService`, `CalculoPrecoService`, `ValidadorDatasService` |
| `seeder` | Carga inicial de dados ao abrir o programa | `Seeder` |
| `view` | As janelas (Swing), só componentes visuais | `TelaPrincipal`, `CategoriaView`, `ProdutoView`, `BuscaProdutoView`, `CalculoMargemPrecoView`, `ProdutoHistoricoView` |
| `presenter` | Liga a tela aos dados: reage aos cliques e preenche as telas | `TelaPrincipalPresenter`, `CategoriaPresenter`, `ProdutoPresenter`, `BuscaProdutoPresenter`, `CalculoMargemPrecoPresenter`, `ProdutoHistoricoPresenter` |
| `state` | O padrão State: o "modo" em que a tela está (visualização, inclusão, edição) | `CategoriaState` e 3 modos, `ProdutoState` e 3 modos |
| `projetomvp` | Ponto de entrada do programa | `Projeto2` |

São 35 arquivos `.java` e 6 arquivos `.form` (um para cada tela, criados pelo editor visual do NetBeans).

### A regra de ouro das dependências

O fluxo de chamadas segue sempre o mesmo sentido, de fora para dentro:

1. O usuário clica em algo na **View**.
2. O **Presenter** percebe o clique, lê o que está digitado na View e chama o **Service**.
3. O **Service** valida, aplica a regra e pede ao **Repository** para guardar ou buscar.
4. O **Repository** mexe nas listas de objetos do **Model**.
5. O Presenter volta a olhar o Model e atualiza a View.

Repare que o `model` não conhece ninguém, o `repository` só conhece o `model`, e a `view` não conhece o `service` nem o `repository` (a única ligação com o domínio é a `ProdutoView`, que importa `Categoria` só para tipar o combo de categorias). Só o Presenter conhece todo mundo. Isso é o que torna cada peça fácil de entender, testar e trocar.

```mermaid
flowchart LR
    View["View<br/>janelas Swing, sem lógica"] <--> Presenter["Presenter<br/>ouve os cliques e atualiza a tela"]
    State["State<br/>um objeto por modo"] <--> Presenter
    Presenter --> Service["Service<br/>regras de negócio e cálculos"]
    Service --> Repository["Repository<br/>listas em memória"]
    Seeder["Seeder<br/>carga inicial ao abrir o app"] --> Repository
    Service --> Model["Model<br/>Categoria, Produto, HistoricoPreco"]
    Repository --> Model
```

As setas mostram quem chama quem. Entre a View e o Presenter e entre o State e o Presenter a seta tem duas pontas: a View avisa dos cliques e recebe as atualizações, e o State manda o Presenter reconfigurar a tela. O Seeder só entra em ação uma vez, na abertura.

## 2. Conceitos de base (leia antes do código)

Esta seção reune as ideias que aparecem em todo o projeto. Quando uma explicação mais adiante disser "lembre-se da referência" ou "é o padrão State", é daqui que ela está vindo.

### 2.1 Classe, objeto e construtor

Uma **classe** é uma forma (um molde). Um **objeto** é uma coisa concreta feita com esse molde. `Produto` é a classe; "Livro didático, R$ 45,00, categoria Educação" é um objeto. Para criar um objeto usamos `new`:

```java
Produto p = new Produto("Caneta", 2.20, papelaria);
```

O que acontece por dentro quando o Java executa essa linha:

1. `new` reserva um pedaço da memória (chamada de *heap*) grande o bastante para guardar todos os campos de `Produto`, todos zerados (números em `0`, referências em `null`).
2. O **construtor** (o método com o mesmo nome da classe) roda e preenche os campos.
3. O resultado do `new` é o *endereço* desse pedaço de memória, e é esse endereço que fica guardado na variável `p`.

### 2.2 Referências: a ideia mais importante do projeto

Uma variável de tipo objeto (`Produto p`, `Categoria c`, `List<Produto> lista`) **não contém o objeto**. Ela contém uma *referência*, um endereço que aponta para o objeto. Por isso:

```java
Produto a = new Produto("Caneta", 2.20, papelaria);
Produto b = a;          // b aponta para O MESMO objeto, não é uma cópia
b.setNomeProduto("Lapis");
System.out.println(a.getNomeProduto());   // imprime Lapis
```

Este comportamento sustenta o projeto inteiro:

- O `Seeder` cria uma `Categoria` e a guarda no repositório. Cada `Produto` guarda **a mesma referência** para essa categoria. Se o nome ou o percentual da categoria mudar, todos os produtos dela passam a enxergá-lo, porque nenhum deles tem uma cópia.
- O repositório devolve da lista o *objeto original* (`listar()` devolve a própria lista). Quando o presenter altera um produto, ele está alterando o que está guardado.
- O operador `==` entre objetos compara **endereços** ("são o mesmo objeto?"), não o conteúdo. Para números primitivos (`int`, `double`) `==` compara o valor.
- `null` significa "esta variável não aponta para objeto nenhum". Chamar um método em `null` causa `NullPointerException`.

### 2.3 Encapsulamento: campos privados, getters e setters

Todos os campos das classes de domínio são `private`: só a própria classe pode mexer neles diretamente. Quem está de fora usa métodos públicos: `getX()` para ler e `setX(valor)` para alterar. Isso permite que a classe controle como seus dados mudam (por exemplo, validar no construtor) e que o resto do programa não dependa de como o dado está guardado por dentro.

### 2.4 Interface e polimorfismo

Uma **interface** é uma lista de métodos sem corpo, um contrato. Uma classe que `implements` a interface promete escrever todos eles. No projeto:

```java
public interface ICategoriaRepository { void salvar(Categoria c); ... }
public class CategoriaRepository implements ICategoriaRepository { ... }
```

Em quase todo o código a variável é declarada com o tipo da **interface** e o objeto é criado com a **classe**:

```java
ICategoriaRepository categoriaRepository = new CategoriaRepository();
```

Isso é *polimorfismo*: quem usa `categoriaRepository` só sabe que ele cumpre o contrato e não precisa saber que por dentro é um `ArrayList`. Se amanhã os dados fossem para um banco, bastaria escrever outra classe que implementa a mesma interface e trocar **uma** linha em `Projeto2`.

### 2.5 Listas, for-each e Iterator

`List<Produto>` é uma interface de lista; `ArrayList<Produto>` é a implementação que guarda os elementos em um vetor interno que cresce sozinho. O `<Produto>` entre sinais de menor e maior (*generics*) diz que a lista só aceita `Produto`, e o compilador impede erros de tipo.

O laço `for (Produto p : lista)` (for-each) percorre a lista do primeiro ao último elemento. Existe uma armadilha: **não se pode remover elementos da lista dentro de um for-each**. O `ArrayList` mantém um contador interno de modificações; se ele muda no meio do percurso, o laço lança `ConcurrentModificationException`. A forma segura, usada nos métodos `excluir` dos repositórios, é o `Iterator`, que tem o seu próprio `it.remove()` e mantém o contador coerente:

```java
Iterator<Produto> it = produtos.iterator();
while (it.hasNext()) {
    Produto atual = it.next();   // avança e devolve o próximo
    if (...) it.remove();        // remove o último devolvido por next()
}
```

### 2.6 Exceções

Quando algo inválido acontece, o código faz `throw new IllegalArgumentException("mensagem")`. O `throw` interrompe o método na hora e a execução "sobe" pela pilha de chamadas, saindo de cada método, até encontrar um `try { ... } catch (Exception ex) { ... }`. No projeto, esse `catch` fica sempre nos *listeners* dos botões dentro dos presenters e mostra `JOptionPane.showMessageDialog(view, "Falha: " + ex.getMessage())`. Por isso as regras de negócio (nos services) simplesmente lançam a exceção com uma mensagem clara, e a tela exibe a mensagem sem que o service precise saber o que é uma janela. `IllegalArgumentException` é *unchecked* (herda de `RuntimeException`): o compilador não obriga a declarar nem a capturar.

Um ponto importante: se a exceção é lançada **antes** de qualquer alteração, nenhum dado muda. Por isso os services validam primeiro e só depois alteram os objetos.

### 2.7 Swing, eventos e classes anônimas

**Swing** é a biblioteca gráfica do Java. Uma janela é um `JFrame`; dentro dela ficam componentes: `JButton`, `JTextField`, `JLabel`, `JComboBox`, `JTable`, `JMenuItem`. Eles reagem a *eventos*. Para reagir a um clique, registramos um `ActionListener` no botão. Como `ActionListener` é uma interface com um método, o projeto usa uma **classe anônima**, uma classe sem nome criada e instanciada no mesmo lugar:

```java
view.getBtnSalvar().addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        try { salvar(); }
        catch (Exception ex) { JOptionPane.showMessageDialog(view, "Falha: " + ex.getMessage()); }
    }
});
```

Quando o usuário clica, o Swing chama `actionPerformed`. Como a classe anônima nasce *dentro* do presenter, ela enxerga os campos do presenter (`view`, `salvar()`), por isso consegue chamar `salvar()` direto.

Outros dois componentes aparecem muito:

- **`DefaultTableModel`**: é o "dono dos dados" de uma `JTable`. Para mostrar uma lista, o presenter faz `setRowCount(0)` (apaga as linhas) e `addRow(new Object[]{...})` para cada item.
- **`JComboBox<Categoria>`**: aceita objetos. Para escrever o texto de cada item ele chama `toString()`; por isso `Categoria` sobrescreve `toString()` devolvendo o nome. `getSelectedItem()` devolve o objeto `Categoria` escolhido (não o texto), como `Object`, e o presenter converte com um *cast* `(Categoria)`.

### 2.8 Model-View-Presenter, versão Passive View

O padrão MVP divide cada tela em três papéis:

- **Model**: os dados e as regras do domínio.
- **View**: a janela. Na versão *Passive View* (visão passiva) ela **não tem lógica nenhuma**: só declara os componentes e oferece *getters* para eles (`getBtnSalvar()`, `getTxtNomeProduto()`...). Ela não sabe o que acontece ao clicar.
- **Presenter**: pega a View, registra os listeners nos botões, lê o que o usuário digitou, chama os services e escreve de volta o resultado na View.

Por isso cada `*View` é quase só código gerado pelo NetBeans mais getters, e a lógica toda mora nos `*Presenter`.

### 2.9 O padrão State

As telas de Categoria e de Produto têm *modos* (visualização, inclusão, edição), e em cada modo os botões se comportam de um jeito: em visualização o campo não aceita digitação, em edição aceita. Em vez de espalhar `if (modo == EDICAO)` pelo código, o State transforma **cada modo em um objeto**. O presenter guarda o objeto do modo atual na variável `modo` e repassa a ele o que o usuário pediu (`modo.novo()`, `modo.editar()`...). Cada modo sabe o que fazer e para qual modo passar em seguida. A seção 9 mostra isso em detalhe.

### 2.10 Números, dinheiro e datas

- Valores em dinheiro são `double`, como pede a especificação. `double` guarda números em binário e não representa exatamente muitos decimais (0,1 vira algo como 0,1000000000000000055…). Por isso o preço de venda é arredondado para duas casas com `BigDecimal` e `RoundingMode.HALF_UP` antes de ser guardado.
- Datas são `LocalDate` (dia, mês, ano, sem hora). `LocalDate.now()` devolve hoje; `minusDays(10)` e `plusDays(10)` devolvem uma nova data (o `LocalDate` é imutável, nunca muda no lugar); `isBefore` compara.
- `static` num método significa que ele pertence à classe e não a um objeto: `ValidadorDatasService.podeCalcular(...)` e `CalculoPrecoService.calcularPrecoVenda(...)` são chamados sem criar objeto.
- Uma nota sobre o Swing: o correto, em programas maiores, é criar as janelas dentro de `SwingUtilities.invokeLater`, para rodarem na thread de eventos. Este projeto cria a tela principal direto no `main`, o que funciona bem para este tamanho e foi mantido assim.

## 3. O projeto Maven: `pom.xml` e a estrutura de pastas

O projeto usa o **Maven**, uma ferramenta que sabe compilar, empacotar e executar projetos Java a partir de um arquivo de descrição, o `pom.xml` (*Project Object Model*). O NetBeans lê esse mesmo arquivo, e por isso o projeto funciona do mesmo jeito dentro e fora da IDE.

### 3.1 As pastas

```text
projeto2/
├── pom.xml                      ← descrição do projeto para o Maven
├── src/main/java/br/ufes/       ← TODO o código-fonte que é compilado
│   ├── model/  repository/  service/  seeder/
│   ├── state/  presenter/  view/  projetomvp/
├── target/                      ← GERADA pelo Maven: classes compiladas (.class)
└── antigo/                      ← cópia da versão anterior do projeto (não é compilada)
```

- **`src/main/java`** é a pasta padrão do Maven para o código. O caminho dentro dela repete o nome do pacote: a classe `br.ufes.model.Produto` fica em `src/main/java/br/ufes/model/Produto.java`. O Java exige essa correspondência entre `package` e pasta.
- **`target`** guarda o resultado da compilação (`target/classes/br/ufes/.../*.class`). É lixo recriável: pode ser apagada a qualquer hora (`mvn clean`) e não deve ser enviada ao repositório.
- **`antigo`** tem o código da primeira versão do trabalho. Como está fora de `src/main/java`, o Maven **não a compila**. Ela só serviu de fonte para portar código para a versão nova.

### 3.2 O `pom.xml`, linha a linha

```xml
<?xml version="1.0" encoding="UTF-8"?>
```

Declara que o arquivo é XML e está gravado em UTF-8 (necessário para acentos).

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="..." xsi:schemaLocation="...">
```

A tag raiz. Os atributos `xmlns` dizem qual "vocabulário" de tags o arquivo usa (o do Maven 4.0.0) para que editores validem o conteúdo. Não afetam o programa.

```xml
<modelVersion>4.0.0</modelVersion>
```

A versão do formato do `pom.xml`. É sempre `4.0.0` no Maven 3 e 4.

```xml
<groupId>com.pss</groupId>
<artifactId>projeto2</artifactId>
<version>1.0-SNAPSHOT</version>
<packaging>jar</packaging>
```

A "identidade" do projeto, no formato *grupo : nome : versão*. `SNAPSHOT` quer dizer "versão em desenvolvimento". `packaging` `jar` diz que o produto final é um arquivo `.jar` (um zip com as classes).

```xml
<properties>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <maven.compiler.release>21</maven.compiler.release>
    <exec.mainClass>br.ufes.projetomvp.Projeto2</exec.mainClass>
</properties>
```

Três configurações:

- `project.build.sourceEncoding`: o Maven lê os `.java` como UTF-8. Sem isso, textos como "Educação" no `Seeder` poderiam virar caracteres quebrados.
- `maven.compiler.release`: compila para o Java 21, como exige a especificação. O compilador recusa recursos mais novos que 21.
- `exec.mainClass`: nome completo (pacote + classe) da classe que contém o `main`. O plugin `exec` do Maven lê essa propriedade para saber o que executar.

```xml
</project>
```

Fecha o arquivo.

### 3.3 O que o `pom.xml` não tem, e por quê

Não há `<dependencies>`: o Swing, as coleções, `BigDecimal` e `LocalDate` fazem parte do próprio JDK, então nenhuma biblioteca externa é necessária. Também não há `<build><plugins>`: o Maven usa plugins padrão (compilador, `jar`) com a configuração herdada das propriedades acima.

Os comandos usuais são `mvn compile` (compila) e `mvn exec:java` (executa a classe indicada em `exec.mainClass`). Eles não foram executados durante a escrita deste guia; a compilação do código foi conferida diretamente com o `javac`.

## 4. O ponto de entrada: `Projeto2`

Tudo começa em `Projeto2.main`. Essa classe é chamada de **raiz de composição**: ela não tem regra nenhuma, só cria os objetos principais e os liga uns aos outros. Passar para um objeto, pelo construtor, aquilo de que ele precisa (em vez de ele mesmo criar) tem nome: *injeção de dependência*.

```java
package br.ufes.projetomvp;
```

Diz a que pacote a classe pertence (e, portanto, em que pasta o arquivo deve estar).

```java
import br.ufes.presenter.TelaPrincipalPresenter;
import br.ufes.repository.CategoriaRepository;
import br.ufes.repository.HistoricoPrecoRepository;
import br.ufes.repository.ICategoriaRepository;
import br.ufes.repository.IHistoricoPrecoRepository;
import br.ufes.repository.IProdutoRepository;
import br.ufes.repository.ProdutoRepository;
import br.ufes.seeder.Seeder;
import br.ufes.view.TelaPrincipal;
```

Os `import` trazem para perto os nomes de classes de outros pacotes. Sem eles seria preciso escrever o nome completo (`br.ufes.view.TelaPrincipal`) a cada uso. Eles não executam nada: são só "atalhos de nome" resolvidos na compilação.

```java
public class Projeto2 {
    public static void main(String[] args) {
```

O Java, ao ser iniciado, procura um método exatamente com esta assinatura: `public` (visível de fora), `static` (não precisa de objeto para ser chamado), `void` (não devolve valor), `main`, recebendo um vetor de textos `String[] args` (argumentos da linha de comando, que o programa não usa).

```java
        TelaPrincipal telaPrincipal = new TelaPrincipal();
```

Cria o **objeto** da janela principal. O construtor de `TelaPrincipal` chama `initComponents()`, que cria o menu e posiciona tudo, mas a janela **ainda não aparece**: criar uma janela e mostrá-la são duas etapas. Quem a mostra é o presenter, mais abaixo.

```java
        ICategoriaRepository categoriaRepository = new CategoriaRepository();
        IProdutoRepository produtoRepository = new ProdutoRepository();
        IHistoricoPrecoRepository historicoRepository = new HistoricoPrecoRepository();
```

Cria os três repositórios, cada um com sua lista vazia. As variáveis têm o tipo da **interface** e os objetos são das **classes** concretas (polimorfismo, seção 2.4). Existe **uma única instância** de cada: todas as telas recebem essa mesma referência, e por isso uma categoria incluída na tela de categorias aparece na tela de produto.

```java
        Seeder seeder = new Seeder(categoriaRepository, produtoRepository, historicoRepository);
```

Executa a carga inicial. O trabalho todo acontece **dentro do construtor** do `Seeder`: ao terminar essa linha, os repositórios já têm 7 categorias e 21 produtos, cada um com seu primeiro registro de histórico. A variável `seeder` nunca mais é usada, e não precisa ser.

```java
        TelaPrincipalPresenter telaPrincipalPresenter = new TelaPrincipalPresenter(
            telaPrincipal, categoriaRepository, produtoRepository, historicoRepository);
    }
}
```

Cria o presenter da tela principal, entregando a janela e os três repositórios. O construtor do presenter registra os listeners dos itens de menu e chama `view.setVisible(true)`: só **agora** a janela aparece. Como o Seeder rodou antes, o usuário já encontra dados na primeira interação, que é o que a especificação pede (§12).

### O que mantém o programa vivo depois do `main`

O método `main` termina nessa chave final, mas o programa continua. Ao mostrar uma janela, o Swing inicia uma *thread* própria, a de despacho de eventos (EDT), que fica esperando cliques e teclas. Enquanto houver uma janela aberta, essa thread mantém a JVM viva. Os presenters também não são coletados pelo *garbage collector*, porque cada listener (classe anônima) guarda uma referência para o presenter que o criou, e a janela guarda o listener. A janela principal usa `EXIT_ON_CLOSE`: ao fechá-la, a JVM encerra.

### Observações sobre o estado atual

- O `historicoRepository` é criado **antes** do `Seeder` porque o Seeder grava nele o primeiro registro de cada produto. Depois é repassado ao `TelaPrincipalPresenter`, que o entrega às telas que precisam dele: produto (para abrir o histórico), busca (para excluir produtos) e cálculo.
- As variáveis `seeder` e `telaPrincipalPresenter` são atribuídas e não lidas. Isso compila e funciona; o código poderia simplesmente chamar `new Seeder(...)` sem guardar o resultado.

## 5. O Model: `Categoria`, `Produto` e `HistoricoPreco`

O pacote `model` guarda as três "coisas" do negócio. Nenhuma delas conhece telas, listas de repositório ou services: são só dados mais as regras mínimas para que fiquem coerentes.

As relações entre elas:

- Um `Produto` **tem uma** `Categoria` (muitos produtos podem apontar para a mesma categoria).
- Cada cálculo de preço gera um `HistoricoPreco`, um registro que aponta para o produto **pelo id**. Um produto pode ter vários registros; eles ficam no repositório de históricos, não dentro do `Produto`.

### 5.1 `Categoria`

```java
package br.ufes.model;

public class Categoria{
    private int idCategoria;
    private String nomeCategoria;
    private double percentualLucro;
```

Três campos privados. `int` e `double` são tipos primitivos e começam em `0` / `0.0`; `String` é objeto e começa em `null`. O `idCategoria` **não** é definido pelo construtor: quem o atribui é o repositório, ao salvar (seção 6). Isso tem uma consequência: uma categoria que ainda não foi salva tem id `0`, o mesmo número da primeira categoria salva. Por isso o id só deve ser usado para objetos que já estão no repositório.

```java
    public Categoria(String nomeCategoria, double percentualLucro){
        if(nomeCategoria.isBlank()){
            throw new IllegalArgumentException("Nome de categoria nao pode ser vazio");
        }
        if(percentualLucro < 0){
            throw new IllegalArgumentException("Percentual de lucro nao pode ser menor que zero");
        }
        this.nomeCategoria = nomeCategoria;
        this.percentualLucro = percentualLucro;
    }
```

O **construtor** recebe os dois dados e **valida antes de guardar**. `isBlank()` é verdadeiro para texto vazio ou só com espaços, o que atende à regra "nome não pode ser composto só de espaços". Se uma regra falha, o `throw` interrompe o construtor: o objeto **nunca chega a existir** em estado inválido. `this.nomeCategoria = nomeCategoria` usa `this` para distinguir o campo (esquerda) do parâmetro (direita), que têm o mesmo nome. Um detalhe: se alguém passar `null` como nome, `isBlank()` falha com `NullPointerException`; por isso `CategoriaService` testa `null` antes de chegar aqui.

```java
    public int getIdCategoria(){ return idCategoria; }
    public String getNomeCategoria(){ return nomeCategoria; }
    public double getPercentualLucro() { return percentualLucro; }
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }
    public void setNomeCategoria(String nomeCategoria) { this.nomeCategoria = nomeCategoria; }
    public void setPercentualLucro(double percentualLucro) { this.percentualLucro = percentualLucro; }
```

Getters e setters comuns (no arquivo cada um ocupa várias linhas; estão resumidos aqui). Note que os setters de nome e percentual **não validam**; a validação de edição está no `CategoriaService.editar`, que confere tudo antes de chamar os setters.

```java
    public String toString(){
        return nomeCategoria;
    }
```

Todo objeto Java herda de `Object` um `toString()` que, por padrão, devolve algo como `br.ufes.model.Categoria@1b6d3586`. Aqui ele é **sobrescrito** para devolver o nome. É isso que faz o `JComboBox` da tela de produto mostrar "Educação" em vez desse código, e também o que aparece em mensagens como "Categoria: X salva".

### 5.2 `Produto`

```java
public class Produto {
    private int idProduto;
    private String nomeProduto;
    private double precoCusto;
    private Categoria categoria;
    private double margemLucro;
    private double precoVenda;
```

Seis dados “próprios”. `categoria` é uma **referência** para um objeto `Categoria` que vive no repositório de categorias; o produto não tem uma cópia.

Por que `margemLucro` e `precoVenda` ficam guardados no produto, se poderiam ser calculados na hora a partir da categoria? Porque a especificação diz que a tela deve mostrar **o resultado do último cálculo**, e não o percentual atual da categoria. Se o usuário muda a margem da categoria de 25% para 30%, o produto continua exibindo 25% e o preço antigo até o próximo cálculo. Esses dois campos são, portanto, uma *fotografia* do último cálculo. Antes de qualquer cálculo valem `0.0`.

```java
    public Produto(String nomeProduto, double precoCusto, Categoria categoria){
        if(nomeProduto.isBlank()){
            throw new IllegalArgumentException("Nome de de produto nao pode ser vazio");
        }
        if(precoCusto < 0){
            throw new IllegalArgumentException("Preco de custo deve ser maior que zero");
        }
        if(categoria == null){
            throw new IllegalArgumentException("Categoria nao pode ser nulo");
        }
        this.nomeProduto = nomeProduto;
        this.precoCusto = precoCusto;
        this.categoria = categoria;
    }
```

O construtor protege três regras: nome não vazio, preço não negativo e categoria obrigatória. Repare que a regra do preço aqui é `< 0` (aceita zero), enquanto a mensagem fala em "maior que zero". A regra completa “preço maior que zero” é aplicada no `ProdutoService`, que roda antes. O construtor **não** cria nenhum histórico: os registros de cálculo de um produto ficam no repositório de históricos (seções 5.3 e 6.4) e só passam a existir quando um cálculo acontece. Por isso um produto recém-cadastrado tem margem e preço de venda `0.0` e nenhum registro.

```java
    public int getIdProduto() { return idProduto; }
    public void setIdProduto(int id){ this.idProduto = id; }
    public String getNomeProduto() { ... }   public void setNomeProduto(String nomeProduto) { ... }
    public double getPrecoCusto() { ... }    public void setPrecoCusto(double precoCusto) { ... }
    public Categoria getCategoria() { ... }  public void setCategoria(Categoria categoria) { ... }
    public double getMargemLucro() { ... }   public void setMargemLucro(double margemLucro) { ... }
    public double getPrecoVenda() { ... }    public void setPrecoVenda(double precoVenda) { ... }
```

Todos são acessores simples. Quem altera `margemLucro` e `precoVenda` são o `CalculoPrecoService` e o `Seeder`; as telas de inclusão e edição nunca os alteram (requisito §4.2). O `Produto` também não tem nenhum método de histórico: para saber os cálculos de um produto é preciso perguntar ao repositório de históricos.

### 5.3 `HistoricoPreco`

Um `HistoricoPreco` é o **registro de um único cálculo de preço de um único produto**. Cada vez que o cálculo global roda, nasce um registro por produto. O sistema guarda todos eles no repositório de históricos (seção 6.4), e a tela de histórico de um produto lista os registros que apontam para ele.

```java
package br.ufes.model;

import java.time.LocalDate;

public class HistoricoPreco {
    private final int idProduto;
    private final LocalDate data;
    private final double percentualLucro;
    private final double precoVenda;
```

Quatro campos, todos `final`: recebem valor uma única vez, no construtor, e **nunca mais mudam**. Não existe nenhum setter. Como o `LocalDate` também é imutável, o registro inteiro é imutável, o que cumpre a regra “registros históricos permanecem inalterados” (§4.3).

O registro liga-se ao produto pelo **id** (`idProduto`), e não por uma referência ao objeto `Produto`. Com isso ele é só quatro valores simples, não depende de o produto ter sido editado depois e é fácil de comparar (`==` entre dois `int`). Como o contador de ids do repositório de produtos nunca reaproveita um número, um id identifica o mesmo produto para sempre.

```java
    public HistoricoPreco(int idProduto, LocalDate data, double percentualLucro, double precoVenda) {
        if(data == null){
            throw new IllegalArgumentException("Data do calculo nao pode ser nula");
        }
        if(percentualLucro < 0){
            throw new IllegalArgumentException("Percentual de lucro nao pode ser menor que zero");
        }
        if(precoVenda < 0){
            throw new IllegalArgumentException("Preco de venda nao pode ser menor que zero");
        }
        this.idProduto = idProduto;
        this.data = data;
        this.percentualLucro = percentualLucro;
        this.precoVenda = precoVenda;
    }
```

O construtor valida antes de guardar: a data é obrigatória (regra 13.6) e o percentual e o preço não podem ser negativos. Se algo falha, o `throw` impede que o objeto exista. Repare que **o percentual é copiado** para dentro do registro: ele guarda o número que valia no dia do cálculo, e não uma referência à categoria. Por isso mudar a margem da categoria depois não altera registros antigos.

```java
    public int getIdProduto() { return idProduto; }
    public LocalDate getData() { return data; }
    public double getPercentualLucro() { return percentualLucro; }
    public double getPrecoVenda() { return precoVenda; }
```

Só getters. Um exemplo de registro, criado pelo Seeder para o "Livro didático" (id 0): `new HistoricoPreco(0, hoje.minusDays(10), 25.0, 56.25)`.

## 6. Os repositórios: onde os dados ficam guardados

Um **repositório** é a "prateleira" de um tipo de objeto: sabe guardar, listar, achar, trocar e remover, e não sabe de regras de negócio nem de telas. Aqui a prateleira é uma `ArrayList` em memória. Cada tipo tem uma **interface** (o contrato) e uma **classe** que a implementa.

### 6.1 Os contratos (`ICategoriaRepository` e `IProdutoRepository`)

```java
public interface IProdutoRepository {
    void salvar(Produto produto);
    List<Produto> listar();
    void excluir(Produto produto);
    void editar(Produto produto);
    Produto buscarPorId(int id);
}
```

`ICategoriaRepository` é igual, trocando `Produto` por `Categoria`. Em uma interface os métodos não têm corpo (terminam em `;`) e são automaticamente `public`. Quem recebe um `IProdutoRepository` pode chamar apenas estes cinco métodos, sem saber nada do resto.

| Método | O que promete |
| --- | --- |
| `salvar(x)` | Colocar um objeto **novo** no repositório e dar a ele um id |
| `listar()` | Devolver todos os objetos guardados |
| `excluir(x)` | Remover o objeto de mesmo id |
| `editar(x)` | Trocar o objeto guardado que tem o mesmo id |
| `buscarPorId(id)` | Devolver o objeto com aquele id, ou `null` se não existir |

### 6.2 `ProdutoRepository`, linha a linha

```java
public class ProdutoRepository implements IProdutoRepository{
    private List<Produto> produtos;
    private int contadorId;
    
    public ProdutoRepository(){
        produtos = new ArrayList<>();
        contadorId = 0;
    }
```

`implements IProdutoRepository` obriga a classe a escrever os cinco métodos (o compilador reclama se faltar algum). Dois campos privados: a lista que guarda tudo e o `contadorId`, um número que só cresce e serve para distribuir ids. O construtor cria a lista vazia e zera o contador. Esses dois campos são **o banco de dados inteiro** do sistema.

```java
    @Override
    public Produto buscarPorId(int id){
        for (Produto produto : produtos) {
            if (produto.getIdProduto() == id) {
                return produto;
            }
        }
        return null;
    }
```

`@Override` é uma anotação que avisa o compilador: "este método implementa um da interface"; se o nome ou os parâmetros estiverem errados, ele acusa erro. O método faz uma **busca linear**: percorre a lista e, no primeiro produto cujo id seja igual a `id`, devolve **aquele mesmo objeto** (referência, não cópia). Se o laço termina sem achar, devolve `null`. Aqui `==` compara dois `int`, então é comparação de valor.

```java
    @Override
    public void salvar(Produto produto){
        if(produto == null){
            throw new IllegalArgumentException("Produto nao pode ser nula");
        }
        produto.setIdProduto(contadorId);
        produtos.add(produto);
        contadorId++;  
    }
```

Primeiro rejeita `null`. Depois **atribui ao produto o id atual do contador**, acrescenta o produto no fim da lista e só então incrementa o contador. O primeiro produto salvo recebe id 0, o segundo 1, e assim por diante. Como o contador nunca diminui, **um id nunca é reaproveitado**, nem depois de uma exclusão.

Uma armadilha: `salvar` sempre dá um id novo e sempre acrescenta. Se o mesmo objeto for passado duas vezes, ele entra duas vezes na lista com ids diferentes. Por isso é `salvar` para objetos novos e `editar` para objetos que já existem.

```java
    @Override
    public void excluir(Produto produto){
        if(produto == null){
            throw new IllegalArgumentException("Produto nao pode ser nulo");
        }
        Iterator<Produto> it = produtos.iterator();
        while(it.hasNext()) {
            Produto produtoAtual = it.next();
            if (produtoAtual.getIdProduto() == produto.getIdProduto()) {
                it.remove();
            }
        }
    }
```

Usa o `Iterator` pela razão da seção 2.5: remover durante um for-each lançaria `ConcurrentModificationException`. `it.next()` avança para o próximo elemento; `it.remove()` apaga o último elemento devolvido por `next()`. A comparação é **por id**, não por identidade do objeto. O `null` aparece quando o id procurado não existe: `ProdutoService.excluir` chama `buscarPorId` e entrega o resultado aqui, então excluir um id inexistente cai neste `throw`.

```java
    @Override
    public List<Produto> listar(){
        return produtos;
    }
```

Devolve **a própria lista interna**, sem cópia. Vantagem: simples e rápido, e as telas sempre veem o estado atual. Cuidado: quem recebe essa lista pode modificá-la direto (`listar().add(...)`), contornando as regras. Por convenção do projeto, ninguém faz isso. Outra consequência: **a ordem das linhas das tabelas = a ordem da lista**, e os presenters dependem disso para saber qual objeto uma linha representa (`lista.get(linha)`).

```java
    @Override
    public void editar(Produto produto){
        if(produto == null){
            throw new IllegalArgumentException("produto nao pode ser nula");
        }
        for (int i = 0; i < produtos.size(); i++) {
            Produto produtoSelecionado = produtos.get(i);
            if (produtoSelecionado.getIdProduto() == produto.getIdProduto()) {
                produtos.set(i, produto);
            }
        }
    }
}
```

Percorre a lista com índice. Ao achar o produto de mesmo id, `set(i, produto)` **substitui a posição `i`** pelo objeto recebido. No fluxo real o `ProdutoService.editar` já alterou o próprio objeto que está na lista (mesma referência), então aqui o `set` coloca na posição o mesmo objeto que já estava lá: é inofensivo e mantém o contrato correto caso alguém passe um objeto diferente com o mesmo id. A ordem da lista não muda.

### 6.3 `CategoriaRepository`

É a mesma classe com `Categoria` no lugar de `Produto`, `getIdCategoria()` no lugar de `getIdProduto()` e as mensagens de erro adaptadas. O arquivo tem um comentário do autor explicando o `contadorId`: ele quer que o id acompanhe a posição na lista (primeiro item id 0, segundo id 1). Isso vale enquanto não há exclusões; depois que uma categoria some, as posições se deslocam e os ids não. Por isso **nenhum código usa o id como índice**: o id só é comparado, nunca usado em `get(...)`.

Exemplo do que acontece por dentro: o Seeder salva sete categorias e elas recebem ids 0 a 6. O usuário cria a categoria "Brinquedos", que recebe o id **7**, e depois a exclui (ela não tem produtos, então a exclusão é permitida). Quando ele criar a próxima categoria, ela recebe o id **8**, e não o 7 de volta, porque o contador só cresce.

### 6.4 `IHistoricoPrecoRepository` e `HistoricoPrecoRepository`

Este repositório guarda **todos os registros de cálculo de todos os produtos**, em uma única lista, e responde às perguntas que services e telas fazem sobre o histórico. É a única fonte do histórico: o `Produto` não guarda nada disso.

```java
public interface IHistoricoPrecoRepository {
    void salvar(HistoricoPreco historico);
    List<HistoricoPreco> listarPorProduto(Produto produto);
    LocalDate buscarDataUltimoCalculo();
    void excluirPorProduto(Produto produto);
}
```

| Método | O que promete |
| --- | --- |
| `salvar(registro)` | Guardar um registro novo |
| `listarPorProduto(produto)` | Devolver os registros de um produto, **do mais recente para o mais antigo** |
| `buscarDataUltimoCalculo()` | Devolver a data mais recente entre **todos** os registros, ou `null` se não há nenhum |
| `excluirPorProduto(produto)` | Remover todos os registros de um produto |

```java
public class HistoricoPrecoRepository implements IHistoricoPrecoRepository {
    private List<HistoricoPreco> historicos;

    public HistoricoPrecoRepository(){
        this.historicos = new ArrayList<>();
    }

    @Override
    public void salvar(HistoricoPreco historico){
        if(historico == null){
            throw new IllegalArgumentException("Historico nao pode ser nulo");
        }
        historicos.add(historico);
    }
```

Uma única lista guarda os registros **na ordem em que foram salvos**, o que equivale à ordem cronológica de criação. `salvar` rejeita `null` e acrescenta no fim. Diferente dos repositórios de categoria e de produto, aqui não há contador de ids: ninguém precisa achar um registro isolado, só listar os de um produto.

```java
    @Override
    public List<HistoricoPreco> listarPorProduto(Produto produto){
        if(produto == null){
            throw new IllegalArgumentException("Produto nao pode ser nulo");
        }
        List<HistoricoPreco> doProduto = new ArrayList<>();
        for (int i = historicos.size() - 1; i >= 0; i--) {
            HistoricoPreco historico = historicos.get(i);
            if (historico.getIdProduto() == produto.getIdProduto()) {
                doProduto.add(historico);
            }
        }
        doProduto.sort(Comparator.comparing(HistoricoPreco::getData).reversed());
        return doProduto;
    }
```

O que este método faz, passo a passo:

1. Cria uma **lista nova** (`doProduto`). Quem chama recebe uma cópia, então não consegue bagunçar a lista interna do repositório, ao contrário do `listar()` dos outros repositórios, que devolve a própria lista.
2. Percorre `historicos` **de trás para frente** (`i` começa no último índice e diminui), copiando os registros cujo `idProduto` é o do produto pedido. Como o fim da lista tem o que foi salvo por último, a cópia já nasce quase em ordem do mais novo para o mais velho.
3. Ordena por data decrescente. `Comparator.comparing(HistoricoPreco::getData)` cria um comparador que extrai a data de cada registro (`HistoricoPreco::getData` é uma referência de método) e `.reversed()` inverte para "mais recente primeiro". A ordenação do `List.sort` é **estável**: registros com a mesma data mantêm a ordem que tinham.

Exemplo: o Lápis tem um registro do Seeder (hoje menos 10 dias) e um do cálculo de hoje. O método devolve `[registro de hoje, registro de 10 dias atrás]`, que é o que a tela de histórico exibe (§9.3 da especificação).

```java
    @Override
    public LocalDate buscarDataUltimoCalculo(){
        LocalDate ultima = null;
        for (HistoricoPreco historico : historicos) {
            if (ultima == null || historico.getData().isAfter(ultima)) {
                ultima = historico.getData();
            }
        }
        return ultima;
    }
```

Um *máximo acumulado*: começa em `null` ("ainda não vi nenhuma data") e, para cada registro, guarda a data se for a primeira vista (`ultima == null`) ou se for posterior à que já está guardada (`isAfter`). O `||` é de curto-circuito, então `isAfter` nunca é chamado com `null`. O método olha **todos os registros de todos os produtos**, e é isso que torna o intervalo de 10 dias *global* (§4.5): a data do último cálculo é uma só para o sistema inteiro. Sem nenhum registro, devolve `null`, e o `ValidadorDatasService` trata `null` como "pode calcular".

```java
    @Override
    public void excluirPorProduto(Produto produto){
        if(produto == null){
            throw new IllegalArgumentException("Produto nao pode ser nulo");
        }
        Iterator<HistoricoPreco> it = historicos.iterator();
        while(it.hasNext()) {
            HistoricoPreco historicoAtual = it.next();
            if (historicoAtual.getIdProduto() == produto.getIdProduto()) {
                it.remove();
            }
        }
    }
}
```

Remove todos os registros do produto, com o mesmo `Iterator` dos outros repositórios (seção 2.5). É chamado pelo `ProdutoService.excluir`, para que excluir um produto não deixe registros "órfãos" no sistema.

### 6.5 Memória e vida dos dados

Os três repositórios são criados em `Projeto2.main` e vivem enquanto a JVM viver. Ao fechar o programa, a memória é liberada e tudo se perde; ao abrir de novo, o Seeder recria os dados iniciais. Não há arquivo nem banco de dados.

## 7. Os services: as regras de negócio

O **service** é a camada que sabe *o que pode e o que não pode*. Ele recebe dados já extraídos da tela (um texto, um número, um objeto), confere as regras e, só se tudo estiver certo, pede ao repositório para guardar. Quando algo está errado, lança `IllegalArgumentException` com uma mensagem em português; o presenter mostra essa mensagem. O service nunca importa uma classe de `view`.

Um princípio vale para todos: **validar tudo antes de alterar qualquer coisa**. Assim, uma operação inválida não deixa o sistema "meio mudado".

### 7.1 `CategoriaService`

```java
public class CategoriaService {
    private ICategoriaRepository categoriaRepository;
    private IProdutoRepository produtoRepository;

    public CategoriaService(ICategoriaRepository categoriaRepository, IProdutoRepository produtoRepository){
        this.categoriaRepository = categoriaRepository;
        this.produtoRepository = produtoRepository;
    }
```

O service guarda duas dependências, recebidas pelo construtor. Ele precisa do repositório de **produtos** só para uma pergunta: "esta categoria tem produtos?", necessária na exclusão. Os tipos são as interfaces, então o service não sabe se por trás há listas em memória ou outra coisa.

```java
    public void salvar(String nomeCategoria, double percentualLucro){
        if (nomeCategoria == null || nomeCategoria.isBlank()) {
            throw new IllegalArgumentException("O nome da categoria nao pode ser vazio.");
        }
        if (percentualLucro < 0) {
            throw new IllegalArgumentException("O percentual de lucro nao pode ser menor que zero.");
        }
        validarNomeDuplicado(nomeCategoria, null);
        Categoria categoria = new Categoria(nomeCategoria, percentualLucro);
        categoriaRepository.salvar(categoria);
    }
```

A ordem importa. Primeiro `nomeCategoria == null || ...isBlank()`: o `||` é de **curto-circuito**, então se o nome for `null` o Java nem chega a avaliar `isBlank()` (que quebraria). Depois o percentual (`>= 0` é a regra 13.5). Depois a checagem de nome repetido, passando `null` como segundo argumento porque ainda não existe categoria "atual" a ignorar. Só então o objeto é criado com `new` (o construtor de `Categoria` valida de novo, como uma segunda trava) e entregue ao repositório, que lhe dá o id.

```java
    public void editar(Categoria categoria, String nomeCategoria, double percentualLucro){
        if (categoria == null) {
            throw new IllegalArgumentException("Categoria nao selecionada para edicao.");
        }
        if (nomeCategoria == null || nomeCategoria.isBlank()) { ... }
        if (percentualLucro < 0) { ... }
        validarNomeDuplicado(nomeCategoria, categoria);
        categoria.setNomeCategoria(nomeCategoria);
        categoria.setPercentualLucro(percentualLucro);
        categoriaRepository.editar(categoria);
    }
```

Mesma ideia, mas agora a categoria já existe. Os três testes e a checagem de duplicado vêm **antes** dos dois `set...`. Se qualquer um falhar, a categoria continua intacta. Passados os testes, os setters alteram **o objeto que está na lista** (referência compartilhada) e `categoriaRepository.editar` confirma a troca. Como todos os produtos apontam para este mesmo objeto, eles passam a ver o novo nome e o novo percentual imediatamente, mas **nada recalcula**: o preço de venda guardado em cada produto e os históricos permanecem como estavam (regra 10.3 da especificação).

```java
    public void excluir(int id){
        if(id < 0){
            throw new IllegalArgumentException("Nao tem categoria com id menor que zero");
        }
        validarExclusao(id);
        Categoria categoriaBuscada = categoriaRepository.buscarPorId(id);
        categoriaRepository.excluir(categoriaBuscada);
    }

    public void validarExclusao(int id){
        for (Produto produto : produtoRepository.listar()) {
            if (produto.getCategoria().getIdCategoria() == id) {
                throw new IllegalArgumentException("Existem produtos associados a esta categoria. Ela nao pode ser excluida.");
            }
        }
    }
```

`excluir` recebe o **id** (não o objeto): rejeita id negativo, chama `validarExclusao` e só então busca e remove. `validarExclusao` percorre todos os produtos e, no primeiro cuja categoria tem aquele id, lança a exceção: a categoria fica no repositório e o usuário recebe a mensagem. Ele é `public` de propósito: o `CategoriaPresenter` o chama **antes** de abrir a caixa "Deseja realmente excluir?", para não perguntar uma coisa que será recusada em seguida.

```java
    public List<Categoria> listar(){
        return categoriaRepository.listar();
    }

    private void validarNomeDuplicado(String nomeCategoria, Categoria categoriaAtual){
        String nomeNovo = nomeCategoria.trim();
        for (Categoria existente : categoriaRepository.listar()) {
            if (existente == categoriaAtual) {
                continue;
            }
            if (existente.getNomeCategoria().trim().equalsIgnoreCase(nomeNovo)) {
                throw new IllegalArgumentException("Ja existe uma categoria com o nome " + nomeNovo + ".");
            }
        }
    }
```

`validarNomeDuplicado` é privado (detalhe interno). `trim()` tira espaços das pontas e `equalsIgnoreCase` ignora maiúsculas e minúsculas, então "EDUCAÇÃO", " educação" e "Educação" são o mesmo nome. A linha `if (existente == categoriaAtual) continue;` compara **identidade**: quando estamos editando, a própria categoria está na lista e não pode ser considerada duplicada de si mesma (senão seria impossível salvar sem mudar o nome). `continue` pula para a próxima volta do laço. Repare que o `trim()` só vale para a comparação: o nome gravado é o texto como foi digitado.

### 7.2 `ProdutoService`

```java
public class ProdutoService{
    private IProdutoRepository produtoRepository;
    private ICategoriaRepository categoriaRepository;
    private IHistoricoPrecoRepository historicoRepository;

    public ProdutoService(IProdutoRepository produtoRepository, ICategoriaRepository categoriaRepository,
                          IHistoricoPrecoRepository historicoRepository){ ... }
```

Recebe três repositórios: o de produtos (onde guarda), o de categorias (para conferir que a categoria escolhida existe) e o de históricos (para apagar os registros de um produto quando ele é excluído).

```java
    public void salvar(String nomeProduto, double precoCusto, Categoria categoria){
        validar(nomeProduto, precoCusto, categoria);
        Produto produto = new Produto(nomeProduto, precoCusto, categoria);
        produtoRepository.salvar(produto);
    }

    public void editar(Produto produto, String nomeProduto, double precoCusto, Categoria categoria){
        if (produto == null) {
            throw new IllegalArgumentException("Produto nao selecionado para edicao.");
        }
        validar(nomeProduto, precoCusto, categoria);
        produto.setNomeProduto(nomeProduto);
        produto.setPrecoCusto(precoCusto);
        produto.setCategoria(categoria);
        produtoRepository.editar(produto);
    }
```

`salvar` e `editar` compartilham o método `validar`, então as duas portas aplicam exatamente as mesmas regras. Na edição só nome, preço de custo e categoria mudam; `margemLucro` e `precoVenda` **não são tocados** (são dados calculados), e o histórico também não. Importante: a edição chama `produtoRepository.editar` (e não `salvar`), por isso o produto continua com o mesmo id e a mesma posição na lista.

```java
    public void excluir(int id){
        if(id < 0){
            throw new IllegalArgumentException("Nao tem produto com id menor que zero");
        }
        Produto produtoBuscado = produtoRepository.buscarPorId(id);
        produtoRepository.excluir(produtoBuscado);
        historicoRepository.excluirPorProduto(produtoBuscado);
    }

    public List<Produto> listar() { return produtoRepository.listar(); }
```

`excluir` busca o produto pelo id, remove-o do repositório de produtos e **em seguida** remove os registros de histórico dele, para não sobrar registro de um produto que não existe mais. A ordem protege o sistema: se o id não existir, `buscarPorId` devolve `null` e a primeira chamada (`produtoRepository.excluir`) já lança "Produto nao pode ser nulo", antes de qualquer outra alteração.

```java
    private void validar(String nomeProduto, double precoCusto, Categoria categoria){
        if (nomeProduto == null || nomeProduto.isBlank()) {
            throw new IllegalArgumentException("Produto deve ter um nome.");
        }
        if (Double.isNaN(precoCusto) || Double.isInfinite(precoCusto) || precoCusto <= 0) {
            throw new IllegalArgumentException("O preco de custo deve ser maior que zero.");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("O produto deve pertencer a uma categoria.");
        }
        if (categoriaRepository.buscarPorId(categoria.getIdCategoria()) == null) {
            throw new IllegalArgumentException("A categoria selecionada nao existe.");
        }
    }
```

Quatro regras, nesta ordem: nome obrigatório (não só espaços); preço maior que zero; categoria informada; categoria existente no repositório. Sobre o preço: `Double.parseDouble("NaN")` e `"Infinity"` são aceitos pelo Java como textos válidos. Como qualquer comparação com `NaN` é sempre falsa, `NaN <= 0` não seria pego, por isso há testes explícitos. A última regra procura a categoria **pelo id**: uma categoria que foi excluída enquanto a janela de produto estava aberta não passa mais.

### 7.3 `ValidadorDatasService`

```java
public class ValidadorDatasService{
     private static final int DIAS_LIMITE = 10;

    public static boolean podeCalcular(LocalDate ultimaDataCalculada) {
        if (ultimaDataCalculada == null) {
            return true;
        }
        LocalDate dataPermitida = ultimaDataCalculada.plusDays(DIAS_LIMITE);
        return !LocalDate.now().isBefore(dataPermitida);
    }
}
```

`private static final int DIAS_LIMITE = 10` é uma **constante**: `final` impede mudar o valor, `static` faz existir uma só para a classe toda. O método responde à pergunta "já posso calcular de novo?". Se nunca houve cálculo (`null`), sim. Caso contrário calcula a **data permitida** (última data + 10 dias) e responde `!hoje.isBefore(dataPermitida)`, isto é, "hoje **não** é antes da data permitida". Exemplo: último cálculo em 30/09; data permitida 10/10. Em 09/10 `hoje.isBefore(10/10)` é verdadeiro, o `!` o inverte e a resposta é **não**. Em 10/10 `isBefore` é falso, a resposta é **sim**: o décimo dia já conta. É por isso que o Seeder usa `hoje - 10 dias`: assim o primeiro cálculo real já está liberado.

### 7.4 `CalculoPrecoService`

```java
public class CalculoPrecoService {
    private IProdutoRepository produtoRepository;
    private IHistoricoPrecoRepository historicoRepository;

    public CalculoPrecoService(IProdutoRepository produtoRepository, IHistoricoPrecoRepository historicoRepository) {
        this.produtoRepository = produtoRepository;
        this.historicoRepository = historicoRepository;
    }
```

Depende de dois repositórios: o de produtos (o cálculo atua sobre todos eles) e o de históricos (onde consulta a data do último cálculo e grava os registros novos).

```java
    public static double calcularPrecoVenda(double precoCusto, double percentualLucro) {
        double precoVenda = precoCusto * (1 + percentualLucro / 100);
        return BigDecimal.valueOf(precoVenda).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
```

A fórmula da especificação: preço de venda = custo × (1 + percentual / 100). Com custo 45,00 e percentual 25: 25/100 = 0,25; 1 + 0,25 = 1,25; 45 × 1,25 = 56,25. Depois vem o arredondamento: `BigDecimal.valueOf(precoVenda)` converte o `double` pelo seu texto decimal (evita os resíduos binários do tipo 1,5600000000000003), `setScale(2, RoundingMode.HALF_UP)` mantém 2 casas e arredonda para cima quando o dígito descartado é 5 ou mais, e `.doubleValue()` volta para `double`. Exemplo: 3,33 com 22% dá 4,0626, que vira **4,06**. O método é `static` porque não usa nenhum campo do objeto, e é `public` porque o `Seeder` também o chama, garantindo que o preço inicial siga a mesma regra da tela de cálculo.

```java
    public boolean calcularPrecos() {
        LocalDate ultimaData = historicoRepository.buscarDataUltimoCalculo();
        if (!ValidadorDatasService.podeCalcular(ultimaData)) {
            return false;
        }

        LocalDate hoje = LocalDate.now();
        for (Produto produto : produtoRepository.listar()){
            double percentualLucro = produto.getCategoria().getPercentualLucro();
            double precoVenda = calcularPrecoVenda(produto.getPrecoCusto(), percentualLucro);

            produto.setPrecoVenda(precoVenda);
            produto.setMargemLucro(percentualLucro);
            historicoRepository.salvar(new HistoricoPreco(produto.getIdProduto(), hoje, percentualLucro, precoVenda));
        }
        return true;
    }
}
```

Passo a passo do que acontece quando o usuário clica em Calcular:

1. Pergunta ao repositório de históricos qual foi a data do último cálculo **de qualquer produto** (`null` se nunca houve cálculo).
2. Pergunta ao `ValidadorDatasService` se já passaram 10 dias desde essa data. Se **não**, devolve `false` na hora: **nenhum produto é alterado e nenhum registro é criado** (uma operação inválida não modifica os dados, regra 13.8).
3. Guarda a data de hoje em `hoje`, uma só para todos os registros desta execução.
4. Percorre cada produto e lê o percentual **vigente** da categoria naquele momento. Calcula o preço de venda (com o arredondamento).
5. Grava no produto o `precoVenda` e a `margemLucro`: a "fotografia" do cálculo mais recente.
6. Cria um `HistoricoPreco` com o id do produto, a data de hoje, o percentual e o preço, e o salva no repositório de históricos.
7. Terminado o laço, devolve `true`.

O percentual é copiado para o histórico no momento do cálculo. Por isso mudar a categoria depois não altera registros antigos: eles guardam o número, não uma referência à categoria.

O intervalo é verificado **uma única vez, antes do laço**, e vale para o sistema todo (§4.5): ou todos os produtos são calculados, ou nenhum. Isso evita o cálculo parcial. Um produto cadastrado depois do último cálculo não é calculado sozinho: ele entra junto com os demais no próximo cálculo permitido. Se não houver produto algum, o método devolve `true` e não cria registro nenhum.

## 8. O Seeder: os dados iniciais

Como os dados vivem só na memória, toda vez que o programa abre os repositórios estão vazios. O `Seeder` ("semeador") enche essas prateleiras com um conjunto conhecido de dados para que o sistema possa ser usado e avaliado imediatamente. Ele não passa pelos services: fala direto com os repositórios, porque seus dados já são corretos por construção (e o construtor de cada `Categoria` e `Produto` ainda valida).

```java
public class Seeder {

    public Seeder(ICategoriaRepository categorias, IProdutoRepository produtos, IHistoricoPrecoRepository historicos){
        criarCategoriasIniciais(categorias);
        criarProdutosIniciais(produtos, categorias, historicos);
    }
```

O trabalho acontece no **construtor**: basta fazer `new Seeder(...)` e, quando a linha termina, tudo foi criado. Ele recebe os **três** repositórios, porque além de categorias e produtos grava o primeiro registro de histórico de cada produto. A ordem das duas chamadas importa: os produtos precisam das categorias, então elas são criadas primeiro.

```java
    private void criarCategoriasIniciais(ICategoriaRepository categorias) {
        categorias.salvar(new Categoria("Educação", 25.0));
        categorias.salvar(new Categoria("Papelaria", 30.0));
        categorias.salvar(new Categoria("Alimentação", 22.0));
        categorias.salvar(new Categoria("Lazer", 35.0));
        categorias.salvar(new Categoria("Entretenimento", 40.0));
        categorias.salvar(new Categoria("Higiene", 28.0));
        categorias.salvar(new Categoria("Limpeza", 25.0));
    }
```

Sete categorias, com os percentuais da tabela da especificação (§12.1). Cada linha faz duas coisas encadeadas: o `new Categoria(...)` cria o objeto e `categorias.salvar(...)` o guarda e lhe dá o id (0 para Educação, 1 para Papelaria... até 6 para Limpeza). Os textos com acento funcionam porque o arquivo está em UTF-8 e o `pom.xml` manda o compilador ler em UTF-8.

```java
    private void criarProdutosIniciais(IProdutoRepository produtos, ICategoriaRepository categorias, IHistoricoPrecoRepository historicos){
        Categoria educacao = buscarCategoria(categorias, "Educação");
        Categoria papelaria = buscarCategoria(categorias, "Papelaria");
        ... (uma variável para cada uma das 7 categorias)
```

Primeiro o método recupera, de dentro do repositório, a **referência** de cada categoria, guardando em variáveis locais. É exatamente esse objeto — e não uma cópia — que cada produto vai receber.

```java
        adicionarProduto(produtos, historicos, "Livro didático", 45.00, educacao);
        adicionarProduto(produtos, historicos, "Livro paradidático", 30.00, educacao);
        adicionarProduto(produtos, historicos, "Mochila escolar", 70.00, educacao);
        ... (21 chamadas no total, agrupadas por categoria)
```

São 21 produtos da tabela da especificação (§12.2): 3 em Educação, 5 em Papelaria, 3 em Lazer, 3 em Entretenimento, 3 em Alimentação, 2 em Higiene e 2 em Limpeza.

```java
    private Categoria buscarCategoria(ICategoriaRepository categorias, String nome) {
        for (Categoria categoria : categorias.listar()){
            if (categoria.getNomeCategoria().equalsIgnoreCase(nome)){
                return categoria;
            }
        }
        return null;
    }
```

Percorre as categorias e devolve a primeira cujo nome é igual, sem diferenciar maiúsculas. Se não achar, devolve `null`. Essa busca por nome existe porque o `ICategoriaRepository` não tem um método "buscar por nome" (só por id).

```java
    private void adicionarProduto(IProdutoRepository produtos, IHistoricoPrecoRepository historicos,
                                  String nome, double precoCusto, Categoria categoria){
        if (categoria != null){
            Produto produto = new Produto(nome, precoCusto, categoria);
            produtos.salvar(produto);
            criarHistoricoInicial(produto, historicos);
        }
    }
```

O `if (categoria != null)` evita criar um produto se a busca anterior falhou (um erro de digitação no nome da categoria faria o produto simplesmente não ser criado, em vez de quebrar o programa). Depois: cria o `Produto`, salva no repositório (que dá o id a ele) e chama `criarHistoricoInicial` com o mesmo objeto e o repositório de históricos. A ordem importa: o registro de histórico guarda o id do produto, então o produto precisa ser salvo **antes**.

```java
    private void criarHistoricoInicial(Produto produto, IHistoricoPrecoRepository historicos){
        double percentualLucro = produto.getCategoria().getPercentualLucro();
        double precoVenda = CalculoPrecoService.calcularPrecoVenda(produto.getPrecoCusto(), percentualLucro);

        produto.setMargemLucro(percentualLucro);
        produto.setPrecoVenda(precoVenda);
        historicos.salvar(new HistoricoPreco(produto.getIdProduto(), LocalDate.now().minusDays(10), percentualLucro, precoVenda));
    }
```

Implementa o requisito §12.3. Para cada produto:

1. Lê o percentual da categoria (para "Livro didático": 25,0).
2. Calcula o preço com **o mesmo método** que a tela de cálculo usa: 45,00 × 1,25 = 56,25.
3. Grava a margem e o preço no produto, para que a busca e a visualização já mostrem valores.
4. Cria um `HistoricoPreco` com o id do produto, a data de **hoje menos 10 dias**, o percentual e o preço, e o salva no repositório de históricos.

O efeito prático: a tela de histórico já tem uma linha para exibir e, como a data do último cálculo do sistema é hoje menos 10 dias, o `ValidadorDatasService` libera o cálculo hoje. Depois desse cálculo cada produto passa a ter 2 registros no repositório de históricos, e um novo cálculo no mesmo dia é bloqueado.

## 9. O padrão State: os modos das telas

A tela de categorias e a tela de produto mudam de comportamento conforme o **modo** em que estão: em visualização os campos ficam bloqueados; em inclusão ou edição ficam liberados e os botões mudam. O pacote `state` resolve isso sem nenhum `if (modo == ...)`.

### 9.1 A estrutura

O padrão tem três papéis:

- **Contexto**: o presenter (`CategoriaPresenter` ou `ProdutoPresenter`). Ele guarda um campo `modo` com o objeto do modo atual e sabe aplicar cada modo na tela (`modoVisualizacao()`, `modoInclusao()`, `modoEdicao()`).
- **Estado base**: `CategoriaState` / `ProdutoState`. Declara as quatro operações possíveis (`visualizar`, `novo`, `editar`, `cancelar`) e, por padrão, **todas lançam erro**.
- **Estados concretos**: um para cada modo. Cada um sobrescreve **só as operações permitidas naquele modo**.

### 9.2 O estado base, linha a linha

```java
public abstract class CategoriaState {
    protected CategoriaPresenter categoriaPresenter;

    public CategoriaState(CategoriaPresenter categoriaPresenter) {
        this.categoriaPresenter = categoriaPresenter;
    }
```

`abstract` impede `new CategoriaState(...)` direto: só se pode criar objetos das subclasses. O campo é `protected`, o que o torna visível para as subclasses (mas não para o resto do programa). Cada estado guarda uma referência ao presenter que ele comanda.

```java
    public void visualizar(){
        throw new RuntimeException("Nao e possivel utilizar a operacao de entrar no modo de " + getNomeModo());
    }
    public void novo(){ throw new RuntimeException("Nao e possivel utilizar a operacao novo no modo de " + getNomeModo()); }
    public void editar(){ ... }
    public void cancelar(){ ... }

    private String getNomeModo() {
        return this.getClass().getSimpleName();
    }
```

Se uma subclasse **não** sobrescrever uma operação, ela herda este corpo e lança `RuntimeException`. Isso expressa as transições proibidas: por exemplo, o modo de visualização não sobrescreve `cancelar`, então cancelar ali é um erro. `getClass().getSimpleName()` é *reflexão*: devolve o nome da classe do objeto **real** (por exemplo `VisualizacaoCategoriaState`), não o da classe onde o método está escrito, então a mensagem diz em que modo o erro ocorreu. `ProdutoState` é igual, só que não é declarada `abstract`.

### 9.3 Os estados concretos de categoria

```java
public class VisualizacaoCategoriaState extends CategoriaState{
    public VisualizacaoCategoriaState(CategoriaPresenter categoriaPresenter) {
        super(categoriaPresenter);
        visualizar();
    }

    @Override
    public void visualizar() { categoriaPresenter.modoVisualizacao(); }

    @Override
    public void novo() { categoriaPresenter.setModo(new InclusaoCategoriaState(categoriaPresenter)); }

    @Override
    public void editar() { categoriaPresenter.setModo(new EdicaoCategoriaState(categoriaPresenter)); }
}
```

O padrão de **todas** as subclasses:

1. O construtor chama `super(...)` (guarda o presenter) e **imediatamente executa a ação de entrada do modo** (`visualizar()`), que manda o presenter reconfigurar a tela.
2. Os métodos permitidos fazem uma de duas coisas: configuram a tela (`categoriaPresenter.modoVisualizacao()`), ou **trocam o estado** (`setModo(new OutroEstado(...))`).

A ordem de execução de `categoriaPresenter.setModo(new InclusaoCategoriaState(categoriaPresenter))` é sutil e importante: primeiro o Java avalia o argumento, ou seja, executa `new InclusaoCategoriaState(...)`, e o **construtor desse novo estado já reconfigura a tela** (`modoInclusao()`); só depois `setModo` roda e coloca o novo objeto no campo `modo`. Durante o construtor, o campo ainda aponta para o estado antigo.

```java
public class InclusaoCategoriaState extends CategoriaState{
    public InclusaoCategoriaState(CategoriaPresenter p) { super(p); novo(); }

    @Override public void novo(){ categoriaPresenter.modoInclusao(); }
    @Override public void visualizar(){ categoriaPresenter.setModo(new VisualizacaoCategoriaState(categoriaPresenter)); }
    @Override public void cancelar(){ categoriaPresenter.setModo(new VisualizacaoCategoriaState(categoriaPresenter)); }
}

public class EdicaoCategoriaState extends CategoriaState{
    public EdicaoCategoriaState(CategoriaPresenter p) { super(p); editar(); }

    @Override public void editar(){ categoriaPresenter.modoEdicao(); }
    @Override public void visualizar(){ categoriaPresenter.setModo(new VisualizacaoCategoriaState(categoriaPresenter)); }
    @Override public void cancelar(){ categoriaPresenter.setModo(new VisualizacaoCategoriaState(categoriaPresenter)); }
}
```

(Resumidos em uma linha por método; no arquivo ocupam várias linhas.) Resumo das transições:

| Estado | Ao entrar, configura a tela como | Operações permitidas → resultado |
| --- | --- | --- |
| Visualização | `modoVisualizacao()` | `novo()` → Inclusão; `editar()` → Edição |
| Inclusão | `modoInclusao()` | `cancelar()` → Visualização; `visualizar()` → Visualização; `novo()` → reaplica a inclusão (limpa a tela) |
| Edição | `modoEdicao()` | `cancelar()` → Visualização; `visualizar()` → Visualização; `editar()` → reaplica a edição |

Todo o resto é proibido e cai no `RuntimeException` do estado base.

```mermaid
stateDiagram-v2
    state "Visualização" as Visualizacao
    state "Inclusão" as Inclusao
    state "Edição" as Edicao
    [*] --> Visualizacao
    Visualizacao --> Inclusao: Novo
    Visualizacao --> Edicao: Editar
    Inclusao --> Visualizacao: Cancelar ou Salvar
    Edicao --> Visualizacao: Cancelar ou Salvar
```

Do modo de Inclusão e do de Edição não existe caminho direto de um para o outro: o usuário sempre volta primeiro à Visualização. Na tela de produto o desenho é o mesmo, com uma diferença: o Cancelar fecha a janela em vez de voltar à Visualização.

### 9.4 Como o `CategoriaPresenter` usa os estados

- Botão **Novo**: `modo.novo()`. O estado decide para onde ir.
- Botão **Cancelar**: `modo.visualizar()`, que em Inclusão e em Edição volta para Visualização.
- Botão **Editar**: o método `editar()` do **presenter** troca o estado ele mesmo (`setModo(new EdicaoCategoriaState(this))`) e depois preenche os campos com a categoria selecionada na tabela.
- Depois de **Salvar** ou **Excluir**, o presenter também chama `setModo(new VisualizacaoCategoriaState(this))` diretamente.

Ou seja: parte das mudanças passa por `modo.algo()` e parte o presenter faz direto. O resultado na tela é o mesmo, mas vale saber disso ao ler o código.

Outro detalhe do construtor: `CategoriaPresenter` chama `setModo(new VisualizacaoCategoriaState(this))` **antes** de `configuraView()`. Isso significa que a tela já está no modo de visualização (campos bloqueados, tabela preenchida) no momento em que os listeners são ligados e a janela aparece. O `this` é passado antes de o construtor terminar, o que só funciona porque `view` e `categoriaService` já foram atribuídos nas linhas anteriores.

### 9.5 Os estados de produto

Seguem exatamente a mesma receita, com uma diferença: o **Cancelar** não volta para visualização, ele **fecha a janela**.

| Estado | Ao entrar | Operações → resultado |
| --- | --- | --- |
| `InclusaoProdutoState` | `modoInclusao()` (limpa os campos, libera a digitação) | `novo()` → reaplica a inclusão; `visualizar()` → Visualização; `cancelar()` → `fechar()` |
| `EdicaoProdutoState` | `modoEdicao()` (libera os 3 campos editáveis) | `editar()` → reaplica; `visualizar()` → Visualização; `cancelar()` → `fechar()` |
| `VisualizacaoProdutoState` | `modoVisualizacao()` (bloqueia campos e preenche com o produto) | `novo()` → Inclusão; `editar()` → Edição |

O `ProdutoPresenter` começa sempre em **inclusão** (`setModo(new InclusaoProdutoState(this))` no construtor). Para abrir um produto existente, o `BuscaProdutoPresenter` cria o presenter e chama `visualizar(produto)`, que guarda o produto e executa `modo.visualizar()`: o estado de inclusão troca para o de visualização, e o construtor deste preenche a tela com os dados do produto. Quem decide se um **Salvar** é inclusão ou edição não é o estado, e sim o campo `produto` do presenter: `null` significa "novo", diferente de `null` significa "editando este" (seção 11.3).

## 10. As views: as telas Swing do NetBeans

Cada tela é uma classe que herda de `javax.swing.JFrame` (uma janela com barra de título) e tem um arquivo irmão `.form`. Elas foram desenhadas **arrastando componentes no editor visual do NetBeans**; o NetBeans gerou o código Java correspondente. Numa Passive View isso é tudo o que a view é: componentes mais *getters*.

### 10.1 Anatomia de uma view (usando `CategoriaView`)

```java
public class CategoriaView extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CategoriaView.class.getName());

    public CategoriaView() {
        initComponents();
    }
```

`extends JFrame` faz a classe **ser** uma janela, herdando `setVisible`, `dispose`, `setTitle` e tudo o mais. O `logger` é gerado pelo NetBeans e não é usado. O construtor só chama `initComponents()`, onde está o trabalho.

```java
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() { ... }
    // </editor-fold>//GEN-END:initComponents
```

Os comentários `GEN-BEGIN` e `GEN-END` marcam a área que **pertence ao NetBeans**. Toda vez que o desenho é alterado no editor visual, ele reescreve o conteúdo entre esses marcadores, descartando edições manuais ali. Por isso o código próprio (os getters) fica **fora** deles. `editor-fold` só faz o NetBeans exibir o trecho recolhido.

O que `initComponents` faz, em ordem:

1. **Cria cada componente** com `new` (`txtNomeCategoria = new javax.swing.JTextField();`, `btnNovo = new javax.swing.JButton();` ...). Os campos já foram declarados no fim do arquivo, entre `GEN-BEGIN:variables` e `GEN-END:variables`, como `private`. Como são privados, o resto do programa só chega neles pelos getters.
2. **Ajusta propriedades**: `lblNomeCategoria.setText("Nome da Categoria:")`, `txtNomeCategoria.setEnabled(false)` (campo bloqueado na abertura), `btnSalvar.setEnabled(false)` e `btnCancelar.setEnabled(false)` (botões desligados na abertura), `lblModo.setText("Modo: Visualização")`.
3. **Define o modelo da tabela**: `tblCategoriasCadastradas.setModel(new DefaultTableModel(dados, colunas) {...})`. O segundo argumento, `{"Nome da Categoria", "Percentual de Lucro"}`, são os títulos das colunas. O primeiro, quatro linhas `{null, null}`, é só uma amostra do desenho (o presenter apaga com `setRowCount(0)` ao preencher). O bloco `{ ... }` depois do `new DefaultTableModel(...)` é uma classe anônima que sobrescreve dois métodos: `getColumnClass` devolve o tipo de cada coluna (`String`, `Double`), que o Swing usa para decidir como exibir e alinhar os valores (números à direita), e `isCellEditable` devolve `false` para todas as colunas, deixando a tabela somente leitura.
4. **Liga handlers vazios**: `btnNovo.addActionListener(this::btnNovoActionPerformed)`. `this::metodo` é uma *referência de método*; o NetBeans cria esses métodos (com um `// TODO`) quando o programador dá duplo clique no botão no editor. Eles ficam vazios e **não fazem nada**; a lógica real está nos listeners que o presenter registra depois.
5. **Monta o layout** com `GroupLayout` (explicado abaixo).
6. `pack()` calcula o tamanho da janela a partir do tamanho preferido dos componentes.

#### O GroupLayout

O `GroupLayout` descreve a posição dos componentes em **dois eixos independentes**, horizontal e vertical. Em cada eixo há grupos:

- `createSequentialGroup()`: os elementos vêm um depois do outro (lado a lado no eixo horizontal, um embaixo do outro no vertical).
- `createParallelGroup()`: os elementos ocupam o mesmo espaço e são alinhados entre si (`BASELINE` alinha o texto na mesma linha).
- `addComponent`, `addGap`, `addPreferredGap` e `addContainerGap` inserem um componente ou espaços (a margem da janela, o espaçamento padrão entre dois componentes).
- `Short.MAX_VALUE` como tamanho máximo significa "pode esticar quanto precisar".

Cada componente precisa aparecer **uma vez no grupo horizontal e uma vez no vertical**; faltando em um deles, o Java lança exceção ao abrir a tela. Por isso nunca se edita essa parte à mão.

```java
    public JButton getBtnSalvar() { return btnSalvar; }
    public JTextField getTxtNomeCategoria() { return txtNomeCategoria; }
    public JTable getTblCategoriasCadastradas() { return tblCategoriasCadastradas; }
    public JLabel getLblModo() { return lblModo; }
    ... (um getter por componente que o presenter precisa)
```

Esses getters são **a interface pública da view**: o presenter nunca cria nem remove componentes; só pega os que existem e manda lerem ou escreverem. Repare que não há getter para os `JLabel` de título ("Detalhes de Categoria"): ninguém precisa mudá-los.

### 10.2 O arquivo `.form`

O `.form` é um XML (`<Form version="1.3" ...>`) que descreve o mesmo desenho: as propriedades de cada componente e os grupos de layout (`<DimensionLayout dim="0">` é o eixo horizontal, `dim="1"` o vertical). O NetBeans lê o `.form` para abrir o editor visual e **gera o `.java` a partir dele**. Os dois arquivos precisam andar juntos (a especificação exige um `.form` por tela). O `.form` não é usado pelo Maven nem na execução: só o `.java` é compilado.

### 10.3 As seis telas

| Tela | O que tem | Detalhes que o presenter aproveita |
| --- | --- | --- |
| `TelaPrincipal` | Barra de menu com o menu "Dados" e 4 itens: Incluir Produtos, Buscar Produtos, Categorias, Calcular Margem de Lucro | Getters dos 4 itens (`getjMenuItemIncluirProdutos()`...). O corpo da janela é vazio. Fechar encerra o programa (`EXIT_ON_CLOSE`) |
| `CategoriaView` | 2 campos (nome, percentual), 6 botões (Novo, Editar, Excluir, Salvar, Cancelar, Fechar), rótulo de modo, tabela de 2 colunas | Campos, Salvar e Cancelar começam desligados. O rótulo `lblModo` mostra o modo atual |
| `ProdutoView` | Nome, preço de custo, `JComboBox<Categoria>`, margem, preço de venda, botões Salvar, Cancelar, Editar e "Visualizar histórico de preços" | Margem e preço de venda têm `setEditable(false)` **e** `setEnabled(false)` no próprio desenho: nunca são digitáveis em nenhum modo (requisito §4.2). O modo é aplicado mostrando e escondendo botões |
| `BuscaProdutoView` | Combo de filtro, campo de busca, Buscar, tabela de 5 colunas, Novo, Visualizar, Excluir, Fechar | Visualizar e Excluir nascem desligados; a tabela é somente leitura; colunas na ordem nome, custo, categoria, margem, preço de venda |
| `CalculoMargemPrecoView` | Rótulo "Data do Calculo", combo com a data, botão Calcular, aviso dos 10 dias, tabela de 5 colunas | O combo só serve para exibir a data de hoje |
| `ProdutoHistoricoView` | Campos de produto e categoria (bloqueados), tabela de 3 colunas (Data, Percentual de lucro, Preço de venda), Fechar | Só leitura |

Três observações que ajudam a entender o comportamento:

- **Fechar pelo X da janela.** As seis views vêm do NetBeans com `EXIT_ON_CLOSE`, que encerra o programa inteiro. Os presenters de produto, busca, cálculo e histórico trocam isso para `DISPOSE_ON_CLOSE` (só fecha aquela janela). A tela de categorias **não** troca: clicar no X dela encerra a aplicação. O botão "Fechar" dela usa `dispose()` e funciona corretamente.
- **Tabelas editáveis.** As tabelas de cálculo e de histórico não sobrescrevem `isCellEditable`, então o Swing permite dar duplo clique numa célula e digitar. Isso só altera o que está exibido naquela linha; os dados em memória não mudam, e a próxima atualização da tabela apaga a digitação.
- **A view conhece uma classe do model.** `ProdutoView` faz `import br.ufes.model.Categoria` porque o combo é tipado como `JComboBox<Categoria>`; é a única dependência de uma view com o domínio.

## 11. Os presenters: onde tudo se liga

O presenter é a peça que dá vida à tela. Ele é o único que enxerga ao mesmo tempo a **view** (para ler e escrever nos componentes), o **service** (para pedir validações e cálculos) e os **repositórios** (para listar e achar objetos). Existe um presenter por tela.

### 11.0 A receita que todos seguem

1. **O construtor** recebe os repositórios de que precisa, cria seu service, cria a view com `new ...View()`, define o modo inicial (quando há States) e chama `configuraView()`.
2. **`configuraView()`** esconde a janela (`setVisible(false)`) enquanto monta, preenche combos e tabelas, **registra os listeners** nos botões e, no fim, mostra a janela (`setVisible(true)`).
3. **Cada listener** é uma classe anônima (seção 2.7) cujo `actionPerformed` chama um método privado do presenter dentro de `try/catch`. Se o método lançar qualquer exceção, o `catch` mostra `JOptionPane.showMessageDialog(view, "Falha: " + ex.getMessage())`. O primeiro argumento (`view`) diz qual janela é a "dona" do diálogo, que aparece centralizado sobre ela e bloqueia a interação com aquela janela até ser fechado.
4. **Os métodos privados** (`salvar`, `excluir`, `buscar`...) leem a view, chamam o service, e atualizam a view com o resultado.

Essa estrutura é repetida em todos os arquivos, então aprender um ajuda a ler todos.

### 11.1 `TelaPrincipalPresenter`

```java
public class TelaPrincipalPresenter {
    private TelaPrincipal view;
    private ICategoriaRepository categoriaRepository;
    private IProdutoRepository produtoRepository;
    private IHistoricoPrecoRepository historicoRepository;

    public TelaPrincipalPresenter(TelaPrincipal view, ICategoriaRepository categoriaRepository,
                                  IProdutoRepository produtoRepository, IHistoricoPrecoRepository historicoRepository){
        this.view = view;
        this.categoriaRepository = categoriaRepository;
        this.produtoRepository = produtoRepository;
        this.historicoRepository = historicoRepository;
        configuraView();
    }
```

Aqui a view **não** é criada pelo presenter: ela chega pronta, vinda do `main`. O presenter guarda os três repositórios para repassá-los às telas que ele abrir. Note que a tela principal não tem service nenhum, porque não tem regra: só abre outras telas.

```java
    private void configuraView(){
        view.setVisible(true);

        view.getjMenuItemCategorias().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new CategoriaPresenter(categoriaRepository, produtoRepository);
                } catch(Exception ex){
                    JOptionPane.showMessageDialog(view, "Falha: " + ex.getMessage());
                }
            }
        });
        ... (mais três listeners iguais, um por item de menu)
```

`view.setVisible(true)` é o momento em que a janela principal aparece. Depois, para cada um dos quatro itens do menu "Dados", um listener:

| Item de menu | O que o clique executa |
| --- | --- |
| Categorias | `new CategoriaPresenter(categoriaRepository, produtoRepository)` |
| Incluir Produtos | `new ProdutoPresenter(produtoRepository, categoriaRepository, historicoRepository)` (abre direto em modo de inclusão) |
| Buscar Produtos | `new BuscaProdutoPresenter(produtoRepository, categoriaRepository, historicoRepository)` |
| Calcular Margem de Lucro | `new CalculoMargemPrecoPresenter(produtoRepository, historicoRepository)` |

O resultado de cada `new` não é guardado em variável: o objeto é criado só pelo efeito do construtor (que monta e exibe a tela). Ele não some, pois seus próprios listeners o mantêm referenciado. **Cada clique abre uma janela nova**; é possível ter várias telas de categoria abertas ao mesmo tempo, cada uma com seu presenter e todas compartilhando os mesmos repositórios. O `historicoRepository` é repassado às três telas que precisam dele: a de produto (para abrir o histórico), a de busca (para excluir um produto junto com seus registros) e a de cálculo (para consultar a data do último cálculo e gravar os registros novos).

### 11.2 `CategoriaPresenter`

Gerencia a tela de categorias, que é um cadastro **mestre-detalhe**: a parte de cima mostra os dados de uma categoria e a tabela de baixo lista todas.

```java
public class CategoriaPresenter {
    private CategoriaView view;
    private Categoria categoria;
    private ICategoriaRepository categoriaRepository;
    private CategoriaService categoriaService;
    private CategoriaState modo;

    public CategoriaPresenter(ICategoriaRepository categoriaRepository, IProdutoRepository produtoRepository){
        this.categoriaRepository = categoriaRepository;
        this.categoriaService = new CategoriaService(categoriaRepository, produtoRepository);
        view = new CategoriaView();
        setModo(new VisualizacaoCategoriaState(this));
        configuraView();
    }

    public void setModo(CategoriaState modo) {
        this.modo = modo;
    }
```

Os campos: a `view`, uma `categoria` auxiliar usada ao editar, o repositório, o service e o `modo` (o State atual). No construtor a ordem é essencial: (1) cria o service, (2) cria a view, (3) entra no modo de visualização, o que já **preenche a tabela e bloqueia os campos**, (4) só então `configuraView()` liga os botões e mostra a janela. `setModo` é `public` porque os States precisam chamá-lo.

```java
    private void configuraView() {
        view.setVisible(false);
        view.getBtnSalvar().addActionListener( ...  salvar(); ... );
        view.getBtnNovo().addActionListener( ...    modo.novo(); ... );
        view.getBtnEditar().addActionListener( ...  editar(); ... );
        view.getBtnExcluir().addActionListener( ... excluir(); ... );
        view.getBtnFechar().addActionListener( ...  fechar(); ... );
        view.getBtnCancelar().addActionListener( ...modo.visualizar(); ... );
        view.setVisible(true);
    }
```

(Cada linha acima, no arquivo, é o listener completo com `try/catch` da seção 2.7.) Quem decide o que cada botão faz é este mapa. Repare em **`modo.novo()`** e **`modo.visualizar()`**: nesses dois botões a decisão é delegada ao estado atual; nos outros o presenter chama seus próprios métodos.

```java
    private void salvar(){
        String nomeCategoria = view.getTxtNomeCategoria().getText(); 
        String textoPercentual = view.getTxtPercentualLucro().getText();
        
        if(nomeCategoria.isBlank()){
             throw new IllegalArgumentException("Nome da categoria nao pode ser vazio.");
        }
        if(textoPercentual.isBlank()){
            throw new IllegalArgumentException("Percentual de lucro nao pode ser vazio.");
        }

        double percentualLucro = Double.parseDouble(textoPercentual.replace(",", "."));
        int linha = view.getTblCategoriasCadastradas().getSelectedRow();
        
        if (linha == -1) {
            categoriaService.salvar(nomeCategoria, percentualLucro);
        } 
        else {
            categoria = categoriaService.listar().get(linha);
            categoriaService.editar(categoria, nomeCategoria, percentualLucro);
        }
        
        JOptionPane.showMessageDialog(view, "Categoria: " + nomeCategoria + " salva com sucesso");
        setModo(new VisualizacaoCategoriaState(this));
    }
```

O que acontece quando o usuário clica em **Salvar**:

1. Lê os dois campos de texto como `String` (a view devolve sempre texto).
2. Rejeita nome ou percentual vazios, com mensagem específica.
3. Converte o percentual em número. `replace(",", ".")` troca vírgula por ponto, porque o `Double.parseDouble` só entende ponto; assim o usuário pode digitar `12,5` ou `12.5`. Se o texto não for número (por exemplo `abc`), o Java lança `NumberFormatException`, o `catch` do listener a captura e a tela mostra `Falha: For input string: "abc"`.
4. Pergunta à tabela qual linha está selecionada (`-1` significa nenhuma). **Isso decide se é inclusão ou edição**: sem linha selecionada, é uma categoria nova (`categoriaService.salvar`); com linha selecionada, pega o objeto que está na mesma posição da lista (`listar().get(linha)`; a tabela e a lista têm a mesma ordem) e chama `categoriaService.editar`.
5. Se o service não lançou exceção, mostra "salva com sucesso" e volta ao modo de visualização, que recarrega a tabela com a categoria nova ou alterada.

Se o service lançar (nome duplicado, por exemplo), a execução pula direto para o `catch` do listener: a mensagem de sucesso **não** aparece e o modo **não** muda, então o usuário corrige e tenta de novo na mesma tela.

```java
    private void listar(){
        DefaultTableModel modelo = (DefaultTableModel) view.getTblCategoriasCadastradas().getModel();
        modelo.setRowCount(0);
        for (Categoria categoriaLista : categoriaService.listar()) {
            modelo.addRow(new Object[]{categoriaLista.getNomeCategoria(), categoriaLista.getPercentualLucro()});
        }
    }
```

`getModel()` devolve o modelo da tabela como `TableModel`; o *cast* `(DefaultTableModel)` dá acesso a `setRowCount` e `addRow`. `setRowCount(0)` apaga todas as linhas; depois cada categoria vira uma linha, um `Object[]` com um valor por coluna (nome e percentual). Isso reconstrói a tabela do zero, e por isso qualquer seleção de linha é perdida.

```java
    private void editar(){
        setModo(new EdicaoCategoriaState(this));
        int linha = view.getTblCategoriasCadastradas().getSelectedRow(); 
        if (linha == -1) {
            throw new IllegalArgumentException("Selecione uma categoria na tabela para editar.");
        }
        Categoria categoriaLista = categoriaService.listar().get(linha);
        view.getTxtNomeCategoria().setText(categoriaLista.getNomeCategoria());
        view.getTxtPercentualLucro().setText(String.valueOf(categoriaLista.getPercentualLucro()));
    }
```

Troca para o modo de edição (o construtor do `EdicaoCategoriaState` libera os campos) e preenche os campos com a categoria da linha selecionada. `String.valueOf(double)` converte o número em texto (por exemplo `25.0`).

```java
    private void excluir(){
        int linha = view.getTblCategoriasCadastradas().getSelectedRow();
        if (linha == -1) {
            throw new IllegalArgumentException("Selecione uma categoria na tabela para excluir.");
        }
        Categoria categoriaLista = categoriaService.listar().get(linha);
        categoriaService.validarExclusao(categoriaLista.getIdCategoria());
        int confirmacao =JOptionPane.showConfirmDialog(view, "Deseja realmente excluir a categoria " + categoriaLista.getNomeCategoria(), "Confirmacao de Exclusao", JOptionPane.YES_NO_OPTION);
        if (confirmacao == JOptionPane.YES_OPTION){
            categoriaService.excluir(categoriaLista.getIdCategoria());
            JOptionPane.showMessageDialog(view, "Categoria: " + categoriaLista.getNomeCategoria() + " excluida com sucesso");
        } 
        else if(confirmacao == JOptionPane.NO_OPTION) {
            JOptionPane.showMessageDialog(view, "Exclusao cancelada");
        }
        setModo(new VisualizacaoCategoriaState(this));
    }
```

Passo a passo: exige uma linha selecionada; pega a categoria correspondente; **pergunta ao service se a exclusão é permitida** (se houver produtos, a exceção interrompe tudo aqui e nenhuma pergunta é feita); só então abre a caixa Sim/Não. `showConfirmDialog` devolve um número, comparado com as constantes `YES_OPTION` e `NO_OPTION`. Se fechar a caixa pelo X, devolve `CLOSED_OPTION`, que não cai em nenhum dos dois ramos: nada é excluído e nenhuma mensagem aparece. No fim volta a visualização, atualizando a tabela.

```java
    private void fechar(){
        view.dispose();
    }
```

`dispose()` fecha a janela e libera os recursos nativos dela. O presenter deixa de ser alcançado por qualquer janela aberta e fica elegível à coleta de lixo.

Os três métodos públicos `modoInclusao`, `modoEdicao` e `modoVisualizacao` são chamados pelos States e apenas ajustam a tela. O que cada um liga e desliga:

| Componente | Visualização | Inclusão | Edição |
| --- | --- | --- | --- |
| Rótulo de modo | "Modo: Visualizacao" | "Modo: Inclusao" | "Modo: Edicao" |
| Campos nome e percentual | desligados | ligados | ligados |
| Salvar e Cancelar | desligados | ligados | ligados |
| Novo, Editar, Excluir, Fechar | ligados | desligados | desligados |
| Tabela e campos | campos limpos e tabela recarregada | não muda | não muda |

`setEnabled(false)` deixa o componente visível, mas sem aceitar cliques ou digitação. Em inclusão e edição os quatro botões de navegação ficam desligados de propósito: o usuário precisa terminar (Salvar) ou desistir (Cancelar) antes de fazer outra coisa.

#### Pontos de atenção (lidos no código, não executados)

- A seleção de uma linha na tabela **não** preenche os campos de cima; eles só são preenchidos ao clicar em Editar.
- Se uma linha ainda estiver selecionada quando o usuário clica em **Novo**, a seleção continua (`modoInclusao` não a limpa). Ao salvar, `linha != -1` leva ao ramo de **edição**, e a categoria selecionada seria renomeada em vez de uma nova ser criada.
- `editar()` muda o modo **antes** de conferir a seleção. Sem linha selecionada, aparece o aviso, mas a tela já ficou em modo de edição com campos vazios, e um Salvar ali criaria uma categoria nova.
- O X da janela encerra o programa inteiro (seção 10.3); use o botão Fechar.

### 11.3 `ProdutoPresenter`

Controla a janela de produto, que serve para **incluir**, **editar** e **visualizar**. O que muda entre os três casos é o modo (State) e se o campo `produto` está preenchido.

```java
public class ProdutoPresenter {
    private ProdutoView view;
    private Produto produto;
    private IProdutoRepository repositoryProduto;
    private ICategoriaRepository repositoryCategoria;
    private IHistoricoPrecoRepository repositoryHistorico;
    private ProdutoService produtoService;
    private ProdutoState modo;

    public ProdutoPresenter(IProdutoRepository repositoryProduto, ICategoriaRepository repositoryCategoria,
                            IHistoricoPrecoRepository repositoryHistorico){
        this.repositoryProduto = repositoryProduto;
        this.repositoryCategoria = repositoryCategoria;
        this.repositoryHistorico = repositoryHistorico;
        this.produtoService = new ProdutoService(repositoryProduto, repositoryCategoria, repositoryHistorico);
        this.view = new ProdutoView();
        setModo(new InclusaoProdutoState(this));
        configuraView();
    }
```

O campo `produto` é a chave de tudo: **`null` = estamos incluindo um produto novo**; **diferente de `null` = estamos mostrando ou editando aquele produto**. Ele começa `null`. O construtor monta o service (com os três repositórios) e a view, e **sempre entra em modo de inclusão**, o que limpa os campos e liga a digitação. O repositório de históricos fica guardado para o botão de histórico, que abre a tela de histórico do produto. Quem quiser visualizar um produto existente chama depois o método `visualizar(produto)`.

```java
    private void configuraView(){
        view.setVisible(false);
        listarCategorias();

        view.getBtnSalvar().addActionListener( ... salvar(); ... );
        view.getBtnCancelar().addActionListener( ... cancelar(); ... );
        view.getBtnEditar().addActionListener( ... modo.editar(); ... );
        view.getBtnHistorico().addActionListener( ... visualizarHistorico(); ... );

        view.setDefaultCloseOperation(ProdutoView.DISPOSE_ON_CLOSE);
        view.setVisible(true);
    }
```

Primeiro `listarCategorias()` enche o combo; depois os quatro listeners. **Editar** passa por `modo.editar()`: só o modo de visualização permite (nos outros o estado base lança erro). `DISPOSE_ON_CLOSE` sobrescreve o `EXIT_ON_CLOSE` que veio da view, de modo que o X fecha apenas esta janela.

```java
    private void listarCategorias() {
        view.getCmbCategoriaProduto().removeAllItems();
        for (Categoria categoria : repositoryCategoria.listar()) {
            view.getCmbCategoriaProduto().addItem(categoria);
        }
    }
```

Limpa o combo e coloca nele **os próprios objetos `Categoria`** do repositório (o texto exibido vem do `toString()`). Isso atende à exigência de que a lista reflita as categorias existentes, e não uma lista fixa. A lista é lida **uma vez**, quando a janela abre: uma categoria criada depois, em outra janela, só aparece em janelas de produto abertas a partir daí.

```java
    public void visualizar(Produto produto){
        this.produto = produto;
        modo.visualizar();
    }
```

Método público, chamado pela busca. Guarda o produto e pede ao estado atual (inclusão) que passe para visualização; o construtor do `VisualizacaoProdutoState` chama `modoVisualizacao()`, que preenche a tela.

```java
    private void salvar(){
        String nomeProduto = view.getTxtNomeProduto().getText();
        String textoPrecoCusto = view.getTxtPrecoCusto().getText();
        Categoria categoriaProduto = (Categoria) view.getCmbCategoriaProduto().getSelectedItem();

        if(nomeProduto.isBlank()){ throw new IllegalArgumentException("Nome do produto nao pode ser vazio."); }
        if(textoPrecoCusto.isBlank()){ throw new IllegalArgumentException("Preco de custo nao pode ser vazio."); }
        if(categoriaProduto == null){ throw new IllegalArgumentException("Uma categoria deve ser selecionada."); }

        double precoCusto;
        try{
            precoCusto = Double.parseDouble(textoPrecoCusto.trim().replace(",", "."));
        }
        catch(NumberFormatException ex){
            throw new IllegalArgumentException("Preco de custo invalido. Informe apenas numeros, por exemplo 12,50.");
        }

        if(produto == null){
            produtoService.salvar(nomeProduto, precoCusto, categoriaProduto);
            JOptionPane.showMessageDialog(view, "Produto: " + nomeProduto + " salvo com sucesso");
            modo.novo();
        }
        else{
            produtoService.editar(produto, nomeProduto, precoCusto, categoriaProduto);
            JOptionPane.showMessageDialog(view, "Produto: " + nomeProduto + " salvo com sucesso");
            modo.visualizar();
        }
    }
```

O caminho do **Salvar**:

1. Lê nome e preço como texto e a categoria escolhida no combo. `getSelectedItem()` devolve `Object` (ou `null` se nada está selecionado), por isso o *cast* `(Categoria)`.
2. Faz três conferências rápidas de preenchimento, com mensagens específicas.
3. Converte o preço. `trim()` tira espaços das pontas, `replace` aceita vírgula, e se o texto não for um número o `try/catch` troca o `NumberFormatException` cru por uma mensagem clara. Dentro de um `catch` o `throw` lança uma exceção **nova**, que é capturada mais acima, no listener do botão.
4. Escolhe o caminho por `produto == null`:
   - **Inclusão**: `produtoService.salvar(...)` valida e cria o objeto. Depois da mensagem de sucesso, `modo.novo()` volta a configurar o modo de inclusão, o que **limpa os campos** e deixa a janela pronta para cadastrar outro produto em seguida. A janela não fecha.
   - **Edição**: `produtoService.editar(produto, ...)` altera o objeto já existente. Depois, `modo.visualizar()` troca para o modo de visualização, que recarrega os dados do produto na tela. Margem e preço de venda continuam os do último cálculo.

Se o service rejeitar os dados, a exceção salta o resto do método: sem mensagem de sucesso, sem troca de modo, os campos mantêm o que foi digitado.

```java
    private void cancelar(){
        modo.cancelar();
    }
    public void fechar(){
        view.dispose();
    }
    private void visualizarHistorico(){
        new ProdutoHistoricoPresenter(produto, repositoryHistorico);
    }
```

`cancelar` delega ao estado: tanto em inclusão quanto em edição o estado chama `fechar()`, então **Cancelar fecha a janela** e nada digitado é gravado (isso cumpre "descarta as alterações"). `fechar` é público porque os States o chamam. `visualizarHistorico` abre o presenter do histórico passando o produto atual e o repositório de históricos, de onde a tela lê os registros; o botão só fica visível no modo de visualização, quando `produto` já está preenchido.

```java
    public void modoInclusao(){
        view.getLblModo().setText("Modo: Inclusão");
        limparConteudoView();
        habilitarCampos(true);
        view.getBtnEditar().setVisible(false);
        view.getBtnSalvar().setVisible(true);
        view.getBtnCancelar().setVisible(true);
        view.getBtnHistorico().setVisible(false);
    }
```

`modoEdicao()` é igual, mas **sem limpar** os campos (eles devem manter os dados atuais). `modoVisualizacao()` desliga os campos (`habilitarCampos(false)`), mostra Editar e Histórico, esconde Salvar e Cancelar e chama `carregarDadosProduto()`. Aqui os modos são aplicados com `setVisible` nos botões (aparecem ou somem), diferente da tela de categorias, que usa `setEnabled`.

| Elemento | Inclusão | Edição | Visualização |
| --- | --- | --- | --- |
| Nome, preço de custo, categoria | ligados e vazios | ligados e preenchidos | desligados e preenchidos |
| Margem e preço de venda | sempre desligados (travados na view) | sempre desligados | sempre desligados, com os valores do último cálculo |
| Salvar e Cancelar | visíveis | visíveis | escondidos |
| Editar | escondido | escondido | visível |
| Histórico | escondido | escondido | visível |

```java
    private void habilitarCampos(boolean habilitado){
        view.getTxtNomeProduto().setEnabled(habilitado);
        view.getTxtPrecoCusto().setEnabled(habilitado);
        view.getCmbCategoriaProduto().setEnabled(habilitado);
    }

    private void carregarDadosProduto(){
        view.getTxtNomeProduto().setText(produto.getNomeProduto());
        view.getTxtPrecoCusto().setText(String.format("%.2f", produto.getPrecoCusto()));
        view.getCmbCategoriaProduto().setSelectedItem(produto.getCategoria());
        view.getTxtMargemLucro().setText(String.format("%.2f%%", produto.getMargemLucro()));
        view.getTxtPrecoVenda().setText(String.format("%.2f", produto.getPrecoVenda()));
    }

    private void limparConteudoView(){
        view.getTxtNomeProduto().setText("");
        view.getTxtPrecoCusto().setText("");
        view.getCmbCategoriaProduto().setSelectedIndex(-1);
        view.getTxtMargemLucro().setText("");
        view.getTxtPrecoVenda().setText("");
    }
```

`habilitarCampos` liga ou desliga os três campos editáveis de uma vez (nunca mexe em margem e preço de venda, que nasceram desligados). `carregarDadosProduto` copia o produto para a tela. `String.format("%.2f", x)` formata o número com 2 casas; `%%` imprime um `%` literal. O formato segue a *localidade* do computador: num Windows em português do Brasil sai `56,25` (vírgula), e por isso o código de leitura aceita vírgula. `setSelectedItem(produto.getCategoria())` seleciona no combo o item igual ao objeto; como o combo contém os mesmos objetos do repositório, a comparação por identidade encontra a categoria certa. `setSelectedIndex(-1)` deixa o combo sem nenhuma seleção.

### 11.4 `BuscaProdutoPresenter`

Controla a tela de pesquisa: filtra os produtos, lista o resultado e abre as demais telas de produto.

```java
public class BuscaProdutoPresenter {
    private BuscaProdutoView view;
    private IProdutoRepository repositoryProduto;
    private ICategoriaRepository repositoryCategoria;
    private IHistoricoPrecoRepository repositoryHistorico;
    private ProdutoService produtoService;
    private ProdutoPresenter produtoPresenter;
    private List<Produto> produtosPesquisados = new ArrayList<>();
```

O campo mais importante é `produtosPesquisados`: uma lista com **os mesmos produtos, na mesma ordem, das linhas que estão na tabela neste momento**. Ela existe porque a tabela só guarda textos e números; para saber *qual produto* está numa linha, o presenter usa o índice da linha na lista (`produtosPesquisados.get(linha)`). A tabela desta tela não permite reordenar por clique, então a linha vista pelo usuário e a posição na lista sempre coincidem.

```java
    public BuscaProdutoPresenter(IProdutoRepository repositoryProduto, ICategoriaRepository repositoryCategoria,
                                 IHistoricoPrecoRepository repositoryHistorico){
        view = new BuscaProdutoView();
        this.repositoryProduto = repositoryProduto;
        this.repositoryCategoria = repositoryCategoria;
        this.repositoryHistorico = repositoryHistorico;
        this.produtoService = new ProdutoService(repositoryProduto, repositoryCategoria, repositoryHistorico);
        configuraView();
    }
```

Recebe os três repositórios. O de categorias e o de históricos não são usados aqui diretamente: são repassados às telas de produto que esta tela abre e ao service (que usa o de categorias para validar e o de históricos para apagar os registros de um produto excluído).

```java
    private void configuraView(){
        view.setVisible(false);
        popularFiltro();
        listarProdutos();
        ... listeners de Buscar, Fechar, Novo, Visualizar e Excluir ...
        view.getTblProdutosPesquisados().getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                boolean selecionado = view.getTblProdutosPesquisados().getSelectedRow() != -1;
                view.getBtnVisualizar().setEnabled(selecionado);
                view.getBtnExcluir().setEnabled(selecionado);
            }
        });
        view.setDefaultCloseOperation(BuscaProdutoView.DISPOSE_ON_CLOSE);
        view.setVisible(true);
    }
```

Antes de mostrar a janela, `popularFiltro()` coloca as duas opções do combo e `listarProdutos()` já exibe todos. O listener especial é o `ListSelectionListener`, que o Swing chama **toda vez que a seleção de linhas muda**: ele liga Visualizar e Excluir quando há uma linha selecionada e os desliga quando não há. Como limpar a tabela remove a seleção, depois de qualquer busca ou atualização esses dois botões voltam sozinhos ao estado desligado, atendendo à regra de que Visualizar fica desabilitado sem seleção.

```java
    private void buscar(){
        String filtro = view.getCmbFiltro().getSelectedItem().toString();
        String caixaDePesquisa = view.getTxtPesquisa().getText().toLowerCase();
        boolean encontrou = false;
        limparTabela();

        if(caixaDePesquisa.isBlank()){
            JOptionPane.showMessageDialog(view, "Informe um valor para pesquisa");
            listarProdutos();
            return;
        }

        if(filtro.equals("Nome do Produto")){
            for(Produto produto : repositoryProduto.listar()){
                if(produto.getNomeProduto().toLowerCase().contains(caixaDePesquisa)){
                    listarProdutoPesquisado(produto);
                    encontrou = true;
                }
            }
        }
        else if(filtro.equals("Categoria")){
            for(Produto produto : repositoryProduto.listar()){
                if(produto.getCategoria().getNomeCategoria().toLowerCase().contains(caixaDePesquisa)){
                    listarProdutoPesquisado(produto);
                    encontrou = true;
                }
            }
        }

        if(!encontrou){
            JOptionPane.showMessageDialog(view, "Produto nao encontrado");
        }
    }
```

A busca, em ordem:

1. Lê o filtro escolhido (`"Nome do Produto"` ou `"Categoria"`) e o texto digitado **convertido para minúsculas**.
2. Esvazia a tabela e a lista `produtosPesquisados` (`limparTabela`).
3. Se o texto está vazio, avisa, mostra todos os produtos de novo e termina (`return`).
4. Conforme o filtro, percorre **todos** os produtos do repositório e, para cada um, compara o campo (nome ou nome da categoria, também em minúsculas) com `contains(texto)`. `contains` é uma busca por **trecho**: digitar `livro` acha "Livro didático" e "Livro paradidático". Passar tudo para minúsculas torna a busca insensível a maiúsculas; ela continua sensível a acentos (`educacao` não acha "Educação").
5. Cada produto que combina vai para `listarProdutoPesquisado`.
6. Se nenhum combinou, avisa "Produto nao encontrado".

```java
    private void listarProdutoPesquisado(Produto produto){
        produtosPesquisados.add(produto);
        DefaultTableModel modelo = (DefaultTableModel) view.getTblProdutosPesquisados().getModel();
        modelo.addRow(new Object[]{
            produto.getNomeProduto(),
            produto.getPrecoCusto(),
            produto.getCategoria().getNomeCategoria(),
            produto.getMargemLucro(),
            produto.getPrecoVenda()
        });
    }

    private void listarProdutos(){
        limparTabela();
        for (Produto produto : repositoryProduto.listar()) {
            listarProdutoPesquisado(produto);
        }
    }

    private void limparTabela(){
        produtosPesquisados.clear();
        DefaultTableModel modelo = (DefaultTableModel) view.getTblProdutosPesquisados().getModel();
        modelo.setRowCount(0);
    }
```

`listarProdutoPesquisado` faz as **duas coisas que precisam ficar juntas**: acrescenta o produto à lista e acrescenta a linha na tabela. Como todas as inclusões passam por ele, lista e tabela nunca saem de sincronia. As cinco colunas seguem a ordem do cabeçalho da view (nome, custo, categoria, margem, preço de venda). Os números são colocados como `double` (autoboxing para `Double`), que combina com o tipo da coluna declarado na view. `listarProdutos` mostra todos reutilizando o mesmo método; `limparTabela` zera lista e tabela.

```java
    private void novo(){
        produtoPresenter = new ProdutoPresenter(repositoryProduto, repositoryCategoria, repositoryHistorico);
    }

    private void visualizar(){
        int linha = view.getTblProdutosPesquisados().getSelectedRow();
        if (linha == -1) {
            throw new IllegalArgumentException("Selecione um produto na tabela para visualizar.");
        }
        Produto produto = produtosPesquisados.get(linha);
        produtoPresenter = new ProdutoPresenter(repositoryProduto, repositoryCategoria, repositoryHistorico);
        produtoPresenter.visualizar(produto);
    }
```

**Novo** abre a tela de produto (que nasce em modo de inclusão). **Visualizar** pega a linha selecionada, descobre o `Produto` pela lista paralela, abre uma tela de produto e a coloca em visualização. A conferência de `linha == -1` é uma segunda barreira: o botão já está desligado sem seleção, mas o código não depende só disso. O campo `produtoPresenter` é gravado e nunca lido; poderia ser uma variável local. Depois de incluir ou editar um produto na outra janela, esta tabela **não** se atualiza sozinha: ela só é reconstruída em uma nova busca ou exclusão.

```java
    private void excluir(){
        int linha = view.getTblProdutosPesquisados().getSelectedRow();
        if (linha == -1) {
            throw new IllegalArgumentException("Selecione um produto na tabela para excluir.");
        }
        Produto produto = produtosPesquisados.get(linha);
        int confirmacao = JOptionPane.showConfirmDialog(view, "Deseja realmente excluir o produto " + produto.getNomeProduto(), "Confirmacao de Exclusao", JOptionPane.YES_NO_OPTION);
        if (confirmacao == JOptionPane.YES_OPTION){
            produtoService.excluir(produto.getIdProduto());
            JOptionPane.showMessageDialog(view, "Produto: " + produto.getNomeProduto() + " excluido com sucesso");
            listarProdutos();
        }
        else{
            JOptionPane.showMessageDialog(view, "Exclusao cancelada");
        }
    }
```

O fluxo é parecido com o de categorias, com uma diferença: o service recebe o **id** do produto (`produto.getIdProduto()`), localiza o objeto, remove-o do repositório de produtos e **remove também os registros de histórico dele**. Em seguida `listarProdutos()` refaz a tabela com todos os produtos restantes (o filtro anterior é descartado).

### 11.5 `CalculoMargemPrecoPresenter`

```java
public class CalculoMargemPrecoPresenter {
    private CalculoPrecoService calculoMargem;
    private IProdutoRepository produtoRepository;
    private CalculoMargemPrecoView view;
    private LocalDate data;

    public CalculoMargemPrecoPresenter(IProdutoRepository produtoRepository, IHistoricoPrecoRepository historicoRepository){
        this.produtoRepository = produtoRepository;
        this.calculoMargem = new CalculoPrecoService(produtoRepository, historicoRepository);
        this.data = LocalDate.now();
        this.view = new CalculoMargemPrecoView();
        configuraView();
    }
```

O service de cálculo atua sobre a lista de produtos e grava os registros de histórico, então recebe os repositórios de produtos e de históricos. `data` guarda o dia de hoje, usado apenas para exibição.

```java
    private void configuraView(){
        view.setVisible(false);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dataFormatada = data.format(formatter);
        view.getCmbData().addItem(dataFormatada);
        view.getCmbData().setSelectedItem(dataFormatada);
        listarProdutosNaTabela();
        view.getBtnCalcular().addActionListener( ... calcular(); ... );
        view.setDefaultCloseOperation(CalculoMargemPrecoView.DISPOSE_ON_CLOSE);
        view.setVisible(true);
    }
```

`DateTimeFormatter.ofPattern("dd/MM/yyyy")` define o formato brasileiro (`dd` dia, `MM` mês com dois dígitos, `yyyy` ano). `data.format(formatter)` transforma o `LocalDate` em texto, por exemplo `10/10/2026`, que vira o único item do combo e fica selecionado. A tabela já abre preenchida com o estado atual dos produtos.

```java
    private void listarProdutosNaTabela(){
        DefaultTableModel modeloTabela = (DefaultTableModel) view.getTblProdutosCalculados().getModel();
        modeloTabela.setNumRows(0);

        for (Produto produto : produtoRepository.listar()) {
            modeloTabela.addRow(new Object[]{
                produto.getNomeProduto(),
                produto.getPrecoCusto(),
                produto.getCategoria().getNomeCategoria(),
                produto.getMargemLucro(),
                produto.getPrecoVenda()
            });
        }
    }

    private void calcular(){
        boolean podeCalcular = calculoMargem.calcularPrecos();
        listarProdutosNaTabela();
        if (!podeCalcular) {
            JOptionPane.showMessageDialog(view, "Ainda nao se passaram 10 dias desde o ultimo calculo.");
        }
    }
```

O que acontece no clique em **Calcular**: o presenter delega **todo** o cálculo ao service, que devolve `true` se calculou e `false` se o último cálculo foi há menos de 10 dias. Em qualquer caso, a tabela é reconstruída lendo os produtos, de modo que mostra o que realmente está gravado (valores novos depois de um cálculo; os valores antigos, intactos, se foi bloqueado). Se houve bloqueio, aparece o aviso. O presenter não faz nenhuma conta: só aciona e exibe.

Com os dados do Seeder, o primeiro clique do dia calcula todos os produtos (cada um passa a ter 2 registros no histórico); o segundo clique no mesmo dia não altera nada e mostra o aviso.

### 11.6 `ProdutoHistoricoPresenter`

```java
public class ProdutoHistoricoPresenter {
    private ProdutoHistoricoView view;
    private Produto produto;
    private IHistoricoPrecoRepository historicoRepository;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public ProdutoHistoricoPresenter(Produto produto, IHistoricoPrecoRepository historicoRepository) {
        this.produto = produto;
        this.historicoRepository = historicoRepository;
        this.view = new ProdutoHistoricoView();
        configuraView();
    }
```

Recebe o produto cujo histórico será exibido e o repositório de históricos, de onde os registros são lidos. `final` no formatador indica que a referência não será trocada.

```java
    private void configuraView() {
        view.setVisible(false);
        carregarDados();
        listar();
        view.getBtnFechar().addActionListener( ... fechar(); ... );
        view.setDefaultCloseOperation(ProdutoHistoricoView.DISPOSE_ON_CLOSE);
        view.setVisible(true);
    }

    private void carregarDados() {
        if (produto != null) {
            view.getTxtNomeProduto().setText(produto.getNomeProduto());
            if (produto.getCategoria() != null) {
                view.getTxtCategoria().setText(produto.getCategoria().getNomeCategoria());
            }
        }
    }

    private void listar() {
        DefaultTableModel modelo = (DefaultTableModel) view.getTblHistorico().getModel();
        modelo.setRowCount(0);
        for (HistoricoPreco historico : historicoRepository.listarPorProduto(produto)) {
            modelo.addRow(new Object[]{
                historico.getData().format(formatter),
                historico.getPercentualLucro(),
                historico.getPrecoVenda()
            });
        }
    }

    private void fechar() { view.dispose(); }
}
```

`carregarDados` preenche os dois campos bloqueados do topo (produto e categoria). `listar` pede ao repositório os registros **desse produto** (`listarPorProduto`), que os devolve já **do mais recente para o mais antigo**, e cada `HistoricoPreco` vira uma linha: a data formatada como texto, o percentual e o preço, na ordem das colunas "Data", "Percentual de lucro (%)" e "Preço de venda". O presenter só percorre a lista com um for-each; a ordenação é responsabilidade do repositório (seção 6.4), o que cumpre a regra §9.3 da especificação.

## 12. Fluxos completos: do clique até a memória

Agora que todas as peças foram explicadas, vamos acompanhar situações reais de ponta a ponta. Em cada passo está dito **quem** executa e **o que muda na memória**. Os números usam os dados do Seeder (21 produtos, ids de 0 a 20; 7 categorias, ids de 0 a 6).

### 12.1 Abrir o programa

1. A JVM chama `Projeto2.main`.
2. `new TelaPrincipal()` cria a janela e o menu (ainda invisível).
3. São criados os três repositórios, vazios.
4. `new Seeder(...)`: sete `Categoria` são criadas e salvas (ids 0 a 6); depois 21 `Produto` são criados e salvos (ids 0 a 20) e, para cada um, o Seeder define margem e preço de venda e **salva no repositório de históricos um registro datado de hoje menos 10 dias**.
5. `new TelaPrincipalPresenter(...)` registra os quatro listeners de menu e chama `view.setVisible(true)`: a janela aparece.
6. `main` termina, mas a thread de eventos do Swing mantém o programa vivo esperando cliques.

### 12.2 Incluir um produto

Exemplo: "Cola branca", R$ 4,50, categoria Papelaria.

1. O usuário escolhe *Dados → Incluir Produtos*. O Swing, na thread de eventos, chama o `actionPerformed` registrado no item de menu.
2. O listener faz `new ProdutoPresenter(produtoRepository, categoriaRepository, historicoRepository)`.
3. O construtor cria o `ProdutoService` e a `ProdutoView`, e executa `setModo(new InclusaoProdutoState(this))`. O construtor do estado chama `novo()`, que chama `produtoPresenter.modoInclusao()`: rótulo "Modo: Inclusão", campos vazios e liberados, Salvar e Cancelar visíveis, Editar e Histórico escondidos.
4. `configuraView()` coloca as 7 categorias no combo, liga os botões e mostra a janela. O campo `produto` está `null`.
5. O usuário digita o nome, digita `4,50` e escolhe Papelaria. Clica em **Salvar**.
6. `salvar()` lê os campos; `4,50` vira `4.50` e depois o `double` 4,5. Como `produto == null`, chama `produtoService.salvar("Cola branca", 4.5, papelaria)`.
7. O service valida: nome não vazio, preço maior que zero, categoria informada e existente no repositório. Tudo certo.
8. `new Produto(...)` cria o objeto: margem 0.0, preço de venda 0.0, nenhum registro no repositório de históricos.
9. `produtoRepository.salvar` atribui o id **21** (o contador estava em 21), coloca o objeto no fim da lista e passa o contador para 22.
10. O presenter mostra "Produto: Cola branca salvo com sucesso" e chama `modo.novo()`, que limpa a tela para o próximo cadastro.

**Na memória:** a lista de produtos passou de 21 para 22 elementos. O novo produto **não tem margem nem preço ainda**: esses valores só aparecem depois de um cálculo. Ele também não tem nenhum registro de histórico.

Se no passo 5 o usuário tivesse digitado `abc` no preço, o passo 6 lançaria uma `IllegalArgumentException` ("Preco de custo invalido..."), o listener a capturaria, mostraria o diálogo "Falha: ...", e **nada** seria criado.

### 12.3 Buscar, visualizar e ver o histórico

1. *Dados → Buscar Produtos* cria o `BuscaProdutoPresenter`. A tabela já abre com os produtos (cada um passa por `listarProdutoPesquisado`, que alimenta a lista paralela e a tabela).
2. O usuário escolhe o filtro "Categoria", digita `papelaria` e clica em **Buscar**. O presenter esvazia a tabela e percorre os produtos; os 5 cuja categoria contém "papelaria" (em minúsculas) entram na tabela.
3. Ao clicar numa linha, o `ListSelectionListener` liga os botões Visualizar e Excluir.
4. Em **Visualizar**: o presenter vê `getSelectedRow()` (por exemplo, 1), pega `produtosPesquisados.get(1)` (o objeto `Produto` verdadeiro, não uma cópia), cria um `ProdutoPresenter` e chama `visualizar(produto)`.
5. O `ProdutoPresenter` começa em inclusão, guarda o produto, e `modo.visualizar()` troca para `VisualizacaoProdutoState`. O construtor desse estado chama `modoVisualizacao()`, que bloqueia os campos e chama `carregarDadosProduto()`: nome, custo `1,20`, categoria Papelaria selecionada no combo, margem `30,00%` e preço de venda `1,56`.
6. Em **Visualizar histórico de preços**: `new ProdutoHistoricoPresenter(produto, repositoryHistorico)`. Ele preenche produto e categoria e pede ao repositório de históricos os registros desse produto (do mais recente para o mais antigo) e mostra uma linha: a data de 10 dias atrás, 30 e 1,56.

### 12.4 Mudar a margem de uma categoria

1. *Dados → Categorias* abre o `CategoriaPresenter`, que entra em visualização e carrega a tabela.
2. O usuário seleciona "Papelaria" e clica em **Editar**. O presenter troca para `EdicaoCategoriaState` e copia nome e percentual (`30.0`) para os campos.
3. Troca o percentual para `32` e clica em **Salvar**. Como há linha selecionada, o caminho é de edição: `categoriaService.editar(categoria, "Papelaria", 32.0)`.
4. O service confere nome, percentual e duplicidade (a própria Papelaria é ignorada), e então o setter altera o objeto: `percentualLucro` passa a 32.0.
5. O presenter volta a visualização e recarrega a tabela.

**Na memória:** só **um** número mudou, dentro do objeto `Categoria` Papelaria. Todos os produtos dessa categoria apontam para ele. Eles **ainda mostram 30,00% e o preço antigo**, porque `margemLucro` e `precoVenda` são campos próprios de cada produto, e os históricos não foram tocados. A nova margem só será usada no próximo cálculo.

### 12.5 Calcular margem e preço de venda

Continuando o exemplo: depois da mudança para 32%.

1. *Dados → Calcular Margem de Lucro* cria o `CalculoMargemPrecoPresenter`, que mostra a data de hoje e a tabela atual.
2. O usuário clica em **Calcular**. O presenter chama `calculoMargem.calcularPrecos()`.
3. O service pergunta ao repositório de históricos a data do último cálculo **de qualquer produto**. Com os dados do Seeder, é hoje menos 10 dias.
4. O `ValidadorDatasService` soma 10 dias a essa data (o resultado é hoje) e responde **sim**, porque hoje não é antes da data permitida. A verificação vale para o sistema todo, então "Cola branca", que ainda não tem nenhum registro, é calculada junto com os outros.
5. Para "Lápis grafite HB" (custo 1,20, Papelaria): percentual vigente 32; 32 / 100 = 0,32; 1 + 0,32 = 1,32; 1,20 × 1,32 = 1,584; arredondado para duas casas (`HALF_UP`), **1,58**. Para a "Caneta esferográfica azul" (2,20): 2,20 × 1,32 = 2,904, ou seja, **2,90**.
6. O produto recebe `precoVenda = 1.58` e `margemLucro = 32.0`, e o service salva no repositório de históricos um `HistoricoPreco` com o id do Lápis, a data de hoje, 32.0 e 1.58. Esse passa a ser o registro mais recente do produto.
7. O método devolve `true`. O presenter reconstrói a tabela, que agora mostra os valores novos.
8. Se o usuário clicar em Calcular de novo no mesmo dia: a data do último cálculo agora é hoje, a data permitida é hoje mais 10 dias, e a resposta é **não**. O método devolve `false` **sem alterar nenhum produto e sem criar registros**, e o aviso dos 10 dias aparece.

**Na memória:** cada produto passou a ter margem e preço novos e um registro a mais no histórico; os registros antigos continuam iguais (30%, 1,56).

### 12.6 Tentar excluir uma categoria

1. Na tela de categorias, o usuário seleciona "Limpeza" e clica em **Excluir**.
2. O presenter pega a categoria da linha e chama `categoriaService.validarExclusao(id)`.
3. O service percorre todos os produtos; encontra "Detergente líquido", cuja categoria tem aquele id, e lança `IllegalArgumentException("Existem produtos associados...")`.
4. O listener captura e mostra "Falha: Existem produtos associados a esta categoria. Ela nao pode ser excluida." A caixa de confirmação **nem chega a abrir** e nada é removido.

Se a categoria fosse nova, sem produtos, o passo 3 passaria sem erro; a caixa "Deseja realmente excluir?" abriria; ao clicar em Sim, o service buscaria a categoria pelo id e o repositório a removeria da lista com `Iterator`. A lista ficaria uma categoria menor e a tabela seria recarregada.

## 13. Apêndice: pendências conhecidas e glossário

### 13.1 O que ainda difere da especificação ou merece cuidado

A parte de regras (services, repositórios, Seeder) foi conferida com testes em código, sem abrir telas. As observações sobre as telas vêm da leitura do código e não foram executadas na interface gráfica.

| Pendência | Onde | O que acontece hoje |
| --- | --- | --- |
| Data da tela ignorada | `CalculoMargemPrecoPresenter` e `CalculoPrecoService` | O combo mostra a data de hoje, mas o service usa `LocalDate.now()` por conta própria (§11) |
| Busca desatualizada | `BuscaProdutoPresenter` | Após incluir ou editar um produto em outra janela, a tabela só atualiza em nova busca ou exclusão |
| Produto sem cálculo mostra zero | `BuscaProdutoPresenter`, `ProdutoPresenter` | Produtos criados depois do Seeder exibem `0.0` / `0,00` em margem e preço até o primeiro cálculo; a especificação aceita campo vazio |
| Novo com linha selecionada | `CategoriaPresenter.salvar()` | Com uma linha ainda selecionada, Salvar segue o ramo de edição e renomeia a categoria selecionada em vez de criar outra |
| Editar sem seleção | `CategoriaPresenter.editar()` | Troca para o modo de edição antes de conferir a seleção; o aviso aparece, mas a tela fica em edição |
| X da tela de categorias | `CategoriaPresenter` | Não troca `EXIT_ON_CLOSE` por `DISPOSE_ON_CLOSE`; fechar pelo X encerra o programa |
| Percentual não numérico | `CategoriaPresenter.salvar()` | Mostra a mensagem crua do Java (`For input string...`); o preço do produto já tem mensagem amigável |
| Código que sobrou | vários | Variáveis e campos sem uso: `seeder` e `telaPrincipalPresenter` no `main`, `produtoPresenter` na busca e `repositoryProduto` no `ProdutoPresenter` |

### 13.2 Glossário

| Termo | Significado neste projeto |
| --- | --- |
| **Model** | Classes de domínio: `Categoria`, `Produto`, `HistoricoPreco` |
| **View** | Janela Swing sem lógica: componentes e getters |
| **Presenter** | Classe que liga a view aos services e repositórios; registra os listeners |
| **Passive View** | Variante do MVP em que a view é totalmente passiva; o presenter decide tudo |
| **State** | Padrão em que cada modo da tela é um objeto com seu próprio comportamento |
| **Repository** | Guarda e recupera objetos; aqui, listas em memória |
| **Service** | Regras de negócio: validações e cálculos |
| **Seeder** | Carga inicial de dados ao abrir o programa |
| **Interface** | Contrato de métodos sem corpo; permite trocar a implementação |
| **Polimorfismo** | Usar um objeto pelo tipo da interface sem saber a classe concreta |
| **Referência** | Endereço de um objeto; duas variáveis podem apontar para o mesmo objeto |
| **`null`** | Referência que não aponta para nenhum objeto |
| **Identidade vs. `equals`** | `==` compara endereços; `equals` compara conteúdo, mas sem ser sobrescrito se comporta como `==` |
| **Listener** | Objeto que o Swing chama quando acontece um evento (clique, seleção) |
| **Classe anônima** | Classe sem nome criada e instanciada no mesmo lugar, usada para os listeners |
| **EDT** | Thread de despacho de eventos do Swing, que executa os listeners |
| **`DefaultTableModel`** | Modelo de dados de uma `JTable`; linhas e colunas |
| **`GroupLayout`** | Gerenciador de layout gerado pelo NetBeans, com grupos horizontal e vertical |
| **Iterator** | Objeto para percorrer uma coleção e remover elementos com segurança |
| **Exceção *unchecked*** | Exceção (`RuntimeException`) que o compilador não obriga a tratar |
| **Autoboxing** | Conversão automática entre `double` e `Double` (e tipos parecidos) |
| **`static` / `final`** | Pertence à classe, não ao objeto / não pode ser reatribuído |
| **`LocalDate`** | Data sem horário; imutável |
| **`BigDecimal`** | Número decimal exato, usado aqui para arredondar o preço |
| **Maven / POM** | Ferramenta de build e o arquivo `pom.xml` que a configura |
| **Cast** | Dizer ao compilador que um `Object` deve ser tratado como outro tipo, por exemplo `(Categoria)` |
