package list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Demonstração prática de ArrayList
 * ArrayList é uma implementação de List baseada em array dinâmico
 * Características: acesso rápido por índice, inserção/remoção mais lenta no meio
 * 
 * @author Prof. Dr. Welington Galvão
 * @course TADS - Programação Orientada a Objetos - UNITINS
 */
public class ArrayListExemplo {
    
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DE ARRAYLIST ===\n");
        
        // 1. Criando um ArrayList
        List<String> frutas = new ArrayList<>();
        System.out.println("1. ArrayList criado: " + frutas);
        System.out.println("   Está vazio? " + frutas.isEmpty());
        
        // 2. Adicionando elementos
        System.out.println("\n2. Adicionando elementos:");
        frutas.add("Maçã");
        frutas.add("Banana");
        frutas.add("Laranja");
        frutas.add("Manga");
        frutas.add("Uva");
        System.out.println("   Lista: " + frutas);
        System.out.println("   Tamanho: " + frutas.size());
        
        // 3. Adicionando em posição específica
        System.out.println("\n3. Adicionando 'Abacaxi' na posição 2:");
        frutas.add(2, "Abacaxi");
        System.out.println("   Lista: " + frutas);
        
        // 4. Acessando elementos por índice
        System.out.println("\n4. Acessando elementos:");
        System.out.println("   Elemento na posição 0: " + frutas.get(0));
        System.out.println("   Elemento na posição 3: " + frutas.get(3));
        System.out.println("   Primeira fruta: " + frutas.get(0));
        System.out.println("   Última fruta: " + frutas.get(frutas.size() - 1));
        
        // 5. Verificando se contém um elemento
        System.out.println("\n5. Verificando existência:");
        System.out.println("   Contém 'Banana'? " + frutas.contains("Banana"));
        System.out.println("   Contém 'Melancia'? " + frutas.contains("Melancia"));
        
        // 6. Encontrando índice de um elemento
        System.out.println("\n6. Buscando índices:");
        System.out.println("   Índice de 'Laranja': " + frutas.indexOf("Laranja"));
        System.out.println("   Índice de 'Melancia': " + frutas.indexOf("Melancia")); // -1 se não encontrar
        
        // 7. Modificando elementos
        System.out.println("\n7. Modificando elemento na posição 1:");
        System.out.println("   Antes: " + frutas);
        frutas.set(1, "Morango");
        System.out.println("   Depois: " + frutas);
        
        // 8. Removendo elementos
        System.out.println("\n8. Removendo elementos:");
        frutas.remove("Abacaxi"); // Remove por objeto
        System.out.println("   Após remover 'Abacaxi': " + frutas);
        frutas.remove(0); // Remove por índice
        System.out.println("   Após remover índice 0: " + frutas);
        
        // 9. Ordenando a lista
        System.out.println("\n9. Ordenando a lista:");
        System.out.println("   Antes: " + frutas);
        Collections.sort(frutas);
        System.out.println("   Depois (ordem alfabética): " + frutas);
        
        // 10. Iterando sobre a lista
        System.out.println("\n10. Iterando sobre a lista:");
        System.out.println("    Usando for tradicional:");
        for (int i = 0; i < frutas.size(); i++) {
            System.out.println("      [" + i + "] = " + frutas.get(i));
        }
        
        System.out.println("\n    Usando for-each:");
        for (String fruta : frutas) {
            System.out.println("      - " + fruta);
        }
        
        System.out.println("\n    Usando forEach (Java 8+):");
        frutas.forEach(fruta -> System.out.println("      * " + fruta));
        
        // 11. Sublist
        System.out.println("\n11. Criando sublista (do índice 1 ao 3):");
        List<String> sublista = frutas.subList(1, 3);
        System.out.println("    Sublista: " + sublista);
        
        // 12. Limpando a lista
        System.out.println("\n12. Limpando a lista:");
        frutas.clear();
        System.out.println("    Lista após clear(): " + frutas);
        System.out.println("    Está vazia? " + frutas.isEmpty());
        
        // 13. Exemplo prático: Lista de Alunos
        exemploAlunos();
    }
    
    /**
     * Exemplo prático: gerenciando uma lista de alunos
     */
    private static void exemploAlunos() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: LISTA DE ALUNOS ===\n");
        
        List<String> alunos = new ArrayList<>();
        
        // Adicionando alunos
        alunos.add("João Silva");
        alunos.add("Maria Santos");
        alunos.add("Pedro Oliveira");
        alunos.add("Ana Costa");
        alunos.add("Carlos Souza");
        
        System.out.println("Total de alunos: " + alunos.size());
        System.out.println("Lista de alunos:");
        for (int i = 0; i < alunos.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + alunos.get(i));
        }
        
        // Removendo um aluno que desistiu
        System.out.println("\n'Pedro Oliveira' desistiu do curso.");
        alunos.remove("Pedro Oliveira");
        
        System.out.println("Lista atualizada:");
        for (int i = 0; i < alunos.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + alunos.get(i));
        }
        
        // Adicionando novo aluno
        System.out.println("\nNovo aluno matriculado: 'Fernanda Lima'");
        alunos.add("Fernanda Lima");
        
        System.out.println("Lista final (ordem alfabética):");
        Collections.sort(alunos);
        alunos.forEach(aluno -> System.out.println("  - " + aluno));
    }
}

