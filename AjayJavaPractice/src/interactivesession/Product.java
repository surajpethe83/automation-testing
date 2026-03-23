package interactivesession;
//3. calculate the bill, product have price and qty and calculate total bill
//Class Product--> name, price and Quantity	

public class Product {

	
	String productName;
	int price;
	int qty;
	
	public Product(String productName, int price, int qty) {
		this.productName = productName;
		this.price = price;
		this.qty = qty;
	}
	
	public static  int calculateBill(Product p) {
		return  p.price * p.qty;
	}
}
