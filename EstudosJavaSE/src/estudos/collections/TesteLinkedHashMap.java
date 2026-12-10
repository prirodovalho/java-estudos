package estudos.collections;


import java.util.LinkedHashMap;
import java.util.Map;

public class TesteLinkedHashMap {

    public static void main(String[] args) {

        Map<String, Double> produtos = new LinkedHashMap<>();
        
        

        produtos.put("BR001", 89.90);
        produtos.put("CL001", 129.90);
        produtos.put("AN001", 79.90);
        produtos.put("DX001", 525.90);
        produtos.put("ET001", 5.90);
        produtos.put("PU001", 159.90);
        produtos.put("BR001", 99.90);
        produtos.put("CL001", 139.90);

        System.out.println("Catálogo de semijoias:");

        for (Map.Entry<String, Double> produto : produtos.entrySet()) {

            System.out.println(
                "Código: " + produto.getKey()
                + " | Preço: R$ " + produto.getValue()
            );
        }
        
        System.out.println("\n");
        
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
