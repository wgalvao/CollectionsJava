# Collections Java - Aula Prática

## 📚 Descrição

Este repositório contém exemplos práticos e exercícios sobre **Java Collections Framework**, desenvolvidos para a disciplina de **Programação Orientada a Objetos** do curso de **Tecnólogo em Análise e Desenvolvimento de Sistemas (TADS)** do **ToGraduado** da **Universidade Estadual do Tocantins (UNITINS)**.

## 👨‍🏫 Professor

**Dr. Welington Galvão**  
Universidade Estadual do Tocantins - UNITINS

## 🎯 Objetivos da Aula

- Compreender o conceito e a importância do Java Collections Framework
- Conhecer as principais interfaces e implementações de coleções
- Aprender a escolher a estrutura de dados adequada para cada situação
- Praticar operações comuns com listas, conjuntos e mapas
- Aplicar boas práticas de programação orientada a objetos com coleções

## 📋 Conteúdo Programático

### 1. Introdução ao Collections Framework
- Hierarquia de interfaces
- Principais implementações
- Vantagens do uso de Collections

### 2. List (Listas)
- **ArrayList**: Lista baseada em array dinâmico
- **LinkedList**: Lista duplamente encadeada
- Operações: adicionar, remover, buscar, ordenar

### 3. Set (Conjuntos)
- **HashSet**: Conjunto sem ordem definida
- **LinkedHashSet**: Conjunto com ordem de inserção
- **TreeSet**: Conjunto ordenado
- Características: elementos únicos, operações de conjunto

### 4. Map (Mapas)
- **HashMap**: Mapa baseado em tabela hash
- **LinkedHashMap**: Mapa com ordem de inserção
- **TreeMap**: Mapa ordenado por chave
- Operações: inserir, buscar, remover pares chave-valor

### 5. Iteradores e Streams
- Percorrendo coleções com Iterator
- Uso de forEach e Streams da API Java 8+
- Operações funcionais com coleções

## 🛠️ Tecnologias Utilizadas

- **Java SE**: Versão 11 ou superior
- **IDE**: Eclipse
- **Build Tool**: Projeto Java padrão

## 📂 Estrutura do Projeto

```
CollectionsJava/
├── src/
│   ├── Main.java                          # Classe principal com menu interativo
│   ├── list/                              # Exemplos de List
│   │   ├── ArrayListExemplo.java
│   │   └── LinkedListExemplo.java
│   ├── set/                               # Exemplos de Set
│   │   ├── HashSetExemplo.java
│   │   ├── LinkedHashSetExemplo.java
│   │   └── TreeSetExemplo.java
│   ├── map/                               # Exemplos de Map
│   │   ├── HashMapExemplo.java
│   │   ├── LinkedHashMapExemplo.java
│   │   └── TreeMapExemplo.java
│   ├── iteradores/                        # Exemplos de Iterator e Streams
│   │   ├── IteradorExemplo.java
│   │   └── StreamsExemplo.java
│   └── module-info.java
├── bin/                                   # Classes compiladas
├── README.md                              # Documentação principal
├── GUIA_RAPIDO.md                         # Guia de referência rápida
└── HIERARQUIA_COLLECTIONS.md              # Hierarquia e diagramas
```

## 🚀 Início Rápido

### Para Estudantes

1. **Clone ou baixe** este repositório
2. **Importe no Eclipse**:
   - `File → Import → Existing Projects into Workspace`
   - Selecione a pasta `CollectionsJava`
3. **Execute** a classe `Main.java` e explore os exemplos pelo menu interativo
4. **Consulte** o [GUIA_RAPIDO.md](GUIA_RAPIDO.md) para referência rápida

### Menu Interativo

Ao executar `Main.java`, você verá um menu com todas as opções:

