package map;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/**
 * Demonstração prática de TreeMap
 * TreeMap é uma implementação de Map baseada em árvore Red-Black
 * Características:
 * - Armazena pares chave-valor
 * - Mantém as chaves em ORDEM NATURAL (ou com Comparator)
 * - Performance O(log n) para operações básicas
 * - Chaves devem ser comparáveis
 * - Não permite chave null (mas permite valores null)
 * 
 * @author Prof. Dr. Welington Galvão
 * @course TADS - Programação Orientada a Objetos - UNITINS
 */
public class TreeMapExemplo {
    
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DE TREEMAP ===\n");
        
        // 1. Criando um TreeMap
        Map<String, Integer> notas = new TreeMap<>();
        System.out.println("1. TreeMap criado: " + notas);
        
        // 2. Adicionando elementos em ordem aleatória
        System.out.println("\n2. Adicionando notas (nome -> nota):");
        System.out.println("   Ordem de inserção: Zara, Ana, Carlos, Bruno");
        
        notas.put("Zara", 85);
        notas.put("Ana", 95);
        notas.put("Carlos", 78);
        notas.put("Bruno", 92);
        
        System.out.println("\n   TreeMap (automaticamente ordenado por chave):");
        notas.forEach((nome, nota) -> 
            System.out.println("     " + nome + " -> " + nota)
        );
        System.out.println("\n   ✓ Nomes ordenados alfabeticamente!");
        
        // 3. TreeMap com chaves numéricas
        System.out.println("\n3. TreeMap com chaves numéricas:");
        Map<Integer, String> meses = new TreeMap<>();
        
        System.out.println("   Inserindo: 12, 1, 6, 3, 9");
        meses.put(12, "Dezembro");
        meses.put(1, "Janeiro");
        meses.put(6, "Junho");
        meses.put(3, "Março");
        meses.put(9, "Setembro");
        
        System.out.println("\n   TreeMap (ordenado por número):");
        meses.forEach((num, mes) -> 
            System.out.println("     " + num + " -> " + mes)
        );
        
        // 4. Métodos especiais do TreeMap
        TreeMap<Integer, String> produtos = new TreeMap<>();
        produtos.put(101, "Mouse");
        produtos.put(105, "Teclado");
        produtos.put(103, "Monitor");
        produtos.put(107, "Webcam");
        produtos.put(102, "Headset");
        
        System.out.println("\n4. Métodos especiais do TreeMap:");
        System.out.println("   Produtos: " + produtos);
        System.out.println("   Primeira chave (firstKey): " + produtos.firstKey());
        System.out.println("   Última chave (lastKey): " + produtos.lastKey());
        System.out.println("   Primeira entrada (firstEntry): " + produtos.firstEntry());
        System.out.println("   Última entrada (lastEntry): " + produtos.lastEntry());
        
        System.out.println("\n   Produtos com código >= 103 (tailMap):");
        System.out.println("   " + produtos.tailMap(103));
        
        System.out.println("\n   Produtos com código < 105 (headMap):");
        System.out.println("   " + produtos.headMap(105));
        
        System.out.println("\n   Produtos entre 102 e 106 (subMap):");
        System.out.println("   " + produtos.subMap(102, 106));
        
        // 5. TreeMap com ordem reversa
        System.out.println("\n5. TreeMap com ordem REVERSA:");
        Map<String, Integer> notasReverso = new TreeMap<>(Comparator.reverseOrder());
        
        notasReverso.put("Ana", 95);
        notasReverso.put("Bruno", 92);
        notasReverso.put("Carlos", 78);
        notasReverso.put("Diana", 88);
        
        System.out.println("   TreeMap (ordem alfabética reversa):");
        notasReverso.forEach((nome, nota) -> 
            System.out.println("     " + nome + " -> " + nota)
        );
        
        // 6. Comparação entre Map implementations
        System.out.println("\n6. COMPARAÇÃO: TreeMap vs outros Maps");
        compararImplementacoes();
        
        // 7. Navegando pelo TreeMap
        System.out.println("\n7. Navegação no TreeMap:");
        TreeMap<Integer, String> navegacao = new TreeMap<>();
        navegacao.put(10, "Dez");
        navegacao.put(20, "Vinte");
        navegacao.put(30, "Trinta");
        navegacao.put(40, "Quarenta");
        navegacao.put(50, "Cinquenta");
        
        System.out.println("   Map: " + navegacao);
        System.out.println("   Maior chave menor que 35 (lowerKey): " + navegacao.lowerKey(35));
        System.out.println("   Menor chave maior que 25 (higherKey): " + navegacao.higherKey(25));
        System.out.println("   Chave <= 30 (floorKey): " + navegacao.floorKey(30));
        System.out.println("   Chave >= 25 (ceilingKey): " + navegacao.ceilingKey(25));
        
        // 8. Exemplo prático: Classificação de alunos
        exemploClassificacao();
        
