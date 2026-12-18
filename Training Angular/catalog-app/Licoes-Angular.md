# Catalog App: Lições práticas de Angular

**Projeto:** `catalog-app`  
**Objetivo:** construir um catálogo de produtos em Angular moderno, começando com dados mockados e evoluindo para componentes, comunicação, rotas, formulários, Signals e testes.  
**Formato:** apontamentos passo a passo, com explicações curtas, dúvidas e material para um futuro vídeo.

> Este documento regista o que fizemos nesta sessão. Algumas etapas foram propostas e não confirmadas individualmente; estão identificadas quando relevante.

## 0. Planeamento e criação do projeto

Escolhemos começar por um **catálogo** em vez de um e-commerce completo. Assim praticamos os fundamentos antes de acrescentar carrinho, pagamentos ou backend.

### Roteiro previsto

1. Criar a base do projeto.
2. Definir o modelo `Item` e um serviço com produtos mockados.
3. Mostrar uma lista de produtos.
4. Criar uma página de detalhes e configurar rotas.
5. Criar formulários de criação e edição, com validação.
6. Adicionar pesquisa, filtragem e ordenação.
7. Melhorar a interface e os estados vazios.
8. Evoluir para Signals, HTTP/backend e testes.

### Criar a aplicação

No terminal, dentro da pasta onde queres criar o projeto:

```bash
ng new catalog-app
cd catalog-app
```

O `ng new` cria automaticamente a pasta e os ficheiros da aplicação.

**Escolhas feitas durante a instalação:**
- Estilos: **SCSS**, por ser o formato usado no trabalho.
- Server-side rendering (SSR): **não**, para simplificar o estudo inicial.
- Configuração de ferramentas de IA: **nenhuma**, por enquanto.
- Partilha de dados de utilização: **não**.

Para iniciar:

```bash
ng serve
```

Se a porta 4200 já estiver ocupada:

```bash
ng serve --port 4201
```

Depois, abrir `http://localhost:4201`.

**Dúvida: precisamos de backend já?**  
Não. Começamos com dados mockados num serviço Angular. Mais tarde, podemos substituir a implementação por chamadas HTTP a uma API, sem misturar dois projetos logo no início.

---

## 1. Criar o modelo de dados

Criámos a pasta `src/app/models` e o ficheiro `item.model.ts`:

```typescript
export interface Item {
  id: number;
  name: string;
  description: string;
  price: number;
}
```

**Significado de cada parte:**
- `export`: permite importar a interface noutros ficheiros.
- `interface`: descreve a estrutura que um objeto deve respeitar.
- `id: number`: identificador numérico.
- `name: string`: nome em texto.
- `description: string`: descrição em texto.
- `price: number`: preço numérico.

**Dúvida: `String`/`Number` ou `string`/`number`?**  
Usa os tipos primitivos **minúsculos** (`string`, `number`) em TypeScript.

**Dúvida: é mesmo ponto e vírgula?**  
Sim, `;` é uma convenção comum para separar membros da interface. TypeScript também aceita outras formas de separação; o essencial é manter consistência.

---

## 2. Criar o serviço de produtos mockados

Comando:

```bash
ng g s services/product
```

O Angular criou `src/app/services/product.ts` e o respetivo ficheiro de teste.

Conteúdo do serviço:

```typescript
import { Injectable } from '@angular/core';
import { Item } from '../models/item.model';

@Injectable({
  providedIn: 'root',
})
export class Product {
  private readonly products: Item[] = [
    {
      id: 1,
      name: 'Laptop',
      description: 'Laptop para trabalho',
      price: 999.99,
    },
    {
      id: 2,
      name: 'Monitor',
      description: 'Monitor de 27 polegadas',
      price: 249.99,
    },
  ];

  getProducts(): Item[] {
    return this.products;
  }
}
```

