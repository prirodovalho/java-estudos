package estudos.collections;

import java.util.HashMap;
import java.util.Map;

public class TesteHashMap {

	public static void main(String[] args) {
		Map<String, Double> produtos = new HashMap<>();
		
		produtos.put("BR001", 89.90);
		produtos.put("CL001", 129.90);
		produtos.put("AN001", 79.90);
		produtos.put("DX001", 525.90);
		produtos.put("ET001", 5.90);
		
		
		System.out.println("Catálogo de produtos:");
		
		for (Map.Entry<String, Double> produto : produtos.entrySet()){
			System.out.println(
					"Código: " + produto.getKey()
					+ " | Preço: R$ " + produto.getValue()
			);
		}
		
		System.out.println("\nPreço do produto BR001:");
		System.out.println(produtos.get("BR001"));
		
		System.out.println("\nConsultando o preço do produto CL001:");
		System.out.println(produtos.get("CL001"));
		
		System.out.println("\nAlterando valor do produto BR001:");
		produtos.put("BR001", 99.90);
		System.out.println(produtos.get("BR001"));
		
		System.out.println("\nRemovendo o AN001 do catálogo.");
		

		Double removido = produtos.remove("AN001");

		if (removido != null) {
		    System.out.println("Produto removido com sucesso!");
		} else {
		    System.out.println("Produto não encontrado.");
		}	
		
		
		for (Map.Entry<String, Double> produto : produtos.entrySet()){						
			System.out.println(
					"Código: " + produto.getKey()
					+ " | Preço: R$ " + produto.getValue()
			);
			
		}
		
		if (produtos.containsKey("DX001")){
				System.out.println("\nExiste o produto DX001");
		}else{
				System.out.println("\nNão existe o produto DX001");
			
		}
		
		if (produtos.containsValue(129.90)){
			System.out.println("\nExiste produto com 129.90");
		}else{
			System.out.println("\nNão existe produto com 129.90");
			
		}
		
		System.out.println("\nQuantidade de produtos cadastrados: " + produtos.size());
		
		Double vexiste = produtos.get("ZZ001");
		if (vexiste != null){
			System.out.println("Produto encontrado!");
		} else {
		    System.out.println("Produto não encontrado!");
		}
	}

}
