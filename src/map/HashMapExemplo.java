package map;

import java.util.HashMap;
import java.util.Map;

/**
 * Demonstração prática de HashMap
 * HashMap é uma implementação de Map baseada em tabela hash
 * Características:
 * - Armazena pares chave-valor (key-value)
 * - Não permite chaves duplicadas (valores podem repetir)
 * - Não garante ordem dos elementos
 * - Performance O(1) para operações básicas
 * - Permite uma chave null e múltiplos valores null
 * 
 * @author Prof. Dr. Welington Galvão
 * @course TADS - Programação Orientada a Objetos - UNITINS
 */
public class HashMapExemplo {
    
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DE HASHMAP ===\n");
        
        // 1. Criando um HashMap
        Map<String, Integer> idades = new HashMap<>();
        System.out.println("1. HashMap criado: " + idades);
        System.out.println("   Está vazio? " + idades.isEmpty());
        
        // 2. Adicionando pares chave-valor
        System.out.println("\n2. Adicionando pares chave-valor:");
        idades.put("João", 25);
        idades.put("Maria", 30);
        idades.put("Pedro", 22);
        idades.put("Ana", 28);
        System.out.println("   Map: " + idades);
        System.out.println("   Tamanho: " + idades.size());
        
        // 3. Acessando valores por chave
        System.out.println("\n3. Acessando valores:");
        System.out.println("   Idade de João: " + idades.get("João"));
        System.out.println("   Idade de Maria: " + idades.get("Maria"));
        System.out.println("   Idade de Carlos: " + idades.get("Carlos")); // null (não existe)
        
        // 4. Verificando existência de chaves
        System.out.println("\n4. Verificando existência:");
        System.out.println("   Contém chave 'Pedro'? " + idades.containsKey("Pedro"));
        System.out.println("   Contém chave 'Carlos'? " + idades.containsKey("Carlos"));
        System.out.println("   Contém valor 30? " + idades.containsValue(30));
        System.out.println("   Contém valor 100? " + idades.containsValue(100));
        
        // 5. Atualizando valores
        System.out.println("\n5. Atualizando valor:");
        System.out.println("   Antes: João tem " + idades.get("João") + " anos");
        idades.put("João", 26); // Atualiza (sobrescreve)
        System.out.println("   Depois: João tem " + idades.get("João") + " anos");
        
        // 6. IMPORTANTE: Chaves duplicadas sobrescrevem
        System.out.println("\n6. Tentando adicionar chave duplicada:");
        System.out.println("   Map atual: " + idades);
        Integer valorAntigo = idades.put("Maria", 31); // Sobrescreve
        System.out.println("   put('Maria', 31) retornou o valor antigo: " + valorAntigo);
        System.out.println("   Map atualizado: " + idades);
        
        // 7. Método putIfAbsent (só adiciona se não existir)
        System.out.println("\n7. Usando putIfAbsent:");
        idades.putIfAbsent("Carlos", 35); // Adiciona
        System.out.println("   Adicionou Carlos: " + idades);
        idades.putIfAbsent("Carlos", 40); // Não adiciona (já existe)
        System.out.println("   Tentou atualizar Carlos: " + idades);
        System.out.println("   Carlos continua com: " + idades.get("Carlos"));
        
        // 8. Removendo elementos
        System.out.println("\n8. Removendo elementos:");
        Integer idadeRemovida = idades.remove("Pedro");
        System.out.println("   Removeu Pedro (idade " + idadeRemovida + ")");
        System.out.println("   Map: " + idades);
        
        // 9. Iterando sobre o Map
        System.out.println("\n9. Iterando sobre o HashMap:");
        
        System.out.println("\n   a) Iterando pelas chaves (keySet):");
        for (String nome : idades.keySet()) {
            System.out.println("      " + nome);
        }
        
        System.out.println("\n   b) Iterando pelos valores (values):");
        for (Integer idade : idades.values()) {
            System.out.println("      " + idade + " anos");
        }
        
        System.out.println("\n   c) Iterando pelos pares chave-valor (entrySet):");
        for (Map.Entry<String, Integer> entrada : idades.entrySet()) {
            System.out.println("      " + entrada.getKey() + " -> " + entrada.getValue() + " anos");
        }
        
        System.out.println("\n   d) Usando forEach (Java 8+):");
        idades.forEach((nome, idade) -> 
            System.out.println("      " + nome + " tem " + idade + " anos")
        );
        
