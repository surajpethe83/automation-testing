package interactivesession;

import java.util.ArrayList;
import java.util.List;

public class ProductCalculateTotal extends Product {
	
	public static void main(String[] args) {
	
		List<Product> listProd = new ArrayList<Product>();
		int total=0;
		
		Product prod1 = new Product("Red Dal", 100, 2); //200
		Product prod2 = new Product("Rice", 50, 10); // 500
		Product prod3 = new Product("wheat", 200, 10); // 2000
		
		listProd.add(prod1);
		listProd.add(prod2);
		listProd.add(prod3);
		
		for(Product p : listProd) {
		total = total + calculateBill(p);
		}
		
		System.out.println("Total Bill is "+ total);
	}

	
}