**Explicação curta:**
- `@Injectable`: permite que o serviço participe no sistema de injeção de dependências do Angular.
- `providedIn: 'root'`: disponibiliza o serviço no injetor principal da aplicação, normalmente com uma instância partilhada.
- `private`: impede o acesso direto à propriedade fora da classe.
- `readonly`: impede reatribuir a propriedade `products` (não torna os objetos do array imutáveis).
- `Item[]`: array de objetos com a estrutura `Item`.
- `getProducts(): Item[]`: método que devolve a lista; `: Item[]` indica o tipo de retorno.

**O que são dados mockados?**  
São dados de exemplo, definidos localmente, para desenvolver e testar a interface antes de existir uma API real.

---

## 3. Compreender injeção de dependências (DI)

**Ideia principal:** em vez de o componente criar manualmente um serviço, pede ao Angular que lhe forneça uma instância.

Sem DI:

```typescript
private productService = new Product();
```

Com DI, no contexto de um componente Angular:

```typescript
private readonly productService = inject(Product);
```

**O que acontece?**
1. `inject(Product)` pede uma instância ao injetor Angular.
2. O Angular procura um provider adequado.
3. Cria o serviço se necessário ou reutiliza a instância existente.
4. O componente pode chamar os métodos do serviço.

**Porque é útil?** Separa responsabilidades, facilita reutilização e permite substituir dependências nos testes.

**Dúvida: DI é difícil de visualizar?**  
Na prática, basta observar o componente a chamar `inject(Product)` e depois `getProducts()`. É precisamente o que fizemos no passo seguinte.

---

## 4. Criar a lista de produtos

Comando:

```bash
ng g c components/product-list
```

O Angular criou o componente standalone e os ficheiros `.ts`, `.html`, `.scss` e de testes.

Em `src/app/components/product-list/product-list.ts`:

```typescript
import { Component, inject } from '@angular/core';
import { Product } from '../../services/product';

@Component({
  selector: 'app-product-list',
  imports: [],
  templateUrl: './product-list.html',
  styleUrl: './product-list.scss',
})
export class ProductList {
  private readonly productService = inject(Product);

  protected readonly products = this.productService.getProducts();
}
```

**Explicação curta:**
- `@Component`: define os metadados do componente.
- `selector`: nome da tag HTML usada para apresentar o componente.
- `imports`: componentes, diretivas ou pipes standalone usados pelo template.
- `templateUrl`: caminho do HTML.
- `styleUrl`: caminho do SCSS.
- `inject(Product)`: obtém o serviço por DI.
- `protected readonly products`: expõe a lista ao template sem a tornar uma propriedade pública geral.

**Nota sobre o IntelliJ:** os textos cinzentos `: Product` e `: Item[]` vistos no editor eram *inlay hints*, não código escrito no ficheiro.

### Primeiro template da lista

Em `product-list.html`:

```html
<h2>Product Catalog</h2>

@for (product of products; track product.id) {
  <div>
    <h3>{{ product.name }}</h3>
    <p>{{ product.description }}</p>
    <p>Price: {{ product.price }} €</p>
  </div>
} @empty {
  <p>No products available.</p>
}
```

**Explicação curta:**
- `@for`: percorre a lista.
- `product of products`: cada elemento da lista é disponibilizado como `product`.
- `track product.id`: identifica cada elemento para atualizações eficientes do DOM.
- `{{ ... }}`: interpolação, apresenta valores no HTML.
- `@empty`: conteúdo mostrado se a lista estiver vazia.

### Ligar ao componente principal

No `src/app/app.ts`, importar `ProductList` e adicioná-lo ao array `imports` do componente `App`:

```typescript
import { ProductList } from './components/product-list/product-list';
```

```typescript
imports: [RouterOutlet, ProductList],
```

No `app.html`, acrescentar:

```html
<app-product-list />
```

**Resultado observado:** o browser apresentou Laptop e Monitor, com descrição e preço. Inicialmente mantivemos também a página de boas-vindas do Angular. Depois, sugerimos limpar o `app.html` e deixar apenas a lista.

