package list;

import java.util.LinkedList;

/**
 * Demonstração prática de LinkedList
 * LinkedList é uma implementação de List baseada em lista duplamente encadeada
 * Características: inserção/remoção rápida, acesso por índice mais lento
 * Também implementa Deque (pode ser usada como fila ou pilha)
 * 
 * @author Prof. Dr. Welington Galvão
 * @course TADS - Programação Orientada a Objetos - UNITINS
 */
public class LinkedListExemplo {
    
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DE LINKEDLIST ===\n");
        
        // 1. Criando uma LinkedList
        LinkedList<String> tarefas = new LinkedList<>();
        System.out.println("1. LinkedList criada: " + tarefas);
        
        // 2. Adicionando elementos (comportamento de List)
        System.out.println("\n2. Adicionando tarefas:");
        tarefas.add("Estudar Java");
        tarefas.add("Fazer exercícios");
        tarefas.add("Revisar Collections");
        System.out.println("   Lista: " + tarefas);
        
        // 3. Métodos específicos de LinkedList - Início da lista
        System.out.println("\n3. Métodos para o INÍCIO da lista:");
        tarefas.addFirst("Preparar ambiente"); // Adiciona no início
        System.out.println("   Após addFirst(): " + tarefas);
        System.out.println("   Primeiro elemento (getFirst): " + tarefas.getFirst());
        System.out.println("   Primeiro elemento (peek): " + tarefas.peek());
        
        // 4. Métodos específicos de LinkedList - Final da lista
        System.out.println("\n4. Métodos para o FINAL da lista:");
        tarefas.addLast("Praticar mais"); // Adiciona no final
        System.out.println("   Após addLast(): " + tarefas);
        System.out.println("   Último elemento (getLast): " + tarefas.getLast());
        
        // 5. Usando LinkedList como FILA (Queue) - FIFO
        System.out.println("\n5. Usando como FILA (Queue - FIFO):");
        LinkedList<String> fila = new LinkedList<>();
        
        System.out.println("   Adicionando à fila (offer):");
        fila.offer("Cliente 1");
        fila.offer("Cliente 2");
        fila.offer("Cliente 3");
        System.out.println("   Fila: " + fila);
        
        System.out.println("\n   Atendendo clientes (poll - remove do início):");
        while (!fila.isEmpty()) {
            String cliente = fila.poll();
            System.out.println("   Atendendo: " + cliente + " | Restante na fila: " + fila);
        }
        
        // 6. Usando LinkedList como PILHA (Stack) - LIFO
        System.out.println("\n6. Usando como PILHA (Stack - LIFO):");
        LinkedList<String> pilha = new LinkedList<>();
        
        System.out.println("   Empilhando elementos (push):");
        pilha.push("Prato 1");
        pilha.push("Prato 2");
        pilha.push("Prato 3");
        System.out.println("   Pilha: " + pilha);
        
        System.out.println("\n   Desempilhando (pop - remove do topo/início):");
        while (!pilha.isEmpty()) {
            String prato = pilha.pop();
            System.out.println("   Removido: " + prato + " | Restante na pilha: " + pilha);
        }
        
        // 7. Comparação de performance - inserção no início
        System.out.println("\n7. Vantagem do LinkedList:");
        System.out.println("   LinkedList é mais eficiente para inserções/remoções no início/meio");
        
        LinkedList<Integer> numeros = new LinkedList<>();
        System.out.println("   Inserindo no início (addFirst):");
        for (int i = 1; i <= 5; i++) {
            numeros.addFirst(i);
            System.out.println("     Adicionado " + i + " no início: " + numeros);
        }
        
        // 8. Removendo primeiro e último
        System.out.println("\n8. Removendo elementos das extremidades:");
        System.out.println("   Lista atual: " + numeros);
        System.out.println("   Removendo primeiro (removeFirst): " + numeros.removeFirst());
        System.out.println("   Lista: " + numeros);
        System.out.println("   Removendo último (removeLast): " + numeros.removeLast());
        System.out.println("   Lista: " + numeros);
        
        // 9. Exemplo prático: Sistema de impressão
        exemploSistemaImpressao();
        
        // 10. Exemplo prático: Histórico de navegação
        exemploHistoricoNavegacao();
    }
    
    /**
     * Exemplo prático: Sistema de fila de impressão
     */
    private static void exemploSistemaImpressao() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: FILA DE IMPRESSÃO ===\n");
        
        LinkedList<String> filaImpressao = new LinkedList<>();
        
        // Adicionando documentos na fila
        System.out.println("Adicionando documentos à fila de impressão:");
        filaImpressao.offer("Relatorio_Vendas.pdf");
        filaImpressao.offer("Apresentacao_POO.pptx");
        filaImpressao.offer("Contrato_Cliente.docx");
        filaImpressao.offer("Lista_Exercicios.pdf");
        
        System.out.println("Documentos na fila: " + filaImpressao.size());
        filaImpressao.forEach(doc -> System.out.println("  - " + doc));
        
        // Processando a fila
        System.out.println("\nProcessando fila de impressão:");
        int contador = 1;
        while (!filaImpressao.isEmpty()) {
            String documento = filaImpressao.poll();
            System.out.println("  [" + contador++ + "] Imprimindo: " + documento);
            System.out.println("      Documentos restantes: " + filaImpressao.size());
        }
        
        System.out.println("\nTodos os documentos foram impressos!");
    }
    
    /**
     * Exemplo prático: Histórico de navegação (pilha)
     */
    private static void exemploHistoricoNavegacao() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: HISTÓRICO DE NAVEGAÇÃO ===\n");
        
        LinkedList<String> historico = new LinkedList<>();
        
        // Navegando por páginas (empilhando)
        System.out.println("Navegando por páginas:");
        historico.push("google.com");
        System.out.println("  Visitou: google.com");
        
        historico.push("unitins.br");
        System.out.println("  Visitou: unitins.br");
        
        historico.push("github.com");
        System.out.println("  Visitou: github.com");
        
        historico.push("stackoverflow.com");
        System.out.println("  Visitou: stackoverflow.com");
        
        System.out.println("\nHistórico completo: " + historico);
        System.out.println("Página atual: " + historico.peek());
        
        // Voltando no histórico (desempilhando)
        System.out.println("\nUsando botão 'Voltar' do navegador:");
        while (!historico.isEmpty()) {
            String pagina = historico.pop();
            if (!historico.isEmpty()) {
                System.out.println("  Voltou de '" + pagina + "' para '" + historico.peek() + "'");
            } else {
                System.out.println("  Saiu de '" + pagina + "' (histórico vazio)");
            }
        }
    }
}

