package Model;

import java.time.LocalDateTime;

public class Product {

	private long id;
	private String productName;
	private String category;
	private double price;
	private int quanitity;
	private String supplierName;
	private LocalDateTime date;
	
	
	public void display() {
	    System.out.println("--------------------------------------------------");
	    System.out.printf("%-20s : %d%n", "Product Id", id);
	    System.out.printf("%-20s : %s%n", "Product Name", productName);
	    System.out.printf("%-20s : %s%n", "Product Category", category);
	    System.out.printf("%-20s : %.2f%n", "Product Price", price);
	    System.out.printf("%-20s : %d%n", "Product Quantity", quanitity);
	    System.out.printf("%-20s : %s%n", "Supplier Name", supplierName);
	    System.out.printf("%-20s : %s%n", "Product Date", date);
	    System.out.println("--------------------------------------------------");
	}
	
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQuanitity() {
		return quanitity;
	}
	public void setQuanitity(int quanitity) {
		this.quanitity = quanitity;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	public LocalDateTime getDate() {
		return date;
	}
	public void setDate(LocalDateTime date) {
		this.date = date;
	}
	public Product(long id, String productName, String category, double price, int quanitity, String supplierName,
			LocalDateTime date) {
		super();
		this.id = id;
		this.productName = productName;
		this.category = category;
		this.price = price;
		this.quanitity = quanitity;
		this.supplierName = supplierName;
		this.date = date;
	}
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
