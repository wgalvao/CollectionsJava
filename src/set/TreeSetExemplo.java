package set;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

/**
 * Demonstração prática de TreeSet
 * TreeSet é uma implementação de Set baseada em árvore Red-Black
 * Características:
 * - Não permite elementos duplicados
 * - Mantém elementos em ORDEM NATURAL (ou com Comparator customizado)
 * - Performance O(log n) para operações básicas
 * - Elementos devem ser comparáveis (implementar Comparable ou usar Comparator)
 * 
 * @author Prof. Dr. Welington Galvão
 * @course TADS - Programação Orientada a Objetos - UNITINS
 */
public class TreeSetExemplo {
    
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DE TREESET ===\n");
        
        // 1. Criando um TreeSet
        Set<Integer> numeros = new TreeSet<>();
        System.out.println("1. TreeSet criado: " + numeros);
        
        // 2. Adicionando elementos em ordem aleatória
        System.out.println("\n2. Adicionando números em ordem ALEATÓRIA:");
        System.out.println("   Ordem de inserção: 50, 10, 30, 20, 40");
        numeros.add(50);
        numeros.add(10);
        numeros.add(30);
        numeros.add(20);
        numeros.add(40);
        System.out.println("   TreeSet: " + numeros);
        System.out.println("   ✓ Elementos automaticamente ORDENADOS!");
        
        // 3. TreeSet com Strings (ordem alfabética)
        System.out.println("\n3. TreeSet com Strings (ordem alfabética):");
        Set<String> nomes = new TreeSet<>();
        System.out.println("   Adicionando: Zara, Ana, Carlos, Bruno");
        nomes.add("Zara");
        nomes.add("Ana");
        nomes.add("Carlos");
        nomes.add("Bruno");
        System.out.println("   TreeSet: " + nomes);
        System.out.println("   ✓ Ordem alfabética automática!");
        
        // 4. Tentando adicionar duplicata
        System.out.println("\n4. Tentando adicionar '30' novamente:");
        boolean adicionou = numeros.add(30);
        System.out.println("   Retornou: " + adicionou + " (já existe!)");
        System.out.println("   TreeSet: " + numeros);
        
        // 5. Métodos especiais do TreeSet
        TreeSet<Integer> notas = new TreeSet<>();
        notas.add(85);
        notas.add(92);
        notas.add(78);
        notas.add(95);
        notas.add(88);
        
        System.out.println("\n5. Métodos especiais do TreeSet:");
        System.out.println("   Notas: " + notas);
        System.out.println("   Primeira nota (first): " + notas.first());
        System.out.println("   Última nota (last): " + notas.last());
        System.out.println("   Notas maiores que 85 (tailSet): " + notas.tailSet(85));
        System.out.println("   Notas menores que 90 (headSet): " + notas.headSet(90));
        System.out.println("   Notas entre 80 e 90 (subSet): " + notas.subSet(80, 90));
        System.out.println("   Maior nota menor que 90 (lower): " + notas.lower(90));
        System.out.println("   Menor nota maior que 85 (higher): " + notas.higher(85));
        
        // 6. TreeSet com ordem reversa (Comparator customizado)
        System.out.println("\n6. TreeSet com ordem REVERSA:");
        Set<Integer> numerosReverso = new TreeSet<>(Comparator.reverseOrder());
        numerosReverso.add(5);
        numerosReverso.add(1);
        numerosReverso.add(3);
        numerosReverso.add(2);
        numerosReverso.add(4);
        System.out.println("   TreeSet (ordem reversa): " + numerosReverso);
        
        // 7. Iterando sobre TreeSet
        System.out.println("\n7. Iterando sobre TreeSet (sempre em ordem):");
        for (Integer numero : numeros) {
            System.out.println("   -> " + numero);
        }
        
        // 8. Comparação entre Set implementations
        System.out.println("\n8. COMPARAÇÃO: TreeSet vs outros Sets");
        compararImplementacoes();
        
        // 9. Exemplo prático: Ranking de jogadores
        exemploRanking();
        
