package estudos.collections;

import java.util.Map;
import java.util.TreeMap;

public class CatalogoSemijoias {

    public static void main(String[] args) {

        Map<String, Double> produtos = new TreeMap<>();

        // Cadastro
        cadastrarProduto(produtos, "BR003", 89.90);
        cadastrarProduto(produtos, "CL001", 129.90);
        cadastrarProduto(produtos, "AN002", 79.90);
        cadastrarProduto(produtos, "PU001", 159.90);

        // Listagem
        System.out.println("=== CATÁLOGO ===");
        listarProdutos(produtos);

        // Consulta
        consultarProduto(produtos,"BR003");        

        // Atualização
        atualizarPreco(produtos, "BR003", 99.90);        

        // Remoção
        removerProduto(produtos, "AN002");
        
        // Listar acima de 100
        listarProdutosAcimaDe100(produtos);

        System.out.println("\n=== CATÁLOGO ATUALIZADO ===");
        listarProdutos(produtos);
    }

    public static void listarProdutos(
        Map<String, Double> produtos) {

        for (Map.Entry<String, Double> produto
                : produtos.entrySet()) {

            System.out.println(
                "Código: " + produto.getKey()
                + " | Preço: R$ " + produto.getValue()
            );
        }
    }
    
    public static void cadastrarProduto(
            Map<String, Double> produtos,
            String codigo,
            Double valor) {

        if (valor == null || valor <= 0) {
            System.out.println("O preço deve ser maior que zero.");
            return;
        }

        produtos.put(codigo, valor);
    }
    
    public static void consultarProduto(
        Map<String, Double> produtos, String prd){  
    	
    	System.out.println("\n=== CONSULTA ===");

        if (produtos.containsKey(prd)) {
            System.out.println(
                "Preço: R$ " + produtos.get(prd)
            );
        } else {
            System.out.println("Produto não encontrado.");
        }    	
    }
    
    public static void atualizarPreco(
            Map<String, Double> produtos,
            String prd,
            Double valor) {

        if (valor == null || valor <= 0) {
            System.out.println("O preço deve ser maior que zero.");
            return;
        }

        if (produtos.containsKey(prd)) {
            produtos.put(prd, valor);
            System.out.println("Preço atualizado com sucesso!");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }
    
    public static void removerProduto(
            Map<String, Double> produtos,
            String prd) {

        Double removido = produtos.remove(prd);

        if (removido != null) {
            System.out.println("Produto removido com sucesso!");
        } else {
            System.out.println("Produto não encontrado.");
        }
    }
    
    public static void listarProdutosAcimaDe100(Map<String, Double> produtos){
    	System.out.println("\n=== PRODUTOS ACIMA DE 100 ===");
    	for (Map.Entry<String, Double> produto : produtos.entrySet()){
        	double preco = produto.getValue();
        	if (preco > 100.00){
        		System.out.println(
                        "Código: " + produto.getKey()
                        + " | Preço: R$ " + produto.getValue()
                    );
        	}
        }
    }
}
