package clinic;

public class Product {

	 int productId;
	    String productName;

	    static int totalProducts = 0;
	    public void displayProductDetails() {
	        System.out.println("Product ID: " + productId + " | Product Name: " + productName);
	    }

	    public static void main(String[] args) {
	        Product prod1 = new Product();
	        prod1.productId = 101;
	        prod1.productName = "Laptop";
	        totalProducts++; 
	        
	        Product prod2 = new Product();
	        prod2.productId = 102;
	        prod2.productName = "Smartphone";
	        totalProducts++; 
	        
	        Product prod3 = new Product();
	        prod3.productId = 103;
	        prod3.productName = "Headphones";
	        totalProducts++; 
	        
	        prod1.displayProductDetails();
	        prod2.displayProductDetails();
	        prod3.displayProductDetails();

	        System.out.println("------------------------------------");
	        System.out.println("Total products created: " + totalProducts);
	    }

}
