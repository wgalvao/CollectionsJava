package map;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Demonstração prática de LinkedHashMap
 * LinkedHashMap é uma implementação de Map que mantém a ordem de inserção
 * Características:
 * - Armazena pares chave-valor
 * - Não permite chaves duplicadas
 * - MANTÉM a ordem de inserção (diferente do HashMap)
 * - Performance ligeiramente inferior ao HashMap
 * - Útil quando a ordem de iteração importa
 * 
 * @author Prof. Dr. Welington Galvão
 * @course TADS - Programação Orientada a Objetos - UNITINS
 */
public class LinkedHashMapExemplo {
    
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DE LINKEDHASHMAP ===\n");
        
        // 1. Criando um LinkedHashMap
        Map<String, String> capitais = new LinkedHashMap<>();
        System.out.println("1. LinkedHashMap criado: " + capitais);
        
        // 2. Adicionando elementos
        System.out.println("\n2. Adicionando capitais (estado -> capital):");
        capitais.put("TO", "Palmas");
        System.out.println("   Adicionado: TO -> Palmas");
        
        capitais.put("SP", "São Paulo");
        System.out.println("   Adicionado: SP -> São Paulo");
        
        capitais.put("RJ", "Rio de Janeiro");
        System.out.println("   Adicionado: RJ -> Rio de Janeiro");
        
        capitais.put("BA", "Salvador");
        System.out.println("   Adicionado: BA -> Salvador");
        
        capitais.put("MG", "Belo Horizonte");
        System.out.println("   Adicionado: MG -> Belo Horizonte");
        
        // 3. PRINCIPAL DIFERENÇA: Mantém ordem de inserção
        System.out.println("\n3. LinkedHashMap MANTÉM a ordem de inserção:");
        System.out.println("   Map completo: " + capitais);
        
        System.out.println("\n   Iterando (ordem preservada):");
        int i = 1;
        for (Map.Entry<String, String> entrada : capitais.entrySet()) {
            System.out.println("   " + i++ + ". " + entrada.getKey() + " -> " + entrada.getValue());
        }
        
        // 4. Comparação com HashMap
        System.out.println("\n4. COMPARAÇÃO: LinkedHashMap vs HashMap");
        compararComHashMap();
        
        // 5. Atualizando valor não altera a ordem
        System.out.println("\n5. Atualizando valor (ordem não muda):");
        System.out.println("   Antes: " + capitais);
        capitais.put("TO", "Palmas-TO"); // Atualiza valor
        System.out.println("   Depois: " + capitais);
        System.out.println("   ✓ TO continua na primeira posição!");
        
        // 6. Adicionando novo elemento vai para o final
        System.out.println("\n6. Adicionando novo elemento:");
        capitais.put("RS", "Porto Alegre");
        System.out.println("   Map: " + capitais);
        System.out.println("   ✓ RS foi adicionado no final!");
        
        // 7. Removendo e adicionando novamente
        System.out.println("\n7. Removendo e adicionando novamente:");
        capitais.remove("SP");
        System.out.println("   Após remover SP: " + capitais);
        capitais.put("SP", "São Paulo");
        System.out.println("   Após adicionar SP novamente: " + capitais);
        System.out.println("   ✓ SP agora está no final (nova inserção)!");
        
        // 8. Exemplo prático: Histórico de comandos
        exemploHistoricoComandos();
        
        // 9. Exemplo prático: Configurações ordenadas
        exemploConfiguracoes();
        
