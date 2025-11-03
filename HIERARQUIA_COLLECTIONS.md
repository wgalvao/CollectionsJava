# Hierarquia do Java Collections Framework

> **Prof. Dr. Welington Galvão** | TADS - POO | UNITINS - ToGraduado

## 📊 Visão Geral da Hierarquia

```
                        Iterable<E>
                            |
                      Collection<E>
                            |
        +-------------------+-------------------+
        |                                       |
      List<E>                                 Set<E>
        |                                       |
        |                          +------------+------------+
        |                          |                         |
   +----+----+              SortedSet<E>              (interface)
   |         |                    |
ArrayList  LinkedList          TreeSet          +------+-------+
                                               |              |
                                           HashSet      LinkedHashSet


                           Map<K,V>
                              |
              +---------------+---------------+
              |                               |
          SortedMap<K,V>                  (interface)
              |                               |
          TreeMap                    +--------+--------+
                                    |                  |
                                 HashMap         LinkedHashMap
```

---

## 📋 Collection Interface (Superinterface)

### Collection<E>
**Interface base para todas as coleções (exceto Map)**

Métodos principais:
- `boolean add(E e)` - Adiciona elemento
- `boolean remove(Object o)` - Remove elemento
- `boolean contains(Object o)` - Verifica existência
- `int size()` - Retorna tamanho
- `boolean isEmpty()` - Verifica se vazio
- `void clear()` - Remove todos elementos
- `Iterator<E> iterator()` - Retorna iterador

---

## 📝 List Interface

### List<E> extends Collection<E>
**Coleção ordenada por índice, permite duplicatas**

Métodos adicionais:
- `E get(int index)` - Acessa por índice
- `E set(int index, E element)` - Substitui elemento
- `void add(int index, E element)` - Adiciona em posição
- `E remove(int index)` - Remove por índice
- `int indexOf(Object o)` - Retorna índice
- `List<E> subList(int from, int to)` - Sublista

### Implementações:

#### 1. ArrayList<E>
```
┌─────────────────────────────────────┐
│          ArrayList                  │
├─────────────────────────────────────┤
│ • Baseado em array dinâmico         │
│ • Acesso rápido por índice: O(1)   │
│ • Inserção/remoção no meio: O(n)   │
│ • Redimensiona automaticamente      │
│ • Melhor para leitura               │
└─────────────────────────────────────┘
```

**Quando usar:**
- ✅ Acesso frequente por índice
- ✅ Mais leituras do que escritas
- ✅ Adição/remoção no final
- ❌ Muitas inserções/remoções no início

#### 2. LinkedList<E>
```
┌─────────────────────────────────────┐
│         LinkedList                  │
├─────────────────────────────────────┤
│ • Lista duplamente encadeada        │
│ • Acesso por índice: O(n)           │
│ • Inserção/remoção: O(1)            │
│ • Implementa Queue e Deque          │
│ • Melhor para modificações          │
└─────────────────────────────────────┘
```

**Quando usar:**
- ✅ Muitas inserções/remoções
- ✅ Uso como fila (Queue)
- ✅ Uso como pilha (Stack)
- ❌ Acesso frequente por índice

---

## 🔢 Set Interface

### Set<E> extends Collection<E>
**Coleção que não permite elementos duplicados**

Característica principal:
- ❌ **NÃO permite duplicatas**
- `add()` retorna false se elemento já existe

### Implementações:

#### 1. HashSet<E>
```
┌─────────────────────────────────────┐
│           HashSet                   │
├─────────────────────────────────────┤
│ • Baseado em tabela hash            │
│ • Sem ordem garantida               │
│ • Performance: O(1)                 │
│ • Permite 1 null                    │
│ • Mais rápido                       │
└─────────────────────────────────────┘
```

**Quando usar:**
- ✅ Elementos únicos
- ✅ Ordem não importa
- ✅ Performance é prioridade
- ❌ Precisa de ordem

