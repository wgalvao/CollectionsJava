package set;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Demonstração prática de HashSet
 * HashSet é uma implementação de Set baseada em tabela hash
 * Características: 
 * - Não permite elementos duplicados
 * - Não garante ordem de inserção
 * - Performance O(1) para operações básicas (add, remove, contains)
 * 
 * @author Prof. Dr. Welington Galvão
 * @course TADS - Programação Orientada a Objetos - UNITINS
 */
public class HashSetExemplo {
    
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DE HASHSET ===\n");
        
        // 1. Criando um HashSet
        Set<String> cores = new HashSet<>();
        System.out.println("1. HashSet criado: " + cores);
        System.out.println("   Está vazio? " + cores.isEmpty());
        
        // 2. Adicionando elementos
        System.out.println("\n2. Adicionando elementos:");
        cores.add("Vermelho");
        cores.add("Azul");
        cores.add("Verde");
        cores.add("Amarelo");
        cores.add("Preto");
        System.out.println("   Set: " + cores);
        System.out.println("   Tamanho: " + cores.size());
        
        // 3. CARACTERÍSTICA PRINCIPAL: Não permite duplicatas
        System.out.println("\n3. Tentando adicionar duplicata:");
        boolean adicionou1 = cores.add("Branco");
        System.out.println("   add('Branco') retornou: " + adicionou1);
        boolean adicionou2 = cores.add("Vermelho"); // Já existe!
        System.out.println("   add('Vermelho') retornou: " + adicionou2 + " (já existe!)");
        System.out.println("   Set: " + cores);
        System.out.println("   Tamanho continua: " + cores.size());
        
        // 4. Verificando existência
        System.out.println("\n4. Verificando se contém elementos:");
        System.out.println("   Contém 'Azul'? " + cores.contains("Azul"));
        System.out.println("   Contém 'Rosa'? " + cores.contains("Rosa"));
        
        // 5. Removendo elementos
        System.out.println("\n5. Removendo elementos:");
        cores.remove("Verde");
        System.out.println("   Após remover 'Verde': " + cores);
        
        // 6. IMPORTANTE: HashSet não garante ordem
        System.out.println("\n6. HashSet NÃO garante ordem de inserção:");
        Set<Integer> numeros = new HashSet<>();
        System.out.println("   Adicionando: 1, 2, 3, 4, 5");
        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(4);
        numeros.add(5);
        System.out.println("   Ordem no Set: " + numeros);
        System.out.println("   (A ordem pode variar!)");
        
        // 7. Iterando sobre o Set
        System.out.println("\n7. Iterando sobre o HashSet:");
        System.out.println("   Usando for-each:");
        for (String cor : cores) {
            System.out.println("     - " + cor);
        }
        
        System.out.println("\n   Usando forEach:");
        cores.forEach(cor -> System.out.println("     * " + cor));
        
        // 8. Operações de conjunto
        System.out.println("\n8. Operações de conjunto:");
        Set<String> coresPrimarias = new HashSet<>(Arrays.asList("Vermelho", "Azul", "Amarelo"));
        Set<String> coresSecundarias = new HashSet<>(Arrays.asList("Verde", "Laranja", "Roxo"));
        
        System.out.println("   Cores primárias: " + coresPrimarias);
        System.out.println("   Cores secundárias: " + coresSecundarias);
        
        // União
        Set<String> uniao = new HashSet<>(coresPrimarias);
        uniao.addAll(coresSecundarias);
        System.out.println("   União: " + uniao);
        
        // Interseção
        Set<String> conjunto1 = new HashSet<>(Arrays.asList("A", "B", "C", "D"));
        Set<String> conjunto2 = new HashSet<>(Arrays.asList("C", "D", "E", "F"));
        Set<String> intersecao = new HashSet<>(conjunto1);
        intersecao.retainAll(conjunto2);
        System.out.println("\n   Conjunto 1: " + conjunto1);
        System.out.println("   Conjunto 2: " + conjunto2);
        System.out.println("   Interseção: " + intersecao);
        
        // Diferença
        Set<String> diferenca = new HashSet<>(conjunto1);
        diferenca.removeAll(conjunto2);
        System.out.println("   Diferença (1 - 2): " + diferenca);
        
        // 9. Limpando o Set
        System.out.println("\n9. Limpando o Set:");
        cores.clear();
        System.out.println("   Set após clear(): " + cores);
        System.out.println("   Está vazio? " + cores.isEmpty());
        
        // 10. Exemplo prático: Removendo duplicatas
        exemploRemoverDuplicatas();
        
        // 11. Exemplo prático: Visitantes únicos
        exemploVisitantesUnicos();
    }
    
    /**
     * Exemplo prático: Removendo duplicatas de uma lista
     */
    private static void exemploRemoverDuplicatas() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: REMOVENDO DUPLICATAS ===\n");
        
        // Lista com elementos duplicados
        String[] nomes = {"João", "Maria", "Pedro", "João", "Ana", "Maria", "Carlos", "Ana"};
        
        System.out.println("Array original:");
        System.out.println("  " + Arrays.toString(nomes));
        System.out.println("  Total de elementos: " + nomes.length);
        
        // Usando HashSet para remover duplicatas
        Set<String> nomesUnicos = new HashSet<>(Arrays.asList(nomes));
        
        System.out.println("\nApós remover duplicatas com HashSet:");
        System.out.println("  " + nomesUnicos);
        System.out.println("  Total de elementos únicos: " + nomesUnicos.size());
    }
    
    /**
     * Exemplo prático: Controle de visitantes únicos em um site
     */
    private static void exemploVisitantesUnicos() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: VISITANTES ÚNICOS ===\n");
        
        Set<String> visitantesUnicos = new HashSet<>();
        
        // Simulando acessos ao site (alguns IPs se repetem)
        String[] acessos = {
            "192.168.1.1",
            "192.168.1.2",
            "192.168.1.1", // duplicado
            "10.0.0.5",
            "192.168.1.2", // duplicado
            "172.16.0.3",
            "192.168.1.1", // duplicado
            "10.0.0.5"     // duplicado
        };
        
        System.out.println("Registrando acessos ao site:");
        for (int i = 0; i < acessos.length; i++) {
            boolean novoVisitante = visitantesUnicos.add(acessos[i]);
            if (novoVisitante) {
                System.out.println("  Acesso " + (i+1) + ": " + acessos[i] + " -> NOVO visitante");
            } else {
                System.out.println("  Acesso " + (i+1) + ": " + acessos[i] + " -> visitante já registrado");
            }
        }
        
        System.out.println("\nResumo:");
        System.out.println("  Total de acessos: " + acessos.length);
        System.out.println("  Visitantes únicos: " + visitantesUnicos.size());
        System.out.println("\nLista de IPs únicos:");
        visitantesUnicos.forEach(ip -> System.out.println("  - " + ip));
    }
}