```
╔════════════════════════════════════════════════════════════════════╗
║                        MENU PRINCIPAL                              ║
╠════════════════════════════════════════════════════════════════════╣
║  LIST (Listas)                                                     ║
║    1. ArrayList - Lista baseada em array dinâmico                  ║
║    2. LinkedList - Lista duplamente encadeada                      ║
║                                                                    ║
║  SET (Conjuntos)                                                   ║
║    3. HashSet - Conjunto sem ordem definida                        ║
║    4. LinkedHashSet - Conjunto com ordem de inserção              ║
║    5. TreeSet - Conjunto ordenado                                  ║
║                                                                    ║
║  MAP (Mapas)                                                       ║
║    6. HashMap - Mapa baseado em hash                               ║
║    7. LinkedHashMap - Mapa com ordem de inserção                  ║
║    8. TreeMap - Mapa ordenado por chave                            ║
║                                                                    ║
║  ITERAÇÃO E PROCESSAMENTO                                          ║
║    9. Iterator - Iteradores para percorrer coleções               ║
║   10. Streams - API de Streams (Java 8+)                           ║
║                                                                    ║
║   11. Executar TODOS os exemplos                                   ║
║    0. Sair                                                         ║
╚════════════════════════════════════════════════════════════════════╝
```

### Executando Individualmente

Você também pode executar cada classe de exemplo separadamente:
- `list/ArrayListExemplo.java`
- `list/LinkedListExemplo.java`
- `set/HashSetExemplo.java`
- `set/LinkedHashSetExemplo.java`
- `set/TreeSetExemplo.java`
- `map/HashMapExemplo.java`
- `map/LinkedHashMapExemplo.java`
- `map/TreeMapExemplo.java`
- `iteradores/IteradorExemplo.java`
- `iteradores/StreamsExemplo.java`

### Requisitos

- **JDK 11** ou superior
- **Eclipse IDE** (ou IntelliJ IDEA, VSCode, etc.)
- Conhecimento básico de Java e POO

## 💡 Exemplos Disponíveis

### 📋 LIST (Listas)

#### **ArrayList** - Lista baseada em array dinâmico
- Acesso rápido por índice O(1)
- Inserção/remoção no final O(1)
- Exemplos: gerenciamento de alunos, lista de tarefas

```java
List<String> frutas = new ArrayList<>();
frutas.add("Maçã");
frutas.add("Banana");
frutas.add("Laranja");
System.out.println(frutas.get(0)); // Maçã
```

#### **LinkedList** - Lista duplamente encadeada
- Inserção/remoção rápida nas extremidades
- Pode ser usada como fila (Queue) ou pilha (Stack)
- Exemplos: fila de impressão, histórico de navegação

```java
LinkedList<String> fila = new LinkedList<>();
fila.offer("Cliente 1");
fila.offer("Cliente 2");
String atendido = fila.poll(); // Cliente 1
```

### 🔢 SET (Conjuntos)

#### **HashSet** - Conjunto sem ordem definida
- Não permite duplicatas
- Performance O(1) para operações básicas
- Exemplos: visitantes únicos, remover duplicatas

```java
Set<Integer> numeros = new HashSet<>();
numeros.add(1);
numeros.add(2);
numeros.add(1); // Não adiciona (duplicado)
System.out.println(numeros); // [1, 2]
```

#### **LinkedHashSet** - Conjunto com ordem de inserção
- Mantém ordem de inserção
- Exemplos: histórico de pesquisas, playlist sem repetição

#### **TreeSet** - Conjunto ordenado
- Mantém elementos em ordem natural
- Exemplos: ranking de pontuações, agenda ordenada

### 🗺️ MAP (Mapas)

#### **HashMap** - Mapa baseado em hash
- Pares chave-valor
- Performance O(1) para operações básicas
- Exemplos: cadastro de produtos, contagem de palavras

```java
Map<String, Integer> idades = new HashMap<>();
idades.put("João", 25);
idades.put("Maria", 30);
System.out.println(idades.get("João")); // 25
```

#### **LinkedHashMap** - Mapa com ordem de inserção
- Mantém ordem de inserção
- Exemplos: histórico de comandos, cache LRU

#### **TreeMap** - Mapa ordenado por chave
- Chaves em ordem natural
- Exemplos: classificação por notas, agenda de eventos

### 🔄 ITERAÇÃO E PROCESSAMENTO

