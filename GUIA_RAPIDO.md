# Guia Rápido - Java Collections Framework

> **Prof. Dr. Welington Galvão** | TADS - POO | UNITINS - ToGraduado

## 📊 Quando Usar Cada Collection?

### Precisa de uma LISTA ordenada por índice?
- ✅ **ArrayList** - Se você vai acessar muito por índice
- ✅ **LinkedList** - Se você vai inserir/remover muito nas extremidades

### Precisa de elementos ÚNICOS (sem duplicatas)?
- ✅ **HashSet** - Se a ordem não importa (mais rápido)
- ✅ **LinkedHashSet** - Se precisa manter ordem de inserção
- ✅ **TreeSet** - Se precisa manter ordem natural (alfabética/numérica)

### Precisa de pares CHAVE-VALOR?
- ✅ **HashMap** - Se a ordem não importa (mais rápido)
- ✅ **LinkedHashMap** - Se precisa manter ordem de inserção
- ✅ **TreeMap** - Se precisa manter chaves ordenadas

---

## 🔍 Comparação Rápida

| Collection | Ordenação | Duplicatas | Performance | Uso Principal |
|-----------|-----------|------------|-------------|---------------|
| **ArrayList** | Por índice | ✓ Permite | Get: O(1) | Listas com acesso por índice |
| **LinkedList** | Por índice | ✓ Permite | Insert/Remove: O(1) | Filas, pilhas |
| **HashSet** | Sem ordem | ✗ Não permite | O(1) | Elementos únicos |
| **LinkedHashSet** | Inserção | ✗ Não permite | O(1) | Únicos + ordem inserção |
| **TreeSet** | Natural | ✗ Não permite | O(log n) | Únicos + ordenados |
| **HashMap** | Sem ordem | ✗ Chaves únicas | O(1) | Pares chave-valor |
| **LinkedHashMap** | Inserção | ✗ Chaves únicas | O(1) | Pares + ordem inserção |
| **TreeMap** | Natural | ✗ Chaves únicas | O(log n) | Pares + chaves ordenadas |

---

## 💻 Código Básico de Cada Collection

### ArrayList
```java
List<String> lista = new ArrayList<>();
lista.add("Elemento");           // Adiciona no final
lista.add(0, "Primeiro");        // Adiciona na posição
lista.get(0);                    // Acessa por índice
lista.remove(0);                 // Remove por índice
lista.size();                    // Tamanho
lista.contains("Elemento");      // Verifica existência
lista.clear();                   // Limpa tudo
```

### LinkedList
```java
LinkedList<String> lista = new LinkedList<>();
lista.add("Elemento");           // Adiciona no final
lista.addFirst("Primeiro");      // Adiciona no início
lista.addLast("Último");         // Adiciona no final
lista.getFirst();                // Pega primeiro
lista.getLast();                 // Pega último
lista.removeFirst();             // Remove primeiro
lista.removeLast();              // Remove último

// Como Fila (Queue)
lista.offer("Elemento");         // Adiciona na fila
lista.poll();                    // Remove e retorna

// Como Pilha (Stack)
lista.push("Elemento");          // Empilha
lista.pop();                     // Desempilha
```

### HashSet
```java
Set<String> set = new HashSet<>();
set.add("Elemento");             // Adiciona (false se já existe)
set.remove("Elemento");          // Remove
set.contains("Elemento");        // Verifica existência
set.size();                      // Tamanho
set.isEmpty();                   // Verifica se vazio
set.clear();                     // Limpa tudo

// Operações de Conjunto
set1.addAll(set2);               // União
set1.retainAll(set2);            // Interseção
set1.removeAll(set2);            // Diferença
```

### HashMap
```java
Map<String, Integer> map = new HashMap<>();
map.put("chave", 100);           // Adiciona/atualiza
map.get("chave");                // Obtém valor
map.getOrDefault("chave", 0);    // Obtém ou padrão
map.remove("chave");             // Remove
map.containsKey("chave");        // Verifica chave
map.containsValue(100);          // Verifica valor
map.size();                      // Tamanho
map.isEmpty();                   // Verifica se vazio
map.clear();                     // Limpa tudo

// Iteração
map.keySet();                    // Conjunto de chaves
map.values();                    // Coleção de valores
map.entrySet();                  // Conjunto de pares
```

### TreeSet
```java
TreeSet<Integer> set = new TreeSet<>();
set.add(5);
set.add(1);
set.add(3);                      // Mantém ordenado: [1, 3, 5]

set.first();                     // Menor elemento
set.last();                      // Maior elemento
set.lower(3);                    // Maior elemento < 3
set.higher(3);                   // Menor elemento > 3
set.headSet(3);                  // Elementos < 3
set.tailSet(3);                  // Elementos >= 3
set.subSet(1, 5);                // Elementos entre 1 e 5
```

### TreeMap
```java
TreeMap<String, Integer> map = new TreeMap<>();
map.put("C", 3);
map.put("A", 1);
map.put("B", 2);                 // Mantém chaves ordenadas

map.firstKey();                  // Menor chave
map.lastKey();                   // Maior chave
map.firstEntry();                // Primeiro par
map.lastEntry();                 // Último par
map.lowerKey("B");               // Maior chave < "B"
map.higherKey("B");              // Menor chave > "B"
map.headMap("C");                // Pares com chave < "C"
map.tailMap("B");                // Pares com chave >= "B"
map.subMap("A", "C");            // Pares entre "A" e "C"
```

---