        // 9. Exemplo prático: Agenda de eventos
        exemploAgendaEventos();
    }
    
    /**
     * Comparação entre HashMap, LinkedHashMap e TreeMap
     */
    private static void compararImplementacoes() {
        Map<String, Integer> hashMap = new java.util.HashMap<>();
        Map<String, Integer> linkedHashMap = new java.util.LinkedHashMap<>();
        Map<String, Integer> treeMap = new TreeMap<>();
        
        String[] chaves = {"Delta", "Alpha", "Charlie", "Bravo", "Echo"};
        
        System.out.println("\n   Inserindo chaves: Delta, Alpha, Charlie, Bravo, Echo");
        
        for (int i = 0; i < chaves.length; i++) {
            hashMap.put(chaves[i], i);
            linkedHashMap.put(chaves[i], i);
            treeMap.put(chaves[i], i);
        }
        
        System.out.println("\n   HashMap (sem ordem definida):");
        System.out.print("   ");
        hashMap.forEach((k, v) -> System.out.print(k + " "));
        
        System.out.println("\n\n   LinkedHashMap (ordem de inserção):");
        System.out.print("   ");
        linkedHashMap.forEach((k, v) -> System.out.print(k + " "));
        
        System.out.println("\n\n   TreeMap (ordem alfabética):");
        System.out.print("   ");
        treeMap.forEach((k, v) -> System.out.print(k + " "));
        System.out.println();
        
        System.out.println("\n   CONCLUSÃO:");
        System.out.println("   - HashMap: mais rápido, sem ordem");
        System.out.println("   - LinkedHashMap: ordem de inserção");
        System.out.println("   - TreeMap: ordem natural (alfabética/numérica)");
    }
    
    /**
     * Exemplo prático: Classificação de alunos por nota
     */
    private static void exemploClassificacao() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: CLASSIFICAÇÃO POR NOTAS ===\n");
        
        // TreeMap com ordem reversa (maior nota primeiro)
        TreeMap<Double, String> classificacao = new TreeMap<>(Comparator.reverseOrder());
        
        System.out.println("Registrando notas dos alunos:");
        
        classificacao.put(8.5, "João Silva");
        System.out.println("  João Silva: 8.5");
        
        classificacao.put(9.2, "Maria Santos");
        System.out.println("  Maria Santos: 9.2");
        
        classificacao.put(7.8, "Pedro Oliveira");
        System.out.println("  Pedro Oliveira: 7.8");
        
        classificacao.put(9.8, "Ana Costa");
        System.out.println("  Ana Costa: 9.8");
        
        classificacao.put(8.0, "Carlos Souza");
        System.out.println("  Carlos Souza: 8.0");
        
        System.out.println("\n🏆 CLASSIFICAÇÃO FINAL (maior para menor nota):");
        int posicao = 1;
        for (Map.Entry<Double, String> entrada : classificacao.entrySet()) {
            System.out.println("  " + posicao++ + "º lugar: " + 
                             entrada.getValue() + " - Nota: " + entrada.getKey());
        }
        
        System.out.println("\nEstatísticas:");
        System.out.println("  Maior nota: " + classificacao.firstKey() + 
                          " (" + classificacao.firstEntry().getValue() + ")");
        System.out.println("  Menor nota: " + classificacao.lastKey() + 
                          " (" + classificacao.lastEntry().getValue() + ")");
        
        System.out.println("\nAlunos com nota >= 9.0:");
        classificacao.headMap(9.0).forEach((nota, nome) -> 
            System.out.println("  " + nome + ": " + nota)
        );
    }
    
    /**
     * Exemplo prático: Agenda de eventos ordenada por data
     */
    private static void exemploAgendaEventos() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: AGENDA DE EVENTOS ===\n");
        
        // Usando String no formato "YYYY-MM-DD" para ordenação cronológica
        TreeMap<String, String> agenda = new TreeMap<>();
        
        System.out.println("Agendando eventos:");
        
        agenda.put("2024-03-15", "Prova de POO");
        System.out.println("  ✓ 2024-03-15: Prova de POO");
        
        agenda.put("2024-03-10", "Trabalho em grupo");
        System.out.println("  ✓ 2024-03-10: Trabalho em grupo");
        
        agenda.put("2024-03-20", "Apresentação de projeto");
        System.out.println("  ✓ 2024-03-20: Apresentação de projeto");
        
        agenda.put("2024-03-05", "Início do semestre");
        System.out.println("  ✓ 2024-03-05: Início do semestre");
        
        agenda.put("2024-03-25", "Entrega de relatório");
        System.out.println("  ✓ 2024-03-25: Entrega de relatório");
        
        System.out.println("\n📅 AGENDA (ordenada cronologicamente):");
        agenda.forEach((data, evento) -> 
            System.out.println("  " + data + " - " + evento)
        );
        
        System.out.println("\nPróximo evento:");
        Map.Entry<String, String> proximo = agenda.firstEntry();
        System.out.println("  " + proximo.getKey() + " - " + proximo.getValue());
        
        System.out.println("\nEventos a partir de 2024-03-15:");
        agenda.tailMap("2024-03-15").forEach((data, evento) -> 
            System.out.println("  " + data + " - " + evento)
        );
        
        System.out.println("\nEventos entre 2024-03-10 e 2024-03-20:");
        agenda.subMap("2024-03-10", "2024-03-20").forEach((data, evento) -> 
            System.out.println("  " + data + " - " + evento)
        );
    }
}

