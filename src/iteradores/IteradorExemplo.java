package iteradores;

import java.util.*;

/**
 * Demonstração prática de Iterators
 * Iterator é uma interface que permite percorrer coleções de forma uniforme
 * Características:
 * - Permite navegação sequencial
 * - Suporta remoção segura durante iteração
 * - Funciona com qualquer Collection
 * 
 * @author Prof. Dr. Welington Galvão
 * @course TADS - Programação Orientada a Objetos - UNITINS
 */
public class IteradorExemplo {
    
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DE ITERATORS ===\n");
        
        // 1. Iterator básico com List
        System.out.println("1. Iterator básico com ArrayList:");
        List<String> frutas = new ArrayList<>(Arrays.asList("Maçã", "Banana", "Laranja", "Manga", "Uva"));
        
        System.out.println("   Lista: " + frutas);
        System.out.println("\n   Usando Iterator:");
        
        Iterator<String> iterator = frutas.iterator();
        while (iterator.hasNext()) {
            String fruta = iterator.next();
            System.out.println("     - " + fruta);
        }
        
        // 2. Comparando formas de iteração
        System.out.println("\n2. Diferentes formas de iterar:");
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);
        
        System.out.println("   a) For tradicional:");
        for (int i = 0; i < numeros.size(); i++) {
            System.out.print("   " + numeros.get(i) + " ");
        }
        
        System.out.println("\n\n   b) For-each:");
        for (Integer numero : numeros) {
            System.out.print("   " + numero + " ");
        }
        
        System.out.println("\n\n   c) Iterator:");
        Iterator<Integer> it = numeros.iterator();
        while (it.hasNext()) {
            System.out.print("   " + it.next() + " ");
        }
        
        System.out.println("\n\n   d) forEach (Java 8+):");
        System.out.print("   ");
        numeros.forEach(n -> System.out.print(n + " "));
        
        // 3. IMPORTANTE: Removendo elementos com Iterator
        System.out.println("\n\n3. Removendo elementos durante iteração:");
        List<Integer> valores = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        
        System.out.println("   Lista original: " + valores);
        System.out.println("   Removendo números pares...");
        
        Iterator<Integer> itValores = valores.iterator();
        while (itValores.hasNext()) {
            Integer valor = itValores.next();
            if (valor % 2 == 0) {
                itValores.remove(); // Remoção segura!
                System.out.println("     Removido: " + valor);
            }
        }
        
        System.out.println("   Lista após remoção: " + valores);
        
        // 4. PROBLEMA: Não usar remove() diretamente na Collection durante iteração
        System.out.println("\n4. ATENÇÃO: ConcurrentModificationException");
        demonstrarErroComum();
        
        // 5. Iterator com Set
        System.out.println("\n5. Iterator com Set:");
        Set<String> linguagens = new LinkedHashSet<>(Arrays.asList("Java", "Python", "C++", "JavaScript", "Ruby"));
        
        System.out.println("   Set: " + linguagens);
        System.out.println("   Iterando:");
        
        Iterator<String> itLinguagens = linguagens.iterator();
        int contador = 1;
        while (itLinguagens.hasNext()) {
            System.out.println("     " + contador++ + ". " + itLinguagens.next());
        }
        
        // 6. Iterator com Map (via entrySet)
        System.out.println("\n6. Iterator com Map:");
        Map<String, Integer> notas = new HashMap<>();
        notas.put("João", 85);
        notas.put("Maria", 92);
        notas.put("Pedro", 78);
        notas.put("Ana", 88);
        
        System.out.println("   Map: " + notas);
        System.out.println("\n   Iterando com entrySet:");
        
        Iterator<Map.Entry<String, Integer>> itMap = notas.entrySet().iterator();
        while (itMap.hasNext()) {
            Map.Entry<String, Integer> entrada = itMap.next();
            System.out.println("     " + entrada.getKey() + " -> " + entrada.getValue());
        }
        
        // 7. ListIterator - Iteração bidirecional
        System.out.println("\n7. ListIterator (iteração bidirecional):");
        exemploListIterator();
        
        // 8. Exemplo prático: Filtrar e remover
        exemploFiltrarRemover();
        
        // 9. Exemplo prático: Processamento de fila
        exemploProcessamentoFila();
    }
    
    /**
     * Demonstra o erro comum de modificar coleção durante iteração
     */
    private static void demonstrarErroComum() {
        List<String> lista = new ArrayList<>(Arrays.asList("A", "B", "C", "D", "E"));
        
        System.out.println("   ❌ ERRADO: Modificar collection diretamente durante iteração");
        System.out.println("   Lista: " + lista);
        
        try {
            for (String item : lista) {
                if (item.equals("C")) {
                    lista.remove(item); // ERRO!
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("   ⚠ ConcurrentModificationException capturada!");
        }
        
        System.out.println("\n   ✓ CORRETO: Usar Iterator.remove()");
        lista = new ArrayList<>(Arrays.asList("A", "B", "C", "D", "E"));
        System.out.println("   Lista: " + lista);
        
        Iterator<String> it = lista.iterator();
        while (it.hasNext()) {
            String item = it.next();
            if (item.equals("C")) {
                it.remove(); // Correto!
                System.out.println("   Removido 'C' com sucesso");
            }
        }
        System.out.println("   Lista final: " + lista);
    }
    
    /**
     * Demonstração de ListIterator com navegação bidirecional
     */
    private static void exemploListIterator() {
        List<String> cores = new ArrayList<>(Arrays.asList("Vermelho", "Azul", "Verde", "Amarelo"));
        
        System.out.println("   Lista: " + cores);
        
        ListIterator<String> listIt = cores.listIterator();
        
        System.out.println("\n   Navegando para frente:");
        while (listIt.hasNext()) {
            int index = listIt.nextIndex();
            String cor = listIt.next();
            System.out.println("     [" + index + "] " + cor);
        }
        
        System.out.println("\n   Navegando para trás:");
        while (listIt.hasPrevious()) {
            int index = listIt.previousIndex();
            String cor = listIt.previous();
            System.out.println("     [" + index + "] " + cor);
        }
        
        System.out.println("\n   Modificando durante iteração:");
        listIt = cores.listIterator();
        while (listIt.hasNext()) {
            String cor = listIt.next();
            if (cor.equals("Verde")) {
                listIt.set("Verde Limão"); // Substitui
                System.out.println("     Substituído 'Verde' por 'Verde Limão'");
            }
        }
        System.out.println("   Lista modificada: " + cores);
        
        System.out.println("\n   Adicionando durante iteração:");
        listIt = cores.listIterator();
        while (listIt.hasNext()) {
            String cor = listIt.next();
            if (cor.equals("Azul")) {
                listIt.add("Azul Claro"); // Adiciona após o elemento atual
                System.out.println("     Adicionado 'Azul Claro' após 'Azul'");
            }
        }
        System.out.println("   Lista final: " + cores);
    }
    
    /**
     * Exemplo prático: Filtrar e remover elementos
     */
    private static void exemploFiltrarRemover() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: FILTRAR PRODUTOS ===\n");
        
        List<String> produtos = new ArrayList<>(Arrays.asList(
            "Notebook HP", "Mouse Logitech", "Notebook Dell", 
            "Teclado Mecânico", "Notebook Lenovo", "Monitor LG"
        ));
        
        System.out.println("Lista de produtos: " + produtos);
        System.out.println("\nFiltrando apenas notebooks...");
        
        Iterator<String> it = produtos.iterator();
        List<String> notebooks = new ArrayList<>();
        
        while (it.hasNext()) {
            String produto = it.next();
            if (produto.contains("Notebook")) {
                notebooks.add(produto);
                it.remove(); // Remove da lista original
                System.out.println("  ✓ Encontrado: " + produto);
            }
        }
        
        System.out.println("\nResultado:");
        System.out.println("  Notebooks encontrados: " + notebooks);
        System.out.println("  Produtos restantes: " + produtos);
    }
    
    /**
     * Exemplo prático: Processando fila de tarefas
     */
    private static void exemploProcessamentoFila() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: PROCESSAMENTO DE FILA ===\n");
        
        Queue<String> filaTarefas = new LinkedList<>(Arrays.asList(
            "Enviar email",
            "Gerar relatório",
            "Fazer backup",
            "Atualizar sistema",
            "Limpar cache"
        ));
        
        System.out.println("Tarefas na fila: " + filaTarefas.size());
        System.out.println("\nProcessando tarefas:");
        
        Iterator<String> it = filaTarefas.iterator();
        int contador = 1;
        
        while (it.hasNext()) {
            String tarefa = it.next();
            System.out.println("  [" + contador++ + "] Processando: " + tarefa);
            
            // Simula processamento
            if (tarefa.contains("backup") || tarefa.contains("relatório")) {
                System.out.println("      ⏰ Tarefa demorada...");
            } else {
                System.out.println("      ✓ Concluída rapidamente");
            }
            
            it.remove(); // Remove da fila após processar
        }
        
        System.out.println("\n✓ Todas as tarefas foram processadas!");
        System.out.println("Fila agora: " + filaTarefas);
    }
}

