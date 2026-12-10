package estudos.collections;

import java.util.Map;
import java.util.TreeMap;

public class TesteTreeMap {

	public static void main(String[] args) {
		 Map<String, Double> produtos = new TreeMap<>();        
	        

	        produtos.put("BR001", 89.90);
	        produtos.put("CL001", 129.90);
	        produtos.put("AN001", 79.90);
	        produtos.put("DX001", 525.90);
	        produtos.put("ET001", 5.90);
	        produtos.put("PU001", 159.90);
	        
	        for (Map.Entry<String, Double> produto : produtos.entrySet()){
				System.out.println(
						"Código: " + produto.getKey()
						+ " | Preço: R$ " + produto.getValue()
				);
			}

	}

}