        // 10. Exemplo prático: Cache LRU
        exemploCacheLRU();
    }
    
    /**
     * Comparação visual entre LinkedHashMap e HashMap
     */
    private static void compararComHashMap() {
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        Map<String, Integer> hashMap = new java.util.HashMap<>();
        
        String[] chaves = {"Cinco", "Um", "Quatro", "Dois", "Três"};
        
        System.out.println("   Adicionando chaves: Cinco, Um, Quatro, Dois, Três");
        
        for (int i = 0; i < chaves.length; i++) {
            linkedHashMap.put(chaves[i], i + 1);
            hashMap.put(chaves[i], i + 1);
        }
        
        System.out.println("\n   LinkedHashMap (ordem de inserção preservada):");
        System.out.print("   ");
        linkedHashMap.forEach((k, v) -> System.out.print(k + " "));
        
        System.out.println("\n\n   HashMap (sem ordem garantida):");
        System.out.print("   ");
        hashMap.forEach((k, v) -> System.out.print(k + " "));
        System.out.println();
        
        System.out.println("\n   CONCLUSÃO: Use LinkedHashMap quando a ordem de inserção importa!");
    }
    
    /**
     * Exemplo prático: Histórico de comandos executados
     */
    private static void exemploHistoricoComandos() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: HISTÓRICO DE COMANDOS ===\n");
        
        Map<Integer, String> historico = new LinkedHashMap<>();
        
        System.out.println("Executando comandos:");
        
        int comandoId = 1;
        historico.put(comandoId++, "ls -la");
        System.out.println("  [1] ls -la");
        
        historico.put(comandoId++, "cd /home");
        System.out.println("  [2] cd /home");
        
        historico.put(comandoId++, "pwd");
        System.out.println("  [3] pwd");
        
        historico.put(comandoId++, "mkdir projeto");
        System.out.println("  [4] mkdir projeto");
        
        historico.put(comandoId++, "git status");
        System.out.println("  [5] git status");
        
        System.out.println("\nHistórico de comandos (em ordem de execução):");
        historico.forEach((id, comando) -> 
            System.out.println("  " + id + ". " + comando)
        );
        
        System.out.println("\nÚltimo comando executado: " + 
                          historico.get(historico.size()));
    }
    
    /**
     * Exemplo prático: Arquivo de configurações
     */
    private static void exemploConfiguracoes() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: CONFIGURAÇÕES DO SISTEMA ===\n");
        
        Map<String, String> config = new LinkedHashMap<>();
        
        System.out.println("Carregando configurações:");
        
        config.put("app.name", "Collections Java");
        config.put("app.version", "1.0.0");
        config.put("app.author", "Prof. Dr. Welington Galvão");
        config.put("db.host", "localhost");
        config.put("db.port", "5432");
        config.put("db.name", "unitins_db");
        config.put("server.port", "8080");
        config.put("server.context", "/api");
        
        System.out.println("\nArquivo de configuração (ordem mantida):");
        System.out.println("----------------------------------------");
        config.forEach((chave, valor) -> 
            System.out.println(chave + " = " + valor)
        );
        System.out.println("----------------------------------------");
        
        System.out.println("\n✓ A ordem das configurações é preservada como no arquivo!");
        
        // Atualizando configuração
        System.out.println("\nAtualizando configuração:");
        System.out.println("  db.host: localhost -> 192.168.1.100");
        config.put("db.host", "192.168.1.100");
        
        System.out.println("\nConfiguração após atualização:");
        System.out.println("  db.host continua na mesma posição: " + config);
    }
    
    /**
     * Exemplo prático: Cache LRU (Least Recently Used)
     * LinkedHashMap com accessOrder = true
     */
    private static void exemploCacheLRU() {
        System.out.println("\n\n=== EXEMPLO PRÁTICO: CACHE LRU ===\n");
        System.out.println("(Least Recently Used - Remove o menos usado recentemente)");
        
        final int CAPACIDADE = 3;
        
        // LinkedHashMap com accessOrder = true (ordena por acesso, não inserção)
        Map<String, String> cache = new LinkedHashMap<String, String>(CAPACIDADE, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                return size() > CAPACIDADE;
            }
        };
        
        System.out.println("\nCapacidade do cache: " + CAPACIDADE + " elementos");
        
        System.out.println("\nAdicionando ao cache:");
        cache.put("1", "Dados A");
        System.out.println("  Adicionado: 1 -> Dados A");
        System.out.println("  Cache: " + cache.keySet());
        
        cache.put("2", "Dados B");
        System.out.println("  Adicionado: 2 -> Dados B");
        System.out.println("  Cache: " + cache.keySet());
        
        cache.put("3", "Dados C");
        System.out.println("  Adicionado: 3 -> Dados C");
        System.out.println("  Cache: " + cache.keySet());
        
        System.out.println("\nCache está cheio! Próxima inserção removerá o menos usado.");
        
        // Acessando o elemento "1" (move para o final)
        System.out.println("\nAcessando elemento '1':");
        cache.get("1");
        System.out.println("  Cache (ordem de acesso): " + cache.keySet());
        System.out.println("  '1' agora é o mais recentemente usado");
        
        // Adicionando novo elemento (remove "2", que é o menos usado)
        System.out.println("\nAdicionando novo elemento '4':");
        cache.put("4", "Dados D");
        System.out.println("  Cache: " + cache.keySet());
        System.out.println("  ✓ Elemento '2' foi removido (menos usado)");
        
        System.out.println("\nCache final: " + cache);
    }
}

