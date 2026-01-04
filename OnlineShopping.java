package Shop;

import java.util.ArrayList;
import java.util.List;

class Product {
	int id;
	String name;
	double price;
	
	Product(int id, String name, double price)
	{
		this.id=id;
		this.name=name;
		this.price=price;
	}
}

 class Cart{
	 
	 List<Product> cart = new ArrayList<>();
	 
	 public void addProduct(Product p) {
		 cart.add(p);
		 System.out.println(p.name +" is added to the cart");
	 }
	 
	 public double totalBill() {
		 double total = 0;
	        for (Product p : cart)
	            total += p.price;
	        return total;
	 }
	 
 }


public class OnlineShopping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Product p1 = new Product(1,"Bag",500);
		Product p2 = new Product(2,"Pen",100);
		
		Cart cart= new Cart();
		
		cart.addProduct(p1);
		cart.addProduct(p2);
		System.out.println("Total:"+ cart.totalBill());

	}

}