        // 10. Métodos úteis
        System.out.println("\n10. Métodos úteis:");
        System.out.println("   getOrDefault:");
        System.out.println("     Idade de 'Ana': " + idades.getOrDefault("Ana", 0));
        System.out.println("     Idade de 'Bruno': " + idades.getOrDefault("Bruno", 0));
        
        // 11. Exemplo prático: Contagem de palavras
        exemploContagemPalavras();
        
        // 12. Exemplo prático: Cadastro de produtos
        exemploCadastroProdutos();
    }
    
    /**
     * Exemplo prático: Contando frequência de palavras
     */
    private static void exemploContagemPalavras() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: CONTAGEM DE PALAVRAS ===\n");
        
        String texto = "java é ótimo java é poderoso python é bom java é multiplataforma";
        String[] palavras = texto.split(" ");
        
        Map<String, Integer> frequencia = new HashMap<>();
        
        System.out.println("Texto: \"" + texto + "\"\n");
        System.out.println("Contando palavras:");
        
        for (String palavra : palavras) {
            // Se a palavra já existe, incrementa; se não, inicia com 1
            frequencia.put(palavra, frequencia.getOrDefault(palavra, 0) + 1);
        }
        
        System.out.println("\nFrequência das palavras:");
        frequencia.forEach((palavra, count) -> 
            System.out.println("  '" + palavra + "' aparece " + count + " vez(es)")
        );
        
        // Encontrando a palavra mais frequente
        String palavraMaisFrequente = null;
        int maxFrequencia = 0;
        
        for (Map.Entry<String, Integer> entrada : frequencia.entrySet()) {
            if (entrada.getValue() > maxFrequencia) {
                maxFrequencia = entrada.getValue();
                palavraMaisFrequente = entrada.getKey();
            }
        }
        
        System.out.println("\nPalavra mais frequente: '" + palavraMaisFrequente + 
                          "' (" + maxFrequencia + " vezes)");
    }
    
    /**
     * Exemplo prático: Sistema de cadastro de produtos
     */
    private static void exemploCadastroProdutos() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: CADASTRO DE PRODUTOS ===\n");
        
        Map<String, Double> produtos = new HashMap<>();
        
        // Cadastrando produtos (código -> preço)
        System.out.println("Cadastrando produtos:");
        produtos.put("PROD001", 29.90);
        System.out.println("  ✓ PROD001 - R$ 29,90");
        
        produtos.put("PROD002", 15.50);
        System.out.println("  ✓ PROD002 - R$ 15,50");
        
        produtos.put("PROD003", 89.99);
        System.out.println("  ✓ PROD003 - R$ 89,99");
        
        produtos.put("PROD004", 45.00);
        System.out.println("  ✓ PROD004 - R$ 45,00");
        
        System.out.println("\nTotal de produtos cadastrados: " + produtos.size());
        
        // Consultando preços
        System.out.println("\nConsultando preços:");
        String[] consultas = {"PROD001", "PROD003", "PROD999"};
        
        for (String codigo : consultas) {
            if (produtos.containsKey(codigo)) {
                System.out.println("  " + codigo + ": R$ " + 
                                  String.format("%.2f", produtos.get(codigo)));
            } else {
                System.out.println("  " + codigo + ": Produto não encontrado!");
            }
        }
        
        // Atualizando preço
        System.out.println("\nAtualizando preço do PROD002:");
        System.out.println("  Preço antigo: R$ " + String.format("%.2f", produtos.get("PROD002")));
        produtos.put("PROD002", 17.90);
        System.out.println("  Preço novo: R$ " + String.format("%.2f", produtos.get("PROD002")));
        
        // Aplicando desconto de 10% em todos os produtos
        System.out.println("\nAplicando desconto de 10% em todos os produtos:");
        produtos.replaceAll((codigo, preco) -> preco * 0.9);
        
        System.out.println("\nProdutos com desconto:");
        produtos.forEach((codigo, preco) -> 
            System.out.println("  " + codigo + ": R$ " + String.format("%.2f", preco))
        );
        
        // Calculando valor total do estoque
        double total = produtos.values().stream().mapToDouble(Double::doubleValue).sum();
        System.out.println("\nValor total do estoque: R$ " + String.format("%.2f", total));
    }
}