## 🔄 Iteração sobre Collections

### For-each (mais simples)
```java
for (String elemento : colecao) {
    System.out.println(elemento);
}
```

### Iterator (permite remoção segura)
```java
Iterator<String> it = colecao.iterator();
while (it.hasNext()) {
    String elemento = it.next();
    if (condicao) {
        it.remove(); // Remove com segurança
    }
}
```

### forEach Java 8+ (mais moderno)
```java
colecao.forEach(elemento -> System.out.println(elemento));
```

### Iteração em Map
```java
// Por chaves
for (String chave : map.keySet()) {
    System.out.println(chave);
}

// Por valores
for (Integer valor : map.values()) {
    System.out.println(valor);
}

// Por pares chave-valor
for (Map.Entry<String, Integer> entry : map.entrySet()) {
    System.out.println(entry.getKey() + " -> " + entry.getValue());
}

// forEach (Java 8+)
map.forEach((chave, valor) -> System.out.println(chave + " -> " + valor));
```

---

## 🌊 Streams - Operações Comuns

### Operações Básicas
```java
// Filtrar
lista.stream()
    .filter(elemento -> elemento.length() > 5)
    .collect(Collectors.toList());

// Mapear/Transformar
lista.stream()
    .map(String::toUpperCase)
    .collect(Collectors.toList());

// Ordenar
lista.stream()
    .sorted()
    .collect(Collectors.toList());

// Limitar
lista.stream()
    .limit(5)
    .collect(Collectors.toList());

// Pular
lista.stream()
    .skip(3)
    .collect(Collectors.toList());

// Remover duplicatas
lista.stream()
    .distinct()
    .collect(Collectors.toList());
```

### Operações de Agregação
```java
// Somar
int soma = numeros.stream()
    .mapToInt(Integer::intValue)
    .sum();

// Média
double media = numeros.stream()
    .mapToInt(Integer::intValue)
    .average()
    .orElse(0.0);

// Máximo
int max = numeros.stream()
    .max(Integer::compareTo)
    .orElse(0);

// Mínimo
int min = numeros.stream()
    .min(Integer::compareTo)
    .orElse(0);

// Contar
long count = lista.stream()
    .filter(elemento -> elemento.startsWith("A"))
    .count();

// Reduzir (reduce)
int produto = numeros.stream()
    .reduce(1, (a, b) -> a * b);
```

### Operações de Verificação
```java
// Algum elemento satisfaz a condição?
boolean algum = lista.stream()
    .anyMatch(elemento -> elemento.length() > 5);

// Todos os elementos satisfazem?
boolean todos = lista.stream()
    .allMatch(elemento -> elemento.length() > 0);

// Nenhum elemento satisfaz?
boolean nenhum = lista.stream()
    .noneMatch(elemento -> elemento.isEmpty());
```

---

## ⚠️ Erros Comuns e Como Evitar

### ❌ ERRO: Modificar collection durante iteração
```java
// ERRADO - Lança ConcurrentModificationException
for (String elemento : lista) {
    if (condicao) {
        lista.remove(elemento); // ❌ ERRO!
    }
}

// CORRETO - Usar Iterator
Iterator<String> it = lista.iterator();
while (it.hasNext()) {
    String elemento = it.next();
    if (condicao) {
        it.remove(); // ✅ CORRETO
    }
}
```

### ❌ ERRO: Usar null como chave em TreeMap/TreeSet
```java
TreeMap<String, Integer> map = new TreeMap<>();
map.put(null, 1); // ❌ NullPointerException!

HashMap<String, Integer> map2 = new HashMap<>();
map2.put(null, 1); // ✅ OK (HashMap permite)
```

### ❌ ERRO: Modificar objetos usados como chave
```java
List<String> chave = new ArrayList<>();
chave.add("A");
map.put(chave, "valor");
chave.add("B"); // ❌ Não faça isso! Hash mudou!
// Agora você não consegue mais achar o valor no map
```

---

## 🎯 Dicas de Performance

1. **ArrayList vs LinkedList**
   - Use ArrayList para a maioria dos casos
   - Use LinkedList só se fizer muitas inserções/remoções no início

2. **HashSet/HashMap são mais rápidos**
   - Use quando a ordem não importar
   - O(1) vs O(log n) do TreeSet/TreeMap

3. **Defina capacidade inicial se souber o tamanho**
   ```java
   List<String> lista = new ArrayList<>(1000); // Evita redimensionamentos
   ```

4. **Use Streams com cuidado**
   - Para pequenas coleções, loops tradicionais podem ser mais rápidos
   - Streams são ótimos para operações complexas e legibilidade

---

## 📚 Materiais de Estudo

### Na Ordem Recomendada:
1. Execute `Main.java` e explore cada exemplo
2. Leia os comentários nos códigos de exemplo
3. Modifique os exemplos e observe os resultados
4. Faça os exercícios práticos sugeridos
5. Consulte a documentação oficial da Oracle

### Documentação Oficial:
- [Java Collections Tutorial](https://docs.oracle.com/javase/tutorial/collections/)
- [Java Stream API](https://docs.oracle.com/javase/8/docs/api/java/util/stream/package-summary.html)

---

**💡 Dica Final:** A melhor forma de aprender Collections é **praticando**! Execute os exemplos, modifique o código, quebre as coisas, conserte e aprenda com os erros. 🚀

---

*Guia desenvolvido por Prof. Dr. Welington Galvão*  
*UNITINS - ToGraduado - TADS - Programação Orientada a Objetos*