#### 2. LinkedHashSet<E>
```
┌─────────────────────────────────────┐
│       LinkedHashSet                 │
├─────────────────────────────────────┤
│ • HashSet + LinkedList              │
│ • Mantém ordem de inserção          │
│ • Performance: O(1)                 │
│ • Um pouco mais lento que HashSet   │
│ • Previsível na iteração            │
└─────────────────────────────────────┘
```

**Quando usar:**
- ✅ Elementos únicos
- ✅ Ordem de inserção importa
- ✅ Iteração previsível
- ❌ Não precisa de ordem

#### 3. TreeSet<E>
```
┌─────────────────────────────────────┐
│           TreeSet                   │
├─────────────────────────────────────┤
│ • Baseado em árvore Red-Black       │
│ • Mantém ordem natural              │
│ • Performance: O(log n)             │
│ • Não permite null                  │
│ • Elementos comparáveis             │
└─────────────────────────────────────┘
```

**Quando usar:**
- ✅ Elementos únicos
- ✅ Precisa de ordenação
- ✅ Operações de navegação
- ❌ Performance crítica

---

## 🗺️ Map Interface

### Map<K,V> (não extende Collection)
**Coleção de pares chave-valor**

Métodos principais:
- `V put(K key, V value)` - Adiciona/atualiza
- `V get(Object key)` - Obtém valor
- `V remove(Object key)` - Remove par
- `boolean containsKey(Object key)` - Verifica chave
- `boolean containsValue(Object value)` - Verifica valor
- `Set<K> keySet()` - Conjunto de chaves
- `Collection<V> values()` - Coleção de valores
- `Set<Map.Entry<K,V>> entrySet()` - Conjunto de pares

### Implementações:

#### 1. HashMap<K,V>
```
┌─────────────────────────────────────┐
│           HashMap                   │
├─────────────────────────────────────┤
│ • Baseado em tabela hash            │
│ • Sem ordem garantida               │
│ • Performance: O(1)                 │
│ • Permite 1 chave null              │
│ • Permite valores null              │
│ • Mais rápido                       │
└─────────────────────────────────────┘
```

**Quando usar:**
- ✅ Pares chave-valor
- ✅ Ordem não importa
- ✅ Performance é prioridade
- ❌ Precisa de ordem

#### 2. LinkedHashMap<K,V>
```
┌─────────────────────────────────────┐
│       LinkedHashMap                 │
├─────────────────────────────────────┤
│ • HashMap + LinkedList              │
│ • Mantém ordem de inserção          │
│ • Performance: O(1)                 │
│ • Pode implementar cache LRU        │
│ • Previsível na iteração            │
└─────────────────────────────────────┘
```

**Quando usar:**
- ✅ Pares chave-valor
- ✅ Ordem de inserção importa
- ✅ Cache LRU
- ❌ Não precisa de ordem

#### 3. TreeMap<K,V>
```
┌─────────────────────────────────────┐
│           TreeMap                   │
├─────────────────────────────────────┤
│ • Baseado em árvore Red-Black       │
│ • Chaves em ordem natural           │
│ • Performance: O(log n)             │
│ • Não permite chave null            │
│ • Chaves comparáveis                │
└─────────────────────────────────────┘
```

**Quando usar:**
- ✅ Pares chave-valor
- ✅ Chaves ordenadas
- ✅ Operações de navegação
- ❌ Performance crítica

---

## 🔄 Queue e Deque

### Queue<E> extends Collection<E>
**Fila (FIFO - First In, First Out)**

Métodos principais:
- `boolean offer(E e)` - Adiciona ao final
- `E poll()` - Remove e retorna do início
- `E peek()` - Consulta o início sem remover

### Deque<E> extends Queue<E>
**Fila dupla (pode adicionar/remover de ambos os lados)**

Implementação principal: **LinkedList<E>**