#### **Iterator** - Percorrendo coleções
- Remoção segura durante iteração
- ListIterator para navegação bidirecional

```java
Iterator<String> it = lista.iterator();
while (it.hasNext()) {
    String elemento = it.next();
    if (condicao) it.remove(); // Remoção segura
}
```

#### **Streams** (Java 8+) - Programação funcional
- Operações de filtro, mapeamento e redução
- Pipeline de operações
- Exemplos: processamento de notas, análise de vendas

```java
List<Integer> pares = numeros.stream()
    .filter(n -> n % 2 == 0)
    .collect(Collectors.toList());
```

## 📚 Documentação Adicional

Este projeto inclui guias complementares para facilitar o aprendizado:

- 📘 **[GUIA_RAPIDO.md](GUIA_RAPIDO.md)** - Referência rápida com códigos essenciais
  - Quando usar cada Collection
  - Tabela comparativa
  - Sintaxe básica de todas as implementações
  - Operações com Streams
  - Erros comuns e como evitar

- 📊 **[HIERARQUIA_COLLECTIONS.md](HIERARQUIA_COLLECTIONS.md)** - Diagramas e hierarquia
  - Árvore de herança das Collections
  - Fluxograma de decisão
  - Comparação de performance
  - Interfaces vs Classes concretas

## 📖 Referências Externas

- [Java Collections Framework - Oracle Documentation](https://docs.oracle.com/javase/8/docs/technotes/guides/collections/overview.html)
- [Java Stream API](https://docs.oracle.com/javase/8/docs/api/java/util/stream/package-summary.html)
- DEITEL, Paul; DEITEL, Harvey. **Java: Como Programar**. 10ª ed. Pearson, 2016.
- SIERRA, Kathy; BATES, Bert. **Use a Cabeça! Java**. 2ª ed. Alta Books, 2007.
- BLOCH, Joshua. **Effective Java**. 3ª ed. Addison-Wesley, 2018.

## 📝 Conteúdo dos Exemplos

### ✅ Implementado

- [x] **ArrayList**: Operações básicas, sublistas, ordenação, exemplo prático de lista de alunos
- [x] **LinkedList**: Uso como fila (Queue) e pilha (Stack), sistema de impressão, histórico de navegação
- [x] **HashSet**: Elementos únicos, operações de conjunto (união, interseção), visitantes únicos
- [x] **LinkedHashSet**: Ordem de inserção preservada, histórico de pesquisas, playlist
- [x] **TreeSet**: Ordem natural, métodos de navegação, ranking de pontuações, agenda telefônica
- [x] **HashMap**: Pares chave-valor, iteração, contagem de palavras, cadastro de produtos
- [x] **LinkedHashMap**: Ordem de inserção, configurações, cache LRU
- [x] **TreeMap**: Ordem natural por chave, navegação, classificação de alunos, agenda de eventos
- [x] **Iterator**: Iteração segura, remoção durante percurso, ListIterator bidirecional
- [x] **Streams**: Filter, map, reduce, collect, operações funcionais, análise de dados

### 📚 Atividades Práticas Sugeridas

1. Criar um sistema de gerenciamento de biblioteca usando Map e List
2. Implementar um sistema de notas que calcule médias usando Streams
3. Desenvolver um controle de estoque com diferentes Collections
4. Criar um sistema de votação que elimine duplicatas com Set
5. Implementar um histórico de transações ordenado com TreeMap

## 🤝 Contribuindo

Este é um projeto educacional. Sugestões e melhorias são bem-vindas! 

## 📧 Contato

Para dúvidas sobre o conteúdo da disciplina, entre em contato através dos canais oficiais da UNITINS ou durante os horários de atendimento.

## 📄 Licença

Este material foi desenvolvido para fins educacionais no âmbito da Universidade Estadual do Tocantins.

---

**Universidade Estadual do Tocantins - UNITINS**  
**ToGraduado - Tecnólogo em Análise e Desenvolvimento de Sistemas**  
*Desenvolvendo conhecimento, transformando realidades* 🚀