        // 10. Exemplo prático: Agenda telefônica ordenada
        exemploAgendaTelefonica();
    }
    
    /**
     * Comparação entre HashSet, LinkedHashSet e TreeSet
     */
    private static void compararImplementacoes() {
        Set<String> hashSet = new java.util.HashSet<>();
        Set<String> linkedHashSet = new java.util.LinkedHashSet<>();
        Set<String> treeSet = new TreeSet<>();
        
        String[] elementos = {"Delta", "Alpha", "Charlie", "Bravo", "Echo"};
        
        System.out.println("\n   Inserindo elementos: Delta, Alpha, Charlie, Bravo, Echo");
        
        for (String elemento : elementos) {
            hashSet.add(elemento);
            linkedHashSet.add(elemento);
            treeSet.add(elemento);
        }
        
        System.out.println("\n   HashSet (sem ordem definida):");
        System.out.println("   " + hashSet);
        
        System.out.println("\n   LinkedHashSet (ordem de inserção):");
        System.out.println("   " + linkedHashSet);
        
        System.out.println("\n   TreeSet (ordem natural/alfabética):");
        System.out.println("   " + treeSet);
        
        System.out.println("\n   CONCLUSÃO:");
        System.out.println("   - HashSet: mais rápido, sem ordem");
        System.out.println("   - LinkedHashSet: mantém ordem de inserção");
        System.out.println("   - TreeSet: mantém ordem natural (alfabética/numérica)");
    }
    
    /**
     * Exemplo prático: Ranking de pontuações
     */
    private static void exemploRanking() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: RANKING DE PONTUAÇÕES ===\n");
        
        TreeSet<Integer> pontuacoes = new TreeSet<>(Comparator.reverseOrder());
        
        System.out.println("Registrando pontuações dos jogadores:");
        
        int[] scores = {1500, 2300, 1800, 3000, 2100, 1800, 2500}; // 1800 duplicado
        
        for (int i = 0; i < scores.length; i++) {
            boolean novo = pontuacoes.add(scores[i]);
            if (novo) {
                System.out.println("  Jogador " + (i+1) + ": " + scores[i] + " pontos ✓");
            } else {
                System.out.println("  Jogador " + (i+1) + ": " + scores[i] + " pontos (pontuação já existente)");
            }
        }
        
        System.out.println("\n🏆 RANKING FINAL (do maior para o menor):");
        int posicao = 1;
        for (Integer pontuacao : pontuacoes) {
            System.out.println("  " + posicao++ + "º lugar: " + pontuacao + " pontos");
        }
        
        System.out.println("\nEstatísticas:");
        System.out.println("  Maior pontuação: " + pontuacoes.first());
        System.out.println("  Menor pontuação: " + pontuacoes.last());
        System.out.println("  Pontuações acima de 2000: " + pontuacoes.headSet(2000));
    }
    
    /**
     * Exemplo prático: Agenda telefônica em ordem alfabética
     */
    private static void exemploAgendaTelefonica() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: AGENDA TELEFÔNICA ===\n");
        
        // Usando TreeSet com Comparator customizado para objetos Contato
        Set<String> contatos = new TreeSet<>();
        
        System.out.println("Adicionando contatos:");
        
        contatos.add("Zara Silva");
        System.out.println("  ✓ Zara Silva");
        
        contatos.add("Ana Costa");
        System.out.println("  ✓ Ana Costa");
        
        contatos.add("Pedro Santos");
        System.out.println("  ✓ Pedro Santos");
        
        contatos.add("Bruno Lima");
        System.out.println("  ✓ Bruno Lima");
        
        contatos.add("Maria Oliveira");
        System.out.println("  ✓ Maria Oliveira");
        
        System.out.println("\n📱 AGENDA TELEFÔNICA (ordem alfabética):");
        char letraAtual = '\0';
        for (String contato : contatos) {
            char primeiraLetra = contato.charAt(0);
            if (primeiraLetra != letraAtual) {
                letraAtual = primeiraLetra;
                System.out.println("\n  [" + letraAtual + "]");
            }
            System.out.println("    - " + contato);
        }
        
        System.out.println("\n✓ Contatos automaticamente organizados em ordem alfabética!");
    }
}