```
┌─────────────────────────────────────┐
│    LinkedList como Queue/Deque      │
├─────────────────────────────────────┤
│ Queue (Fila):                       │
│   offer() - adiciona no final       │
│   poll()  - remove do início        │
│                                     │
│ Deque (Pilha):                      │
│   push() - adiciona no início       │
│   pop()  - remove do início         │
└─────────────────────────────────────┘
```

---

## 📊 Tabela Comparativa

| Estrutura | Ordenação | Duplicatas | Null | Performance | Uso Principal |
|-----------|-----------|------------|------|-------------|---------------|
| **ArrayList** | Índice | ✅ Sim | ✅ Sim | Get: O(1) | Lista com acesso rápido |
| **LinkedList** | Índice | ✅ Sim | ✅ Sim | Insert: O(1) | Fila, pilha |
| **HashSet** | Não | ❌ Não | ✅ 1 null | O(1) | Elementos únicos |
| **LinkedHashSet** | Inserção | ❌ Não | ✅ 1 null | O(1) | Únicos + ordem |
| **TreeSet** | Natural | ❌ Não | ❌ Não | O(log n) | Únicos + ordenados |
| **HashMap** | Não | Valores sim | ✅ Sim | O(1) | Chave-valor rápido |
| **LinkedHashMap** | Inserção | Valores sim | ✅ Sim | O(1) | Chave-valor + ordem |
| **TreeMap** | Chaves | Valores sim | ❌ Não | O(log n) | Chave-valor ordenado |

---

## 🎯 Fluxograma de Decisão

```
Precisa de pares chave-valor?
│
├─ SIM → MAP
│   │
│   ├─ Precisa de ordem nas chaves?
│   │   ├─ Ordem natural → TreeMap
│   │   └─ Ordem de inserção → LinkedHashMap
│   │
│   └─ Ordem não importa → HashMap
│
└─ NÃO → Precisa de elementos únicos?
    │
    ├─ SIM → SET
    │   │
    │   ├─ Precisa de ordem?
    │   │   ├─ Ordem natural → TreeSet
    │   │   └─ Ordem de inserção → LinkedHashSet
    │   │
    │   └─ Ordem não importa → HashSet
    │
    └─ NÃO → LIST
        │
        ├─ Muitas inserções/remoções no início? → LinkedList
        │
        └─ Acesso por índice frequente? → ArrayList
```

---

## 🔍 Interfaces vs Classes Concretas

### Interfaces (contratos)
- `Collection<E>`
- `List<E>`
- `Set<E>`
- `Map<K,V>`
- `Queue<E>`
- `Deque<E>`

### Classes Concretas (implementações)
- `ArrayList<E>`
- `LinkedList<E>`
- `HashSet<E>`
- `LinkedHashSet<E>`
- `TreeSet<E>`
- `HashMap<K,V>`
- `LinkedHashMap<K,V>`
- `TreeMap<K,V>`

### Boa Prática
```java
// ✅ BOM: Programe para interface
List<String> lista = new ArrayList<>();
Set<Integer> set = new HashSet<>();
Map<String, Integer> map = new HashMap<>();

// ❌ EVITE: Programar para implementação (perde flexibilidade)
ArrayList<String> lista = new ArrayList<>();
HashSet<Integer> set = new HashSet<>();
HashMap<String, Integer> map = new HashMap<>();
```

---

## 📚 Resumo das Características

### Por Performance
1. **O(1)** - Constante (mais rápido)
   - HashMap, HashSet, LinkedHashMap, LinkedHashSet
   - ArrayList (get/set por índice)

2. **O(log n)** - Logarítmica
   - TreeMap, TreeSet

3. **O(n)** - Linear
   - LinkedList (get por índice)
   - Busca linear em List

### Por Uso de Memória
1. **Mais eficiente**: ArrayList, HashSet, HashMap
2. **Intermediário**: LinkedHashSet, LinkedHashMap
3. **Mais memória**: LinkedList, TreeSet, TreeMap

---

*Diagrama desenvolvido por Prof. Dr. Welington Galvão*  
*UNITINS - ToGraduado - TADS - Programação Orientada a Objetos*

