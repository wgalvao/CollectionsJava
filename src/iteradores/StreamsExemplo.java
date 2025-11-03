package iteradores;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Demonstração prática de Streams (Java 8+)
 * Streams fornecem uma API funcional para processar coleções
 * Características:
 * - Programação funcional
 * - Operações encadeadas (pipeline)
 * - Lazy evaluation (avaliação preguiçosa)
 * - Operações intermediárias e terminais
 * 
 * @author Prof. Dr. Welington Galvão
 * @course TADS - Programação Orientada a Objetos - UNITINS
 */
public class StreamsExemplo {
    
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DE STREAMS (JAVA 8+) ===\n");
        
        // 1. Criando Streams
        System.out.println("1. Criando Streams:");
        
        // De uma lista
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);
        Stream<Integer> stream1 = numeros.stream();
        System.out.println("   Stream de List: " + numeros);
        
        // De um array
        String[] nomes = {"Ana", "Bruno", "Carlos"};
        Stream<String> stream2 = Arrays.stream(nomes);
        System.out.println("   Stream de Array: " + Arrays.toString(nomes));
        
        // Com Stream.of()
        Stream<String> stream3 = Stream.of("Java", "Python", "C++");
        System.out.println("   Stream.of(): Java, Python, C++");
        
        // 2. Operações básicas com filter
        System.out.println("\n2. Filter - Filtrando elementos:");
        List<Integer> valores = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        System.out.println("   Números originais: " + valores);
        System.out.println("   Números pares:");
        valores.stream()
               .filter(n -> n % 2 == 0)
               .forEach(n -> System.out.print("   " + n + " "));
        
        System.out.println("\n\n   Números maiores que 5:");
        valores.stream()
               .filter(n -> n > 5)
               .forEach(n -> System.out.print("   " + n + " "));
        
        // 3. Map - Transformando elementos
        System.out.println("\n\n3. Map - Transformando elementos:");
        List<String> palavras = Arrays.asList("java", "python", "javascript");
        
        System.out.println("   Palavras originais: " + palavras);
        System.out.println("   Em MAIÚSCULAS:");
        palavras.stream()
                .map(String::toUpperCase)
                .forEach(p -> System.out.println("     - " + p));
        
        System.out.println("\n   Comprimento das palavras:");
        palavras.stream()
                .map(String::length)
                .forEach(len -> System.out.print("   " + len + " "));
        
        // 4. Collect - Coletando resultados
        System.out.println("\n\n4. Collect - Coletando em novas coleções:");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Para List
        List<Integer> pares = nums.stream()
                                  .filter(n -> n % 2 == 0)
                                  .collect(Collectors.toList());
        System.out.println("   Números pares em List: " + pares);
        
        // Para Set
        Set<Integer> impares = nums.stream()
                                   .filter(n -> n % 2 != 0)
                                   .collect(Collectors.toSet());
        System.out.println("   Números ímpares em Set: " + impares);
        
        // 5. Sorted - Ordenação
        System.out.println("\n5. Sorted - Ordenando elementos:");
        List<String> nomesList = Arrays.asList("Zara", "Ana", "Carlos", "Bruno");
        
        System.out.println("   Lista original: " + nomesList);
        System.out.print("   Ordenado: ");
        nomesList.stream()
                 .sorted()
                 .forEach(n -> System.out.print(n + " "));
        
        System.out.print("\n   Ordenado (reverso): ");
        nomesList.stream()
                 .sorted(Comparator.reverseOrder())
                 .forEach(n -> System.out.print(n + " "));
        
        // 6. Distinct - Removendo duplicatas
        System.out.println("\n\n6. Distinct - Removendo duplicatas:");
        List<Integer> comDuplicatas = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 4, 5);
        
        System.out.println("   Com duplicatas: " + comDuplicatas);
        List<Integer> unicos = comDuplicatas.stream()
                                            .distinct()
                                            .collect(Collectors.toList());
        System.out.println("   Únicos: " + unicos);
        
        // 7. Limit e Skip
        System.out.println("\n7. Limit e Skip:");
        List<Integer> sequencia = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        System.out.println("   Sequência: " + sequencia);
        System.out.print("   Primeiros 5 (limit): ");
        sequencia.stream()
                 .limit(5)
                 .forEach(n -> System.out.print(n + " "));
        
        System.out.print("\n   Pulando os 3 primeiros (skip): ");
        sequencia.stream()
                 .skip(3)
                 .forEach(n -> System.out.print(n + " "));
        
        // 8. Operações de redução
        System.out.println("\n\n8. Operações de redução:");
        List<Integer> numList = Arrays.asList(1, 2, 3, 4, 5);
        
        System.out.println("   Lista: " + numList);
        
        int soma = numList.stream()
                          .reduce(0, Integer::sum);
        System.out.println("   Soma (reduce): " + soma);
        
        int produto = numList.stream()
                             .reduce(1, (a, b) -> a * b);
        System.out.println("   Produto (reduce): " + produto);
        
        Optional<Integer> max = numList.stream()
                                       .max(Integer::compareTo);
        System.out.println("   Máximo: " + max.orElse(0));
        
        Optional<Integer> min = numList.stream()
                                       .min(Integer::compareTo);
        System.out.println("   Mínimo: " + min.orElse(0));
        
        // 9. Count
        System.out.println("\n9. Count - Contando elementos:");
        List<String> frutas = Arrays.asList("Maçã", "Banana", "Morango", "Manga", "Melancia");
        
        long count = frutas.stream()
                           .filter(f -> f.startsWith("M"))
                           .count();
        System.out.println("   Frutas que começam com 'M': " + count);
        
        // 10. anyMatch, allMatch, noneMatch
        System.out.println("\n10. Verificações com Match:");
        List<Integer> idades = Arrays.asList(18, 25, 32, 19, 45);
        
        System.out.println("   Idades: " + idades);
        boolean temMaior30 = idades.stream().anyMatch(i -> i > 30);
        System.out.println("   Algum maior que 30? " + temMaior30);
        
        boolean todosMaiores = idades.stream().allMatch(i -> i >= 18);
        System.out.println("   Todos maiores ou iguais a 18? " + todosMaiores);
        
        boolean nenhumMenor = idades.stream().noneMatch(i -> i < 18);
        System.out.println("   Nenhum menor que 18? " + nenhumMenor);
        
        // 11. Exemplo prático: Processamento de notas
        exemploProcessamentoNotas();
        
        // 12. Exemplo prático: Análise de vendas
        exemploAnaliseVendas();
        
        // 13. Exemplo prático: Manipulação de strings
        exemploManipulacaoStrings();
    }
    
    /**
     * Exemplo prático: Processamento de notas de alunos
     */
    private static void exemploProcessamentoNotas() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: PROCESSAMENTO DE NOTAS ===\n");
        
        Map<String, Double> notas = new HashMap<>();
        notas.put("João", 8.5);
        notas.put("Maria", 9.2);
        notas.put("Pedro", 6.8);
        notas.put("Ana", 9.8);
        notas.put("Carlos", 5.5);
        notas.put("Fernanda", 7.5);
        
        System.out.println("Notas dos alunos:");
        notas.forEach((nome, nota) -> 
            System.out.println("  " + nome + ": " + nota)
        );
        
        // Alunos aprovados (nota >= 7.0)
        System.out.println("\n✓ Alunos APROVADOS (nota >= 7.0):");
        List<String> aprovados = notas.entrySet().stream()
            .filter(e -> e.getValue() >= 7.0)
            .map(Map.Entry::getKey)
            .sorted()
            .collect(Collectors.toList());
        aprovados.forEach(nome -> 
            System.out.println("  - " + nome + " (" + notas.get(nome) + ")")
        );
        
        // Alunos reprovados (nota < 7.0)
        System.out.println("\n✗ Alunos REPROVADOS (nota < 7.0):");
        notas.entrySet().stream()
            .filter(e -> e.getValue() < 7.0)
            .sorted(Map.Entry.comparingByValue())
            .forEach(e -> 
                System.out.println("  - " + e.getKey() + " (" + e.getValue() + ")")
            );
        
        // Estatísticas
        System.out.println("\nEstatísticas:");
        double media = notas.values().stream()
            .mapToDouble(Double::doubleValue)
            .average()
            .orElse(0.0);
        System.out.println("  Média da turma: " + String.format("%.2f", media));
        
        double maiorNota = notas.values().stream()
            .mapToDouble(Double::doubleValue)
            .max()
            .orElse(0.0);
        System.out.println("  Maior nota: " + maiorNota);
        
        double menorNota = notas.values().stream()
            .mapToDouble(Double::doubleValue)
            .min()
            .orElse(0.0);
        System.out.println("  Menor nota: " + menorNota);
        
        long totalAprovados = notas.values().stream()
            .filter(nota -> nota >= 7.0)
            .count();
        System.out.println("  Total de aprovados: " + totalAprovados);
    }
    
    /**
     * Exemplo prático: Análise de vendas
     */
    private static void exemploAnaliseVendas() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: ANÁLISE DE VENDAS ===\n");
        
        List<Double> vendas = Arrays.asList(
            150.50, 320.00, 180.75, 420.00, 95.50, 
            550.00, 200.00, 380.25, 125.00, 490.00
        );
        
        System.out.println("Vendas do mês:");
        vendas.forEach(v -> System.out.print("R$ " + String.format("%.2f", v) + " | "));
        
        // Total de vendas
        double total = vendas.stream()
            .mapToDouble(Double::doubleValue)
            .sum();
        System.out.println("\n\nTotal de vendas: R$ " + String.format("%.2f", total));
        
        // Média de vendas
        double media = vendas.stream()
            .mapToDouble(Double::doubleValue)
            .average()
            .orElse(0.0);
        System.out.println("Média de vendas: R$ " + String.format("%.2f", media));
        
        // Vendas acima da média
        System.out.println("\nVendas ACIMA da média:");
        vendas.stream()
            .filter(v -> v > media)
            .sorted(Comparator.reverseOrder())
            .forEach(v -> System.out.println("  R$ " + String.format("%.2f", v)));
        
        // Maior venda
        double maiorVenda = vendas.stream()
            .mapToDouble(Double::doubleValue)
            .max()
            .orElse(0.0);
        System.out.println("\nMaior venda: R$ " + String.format("%.2f", maiorVenda));
        
        // Vendas acima de R$ 300
        long vendasAltas = vendas.stream()
            .filter(v -> v >= 300.0)
            .count();
        System.out.println("Vendas acima de R$ 300,00: " + vendasAltas);
        
        // Top 3 vendas
        System.out.println("\nTop 3 vendas:");
        vendas.stream()
            .sorted(Comparator.reverseOrder())
            .limit(3)
            .forEach(v -> System.out.println("  🏆 R$ " + String.format("%.2f", v)));
    }
    
    /**
     * Exemplo prático: Manipulação de strings
     */
    private static void exemploManipulacaoStrings() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: MANIPULAÇÃO DE STRINGS ===\n");
        
        List<String> tecnologias = Arrays.asList(
            "Java", "Python", "JavaScript", "C++", "Ruby", 
            "Go", "Rust", "TypeScript", "Kotlin", "Swift"
        );
        
        System.out.println("Tecnologias: " + tecnologias);
        
        // Filtrar tecnologias com mais de 4 letras
        System.out.println("\nTecnologias com mais de 4 letras:");
        tecnologias.stream()
            .filter(t -> t.length() > 4)
            .sorted()
            .forEach(t -> System.out.println("  - " + t + " (" + t.length() + " letras)"));
        
        // Converter para maiúsculas e juntar com vírgula
        String listaMaiuscula = tecnologias.stream()
            .map(String::toUpperCase)
            .collect(Collectors.joining(", "));
        System.out.println("\nEm maiúsculas: " + listaMaiuscula);
        
        // Tecnologias que contêm "Script"
        System.out.println("\nTecnologias que contêm 'Script':");
        tecnologias.stream()
            .filter(t -> t.contains("Script"))
            .forEach(t -> System.out.println("  ✓ " + t));
        
        // Agrupar por primeira letra
        Map<Character, List<String>> agrupadas = tecnologias.stream()
            .collect(Collectors.groupingBy(t -> t.charAt(0)));
        
        System.out.println("\nAgrupadas por primeira letra:");
        agrupadas.forEach((letra, lista) -> 
            System.out.println("  [" + letra + "]: " + lista)
        );
        
        // Estatísticas de comprimento
        IntSummaryStatistics stats = tecnologias.stream()
            .mapToInt(String::length)
            .summaryStatistics();
        
        System.out.println("\nEstatísticas de comprimento:");
        System.out.println("  Menor: " + stats.getMin() + " letras");
        System.out.println("  Maior: " + stats.getMax() + " letras");
        System.out.println("  Média: " + String.format("%.1f", stats.getAverage()) + " letras");
    }
}

