package set;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Demonstração prática de LinkedHashSet
 * LinkedHashSet é uma implementação de Set que mantém a ordem de inserção
 * Características:
 * - Não permite elementos duplicados
 * - MANTÉM a ordem de inserção (diferente do HashSet)
 * - Performance ligeiramente inferior ao HashSet
 * 
 * @author Prof. Dr. Welington Galvão
 * @course TADS - Programação Orientada a Objetos - UNITINS
 */
public class LinkedHashSetExemplo {
    
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DE LINKEDHASHSET ===\n");
        
        // 1. Criando um LinkedHashSet
        Set<String> linguagens = new LinkedHashSet<>();
        System.out.println("1. LinkedHashSet criado: " + linguagens);
        
        // 2. Adicionando elementos
        System.out.println("\n2. Adicionando linguagens na ordem:");
        linguagens.add("Java");
        linguagens.add("Python");
        linguagens.add("JavaScript");
        linguagens.add("C++");
        linguagens.add("Ruby");
        System.out.println("   Set: " + linguagens);
        
        // 3. PRINCIPAL DIFERENÇA: Mantém ordem de inserção
        System.out.println("\n3. LinkedHashSet MANTÉM a ordem de inserção:");
        System.out.println("   Ordem de adição: Java -> Python -> JavaScript -> C++ -> Ruby");
        System.out.println("   Ordem no Set: " + linguagens);
        System.out.println("   ✓ A ordem é PRESERVADA!");
        
        // 4. Tentando adicionar duplicata
        System.out.println("\n4. Tentando adicionar 'Java' novamente:");
        boolean adicionou = linguagens.add("Java");
        System.out.println("   Retornou: " + adicionou + " (já existe!)");
        System.out.println("   Set continua: " + linguagens);
        
        // 5. Iterando mantém a ordem
        System.out.println("\n5. Iterando sobre LinkedHashSet:");
        int contador = 1;
        for (String linguagem : linguagens) {
            System.out.println("   " + contador++ + ". " + linguagem);
        }
        System.out.println("   (Ordem de inserção preservada!)");
        
        // 6. Comparação com HashSet
        System.out.println("\n6. COMPARAÇÃO: LinkedHashSet vs HashSet");
        compararComHashSet();
        
        // 7. Removendo elementos
        System.out.println("\n7. Removendo 'C++':");
        linguagens.remove("C++");
        System.out.println("   Set: " + linguagens);
        System.out.println("   (Ordem dos demais mantida!)");
        
        // 8. Adicionando após remoção
        System.out.println("\n8. Adicionando 'Go' e 'Kotlin':");
        linguagens.add("Go");
        linguagens.add("Kotlin");
        System.out.println("   Set: " + linguagens);
        System.out.println("   (Novos elementos vão para o final!)");
        
        // 9. Exemplo prático: Histórico de pesquisas
        exemploHistoricoPesquisas();
        
        // 10. Exemplo prático: Playlist sem repetição
        exemploPlaylist();
    }
    
    /**
     * Comparação visual entre LinkedHashSet e HashSet
     */
    private static void compararComHashSet() {
        Set<Integer> linkedHashSet = new LinkedHashSet<>();
        Set<Integer> hashSet = new java.util.HashSet<>();
        
        System.out.println("   Adicionando números de 1 a 10:");
        
        for (int i = 1; i <= 10; i++) {
            linkedHashSet.add(i);
            hashSet.add(i);
        }
        
        System.out.println("\n   LinkedHashSet (ordem preservada):");
        System.out.println("   " + linkedHashSet);
        
        System.out.println("\n   HashSet (sem ordem garantida):");
        System.out.println("   " + hashSet);
        
        System.out.println("\n   CONCLUSÃO: Use LinkedHashSet quando a ordem importa!");
    }
    
    /**
     * Exemplo prático: Histórico de pesquisas (sem duplicatas, ordem cronológica)
     */
    private static void exemploHistoricoPesquisas() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: HISTÓRICO DE PESQUISAS ===\n");
        
        Set<String> historico = new LinkedHashSet<>();
        
        System.out.println("Usuário realizando pesquisas:");
        
        // Simulando pesquisas
        String[] pesquisas = {
            "Java Collections",
            "POO conceitos",
            "ArrayList vs LinkedList",
            "Java Collections", // duplicada!
            "HashSet exemplo",
            "POO conceitos",    // duplicada!
            "UNITINS ToGraduado",
            "Java 17 novidades"
        };
        
        for (String pesquisa : pesquisas) {
            boolean nova = historico.add(pesquisa);
            if (nova) {
                System.out.println("  ✓ Nova pesquisa: \"" + pesquisa + "\"");
            } else {
                System.out.println("  ↻ Já pesquisado: \"" + pesquisa + "\" (não duplica)");
            }
        }
        
        System.out.println("\nHistórico de pesquisas (em ordem cronológica):");
        int i = 1;
        for (String pesquisa : historico) {
            System.out.println("  " + i++ + ". " + pesquisa);
        }
        
        System.out.println("\nTotal de pesquisas realizadas: " + pesquisas.length);
        System.out.println("Pesquisas únicas no histórico: " + historico.size());
    }
    
    /**
     * Exemplo prático: Playlist de músicas sem repetição
     */
    private static void exemploPlaylist() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: PLAYLIST SEM REPETIÇÃO ===\n");
        
        Set<String> playlist = new LinkedHashSet<>();
        
        System.out.println("Criando playlist:");
        
        // Adicionando músicas
        adicionarMusica(playlist, "Bohemian Rhapsody - Queen");
        adicionarMusica(playlist, "Imagine - John Lennon");
        adicionarMusica(playlist, "Hotel California - Eagles");
        adicionarMusica(playlist, "Stairway to Heaven - Led Zeppelin");
        adicionarMusica(playlist, "Imagine - John Lennon"); // Tentando duplicar
        adicionarMusica(playlist, "Smells Like Teen Spirit - Nirvana");
        adicionarMusica(playlist, "Bohemian Rhapsody - Queen"); // Tentando duplicar
        
        System.out.println("\nPlaylist final (ordem de adição, sem duplicatas):");
        int faixa = 1;
        for (String musica : playlist) {
            System.out.println("  Faixa " + faixa++ + ": " + musica);
        }
        
        System.out.println("\nTotal de músicas: " + playlist.size());
    }
    
    private static void adicionarMusica(Set<String> playlist, String musica) {
        if (playlist.add(musica)) {
            System.out.println("  ♪ Adicionada: " + musica);
        } else {
            System.out.println("  ⚠ Já existe na playlist: " + musica);
        }
    }
}