**Dúvida: é necessário remover `RouterOutlet` e o `title = signal('catalog-app')` do `app.ts`?**  
Não é necessário para esta fase. `RouterOutlet` será útil quando adicionarmos rotas. O `title` é um Signal inicial que poderemos explorar mais tarde. Se não forem usados, podem ser limpos posteriormente.

---

## 5. Criar um componente filho com Signal Input

Comando:

```bash
ng g c components/product-card
```

Objetivo: `ProductList` fica responsável por percorrer a lista; `ProductCard` apresenta **um produto**.

Em `product-card.ts`:

```typescript
import { Component, input } from '@angular/core';
import { Item } from '../../models/item.model';

@Component({
  selector: 'app-product-card',
  imports: [],
  templateUrl: './product-card.html',
  styleUrl: './product-card.scss',
})
export class ProductCard {
  readonly product = input.required<Item>();
}
```

**Explicação de `input.required<Item>()`:**
- `input()`: API moderna do Angular para receber dados do componente pai como um Signal.
- `.required`: o pai tem de fornecer esse input.
- `<Item>`: tipo do valor recebido.
- `readonly`: impede reatribuir a propriedade que guarda o Signal.
- `product()`: lê o valor atual do Signal; os parênteses são importantes.

**Dúvida: posso usar `input.required()` sem `<Item>`?**  
Sim, sintaticamente, mas o valor fica com tipo `unknown` se não houver outra informação para inferência. Para este caso, `input.required<Item>()` dá segurança de tipos e acesso às propriedades do produto.

**Alternativa com valor inicial:** `input(valorInicial)` permite ao TypeScript inferir o tipo a partir desse valor, mas não torna o input obrigatório.

---

## 6. Passar dados do pai para o filho

Em `product-card.html`:

```html
<h3>{{ product().name }}</h3>
<p>{{ product().description }}</p>
<p>Price: {{ product().price }} €</p>
```

Em `product-list.ts`, importar o componente filho:

```typescript
import { ProductCard } from '../product-card/product-card';
```

E colocá-lo no decorator:

```typescript
imports: [ProductCard],
```

Substituir o template `product-list.html` por:

```html
<h2>Product Catalog</h2>

@for (product of products; track product.id) {
  <app-product-card [product]="product" />
} @empty {
  <p>No products available.</p>
}
```

**O que significa `[product]="product"`?**
- `[product]` à esquerda: input do componente filho.
- `product` à direita: variável do `@for` no componente pai.
- O Angular passa cada produto ao respetivo `ProductCard`.

**Fluxo completo:** serviço `Product` → componente `ProductList` → `@for` → input `ProductCard` → HTML do cartão.

**Resultado esperado:** a apresentação visual mantém-se semelhante, mas a responsabilidade de desenhar cada produto passa para o componente filho.

> Esta foi a última implementação orientada na sessão. O utilizador confirmou posteriormente um push, mas não houve confirmação visual adicional do resultado deste último template.

---

## 7. Git e GitHub: registar o progresso sem afetar o Bitbucket da Bosch

**Contexto:** o repositório `dantovsky/Preparation-for-BOSCH` pertence à conta pessoal e foi partilhado com a conta GitHub `DanteAtBosch`, usada no computador de trabalho.

O primeiro `git push` falhou com:

```text
remote: Invalid username or token. Password authentication is not supported for Git operations.
```

### Diagnóstico seguro

```bash
git remote -v
git status
git config --show-origin --get-all credential.helper
git config --show-origin --get-regexp "^credential\."
```

**O que verificámos:**
- O remote apontava para `https://github.com/dantovsky/Preparation-for-BOSCH.git`.
- Havia um commit local por enviar e o working tree estava limpo.
- O Git Credential Manager já estava instalado.
- Existiam configurações específicas para proxy e Bitbucket da Bosch, que não alterámos.

No Windows, também consultámos os nomes de credenciais guardadas:

```powershell
cmdkey /list | findstr /i github
```

Não apagámos credenciais.

### Testar leitura sem enviar código

