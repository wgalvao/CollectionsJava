import java.util.Scanner;

/**
 * Classe principal para executar todos os exemplos de Collections
 * 
 * Este programa demonstra o uso das principais implementações do
 * Java Collections Framework:
 * - List: ArrayList, LinkedList
 * - Set: HashSet, LinkedHashSet, TreeSet
 * - Map: HashMap, LinkedHashMap, TreeMap
 * - Iterator e Streams
 * 
 * @author Prof. Dr. Welington Galvão
 * @course TADS - Programação Orientada a Objetos
 * @institution UNITINS - ToGraduado
 */
public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;
        
        exibirCabecalho();
        
        while (continuar) {
            exibirMenu();
            
            System.out.print("\nEscolha uma opção: ");
            String opcao = scanner.nextLine();
            
            System.out.println("\n" + "=".repeat(80) + "\n");
            
            switch (opcao) {
                case "1":
                    executarArrayList();
                    break;
                case "2":
                    executarLinkedList();
                    break;
                case "3":
                    executarHashSet();
                    break;
                case "4":
                    executarLinkedHashSet();
                    break;
                case "5":
                    executarTreeSet();
                    break;
                case "6":
                    executarHashMap();
                    break;
                case "7":
                    executarLinkedHashMap();
                    break;
                case "8":
                    executarTreeMap();
                    break;
                case "9":
                    executarIterador();
                    break;
                case "10":
                    executarStreams();
                    break;
                case "11":
                    executarTodos();
                    break;
                case "0":
                    continuar = false;
                    System.out.println("Encerrando programa...");
                    System.out.println("\n✓ Programa desenvolvido para a disciplina de POO");
                    System.out.println("  UNITINS - ToGraduado - Prof. Dr. Welington Galvão\n");
                    break;
                default:
                    System.out.println("❌ Opção inválida! Tente novamente.");
            }
            
            if (continuar && !opcao.equals("11")) {
                System.out.println("\n" + "=".repeat(80));
                System.out.print("\nPressione ENTER para continuar...");
                scanner.nextLine();
                System.out.println();
            }
        }
        
        scanner.close();
    }
    
    private static void exibirCabecalho() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                     JAVA COLLECTIONS FRAMEWORK");
        System.out.println("                        Exemplos Práticos");
        System.out.println("=".repeat(80));
        System.out.println("  Curso: Tecnólogo em Análise e Desenvolvimento de Sistemas (TADS)");
        System.out.println("  Disciplina: Programação Orientada a Objetos");
        System.out.println("  Professor: Dr. Welington Galvão");
        System.out.println("  Instituição: UNITINS - ToGraduado");
        System.out.println("=".repeat(80) + "\n");
    }
    
    private static void exibirMenu() {
        System.out.println("╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        MENU PRINCIPAL                              ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════╣");
        System.out.println("║  LIST (Listas)                                                     ║");
        System.out.println("║    1. ArrayList - Lista baseada em array dinâmico                  ║");
        System.out.println("║    2. LinkedList - Lista duplamente encadeada                      ║");
        System.out.println("║                                                                    ║");
        System.out.println("║  SET (Conjuntos)                                                   ║");
        System.out.println("║    3. HashSet - Conjunto sem ordem definida                        ║");
        System.out.println("║    4. LinkedHashSet - Conjunto com ordem de inserção              ║");
        System.out.println("║    5. TreeSet - Conjunto ordenado                                  ║");
        System.out.println("║                                                                    ║");
        System.out.println("║  MAP (Mapas)                                                       ║");
        System.out.println("║    6. HashMap - Mapa baseado em hash                               ║");
        System.out.println("║    7. LinkedHashMap - Mapa com ordem de inserção                  ║");
        System.out.println("║    8. TreeMap - Mapa ordenado por chave                            ║");
        System.out.println("║                                                                    ║");
        System.out.println("║  ITERAÇÃO E PROCESSAMENTO                                          ║");
        System.out.println("║    9. Iterator - Iteradores para percorrer coleções               ║");
        System.out.println("║   10. Streams - API de Streams (Java 8+)                           ║");
        System.out.println("║                                                                    ║");
        System.out.println("║   11. Executar TODOS os exemplos                                   ║");
        System.out.println("║    0. Sair                                                         ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝");
    }
    
    private static void executarArrayList() {
        System.out.println("Executando: ArrayList");
        System.out.println("-".repeat(80) + "\n");
        list.ArrayListExemplo.main(null);
    }
    
    private static void executarLinkedList() {
        System.out.println("Executando: LinkedList");
        System.out.println("-".repeat(80) + "\n");
        list.LinkedListExemplo.main(null);
    }
    
    private static void executarHashSet() {
        System.out.println("Executando: HashSet");
        System.out.println("-".repeat(80) + "\n");
        set.HashSetExemplo.main(null);
    }
    
    private static void executarLinkedHashSet() {
        System.out.println("Executando: LinkedHashSet");
        System.out.println("-".repeat(80) + "\n");
        set.LinkedHashSetExemplo.main(null);
    }
    
    private static void executarTreeSet() {
        System.out.println("Executando: TreeSet");
        System.out.println("-".repeat(80) + "\n");
        set.TreeSetExemplo.main(null);
    }
    
    private static void executarHashMap() {
        System.out.println("Executando: HashMap");
        System.out.println("-".repeat(80) + "\n");
        map.HashMapExemplo.main(null);
    }
    
    private static void executarLinkedHashMap() {
        System.out.println("Executando: LinkedHashMap");
        System.out.println("-".repeat(80) + "\n");
        map.LinkedHashMapExemplo.main(null);
    }
    
    private static void executarTreeMap() {
        System.out.println("Executando: TreeMap");
        System.out.println("-".repeat(80) + "\n");
        map.TreeMapExemplo.main(null);
    }
    
    private static void executarIterador() {
        System.out.println("Executando: Iterator");
        System.out.println("-".repeat(80) + "\n");
        iteradores.IteradorExemplo.main(null);
    }
    
    private static void executarStreams() {
        System.out.println("Executando: Streams");
        System.out.println("-".repeat(80) + "\n");
        iteradores.StreamsExemplo.main(null);
    }
    
    private static void executarTodos() {
        System.out.println("EXECUTANDO TODOS OS EXEMPLOS");
        System.out.println("=".repeat(80));
        System.out.println("Este processo pode demorar alguns segundos...\n");
        
        String[] exemplos = {
            "ArrayList", "LinkedList",
            "HashSet", "LinkedHashSet", "TreeSet",
            "HashMap", "LinkedHashMap", "TreeMap",
            "Iterator", "Streams"
        };
        
        for (int i = 0; i < exemplos.length; i++) {
            System.out.println("\n" + "█".repeat(80));
            System.out.println("  [" + (i+1) + "/" + exemplos.length + "] " + exemplos[i]);
            System.out.println("█".repeat(80) + "\n");
            
            switch (i) {
                case 0: list.ArrayListExemplo.main(null); break;
                case 1: list.LinkedListExemplo.main(null); break;
                case 2: set.HashSetExemplo.main(null); break;
                case 3: set.LinkedHashSetExemplo.main(null); break;
                case 4: set.TreeSetExemplo.main(null); break;
                case 5: map.HashMapExemplo.main(null); break;
                case 6: map.LinkedHashMapExemplo.main(null); break;
                case 7: map.TreeMapExemplo.main(null); break;
                case 8: iteradores.IteradorExemplo.main(null); break;
                case 9: iteradores.StreamsExemplo.main(null); break;
            }
            
            if (i < exemplos.length - 1) {
                System.out.println("\n" + "-".repeat(80));
            }
        }
        
        System.out.println("\n\n" + "█".repeat(80));
        System.out.println("  ✓ TODOS OS EXEMPLOS FORAM EXECUTADOS COM SUCESSO!");
        System.out.println("█".repeat(80));
        
        System.out.print("\nPressione ENTER para voltar ao menu...");
        new Scanner(System.in).nextLine();
        System.out.println();
    }
}