```bash
git -c credential.username=DanteAtBosch ls-remote https://github.com/dantovsky/Preparation-for-BOSCH.git HEAD
```

**Significado:** `-c` aplica a opção apenas àquele comando; `ls-remote` consulta referências remotas. Um sucesso de leitura **não prova** permissão de escrita nem, num repositório público, que houve autenticação.

### Simular push

```bash
git -c credential.username=DanteAtBosch push --dry-run origin main
```

O Git Credential Manager abriu uma janela de login. Foi utilizada a autenticação por código, e o dry-run indicou que o push poderia prosseguir.

### Enviar o commit

```bash
git -c credential.username=DanteAtBosch push origin main
git status
```

**Resultado observado:** push bem-sucedido; branch `main` sincronizada com `origin/main` e working tree limpo.

Nos pushes seguintes, `git push` simples também funcionou, porque a autenticação passou a estar disponível.

### Dúvidas importantes sobre segurança

**Isto altera as configurações dos repositórios Bosch?**  
A opção `-c` é temporária e não modifica os ficheiros de configuração. As credenciais do GitHub podem, contudo, ser guardadas pelo Git Credential Manager no Windows. Isso é diferente de alterar a configuração do Bitbucket.

**Como verificar antes e depois?**  
Dentro do mesmo repositório Bosch, consultar `git config --show-origin --list` e comparar os resultados. O utilizador fez essa comparação e não observou diferenças. Isto verifica configurações, **não** valida diretamente as credenciais ou a autenticação do Bitbucket.

**Poderíamos configurar só este repositório?**  
Sim, com `git config --local`, que escreve no `.git/config` do repositório atual. Mas nesta sessão resolvemos o problema sem precisar de aplicar essas alterações locais.

**Qual o comando habitual para futuros pushes?**

```bash
git add .
git commit -m "Add product card"
git push
```

Usar `git add .` apenas depois de verificar os ficheiros que vão entrar no commit (`git status` ou `git diff --stat`). Se a autenticação voltar a falhar, podemos voltar a indicar temporariamente `credential.username=DanteAtBosch`.

---

## 8. Próximas lições

Ainda por implementar/estudar:

1. **`output()`**: enviar eventos do filho (`ProductCard`) para o pai (`ProductList`), por exemplo um botão “Ver detalhes” ou “Adicionar aos favoritos”.
2. **Signals**: guardar estado reativo com `signal()`, derivar valores com `computed()` e compreender quando usar `effect()`.
3. **Rotas**: navegar entre catálogo e detalhe de um produto.
4. **Formulários**: criar/editar produtos, validação e mensagens de erro.
5. **Filtros e ordenação**: pesquisa por nome, categoria e preço.
6. **HTTP**: substituir dados mockados por uma API.
7. **Testes**: validar serviço, componentes, inputs, outputs e comportamento da interface.
8. **SCSS e interface**: melhorar layout, estados vazios e acessibilidade.

## 9. Sugestão de estrutura para o futuro vídeo

1. **Introdução:** o que vamos construir e porquê começar sem backend.
2. **Setup:** `ng new`, SCSS e `ng serve`.
3. **Modelo e serviço:** `Item`, mock data e `@Injectable`.
4. **DI na prática:** explicar `inject(Product)` enquanto mostramos os produtos no browser.
5. **Templates:** `@for`, `track`, interpolação e `@empty`.
6. **Componentes pai/filho:** `input.required<Item>()` e `[product]="product"`.
7. **Git:** commit, push e autenticação com cuidado num PC de trabalho.
8. **Fecho:** demonstrar o catálogo e anunciar `output()` como próximo tema.

**Dica para a gravação:** em cada etapa, mostrar primeiro o resultado esperado, depois o código, e terminar com uma explicação de 20–30 segundos sobre o conceito novo. Evitar mostrar tokens, contas empresariais ou caminhos internos desnecessários no ecrã.

---

*Documento preparado a partir das lições e dúvidas desta conversa, com pequenas clarificações técnicas para servir de material de estudo e guião de vídeo.*
