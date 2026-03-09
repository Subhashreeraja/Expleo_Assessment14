package oops_assess;

/**
 * This question is based on abstraction
 */

abstract class Product {
	int productId;
	String productName;
	double price;

	Product(int productId, String productName, double price) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
	}

	public int getProductId() {
		return productId;
	}

	public String getProductName() {
		return productName;
	}

	public double getPrice() {
		return price;
	}

	abstract void displayInfo();

}

class Electronic extends Product {
	int warrantyPeriod;

	Electronic(int productId, String productName, double price, int warrantyPeriod) {
		super(productId, productName, price);
		this.warrantyPeriod = warrantyPeriod;
	}

	public int getWarrantyPeriod() {
		return warrantyPeriod;
	}

	void displayInfo() {
		System.out.println("ELECTRONIC PRODUCT INFORMATION:");
		System.out.println("Productid : " + getProductId());
		System.out.println("ProductName : " + getProductName());
		System.out.println("Price : $" + getPrice());
		System.out.println("Warranty Period : " + warrantyPeriod + " Months");
	}
}

class Clothing extends Product {
	String size;
	String material;

	Clothing(int productId, String productName, double price, String size, String material) {
		super(productId, productName, price);
		this.size = size;
		this.material = material;
	}

	String getSize() {
		return size;
	}

	String getMaterial() {
		return material;
	}

	@Override
	void displayInfo() {
		System.out.println("CLOTHING PRODUCT INFORMATION:");
		System.out.println("Productid : " + getProductId());
		System.out.println("ProductName : " + getProductName());
		System.out.println("Price : $" + getPrice());
		System.out.println("Size : " + size);
		System.out.println("Material : " + material);
	}
}

public class ques2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Electronic e1 = new Electronic(201, "Laptop", 1200.0, 12);
		Clothing c1 = new Clothing(301, "T-Shirt", 25.0, "M", "Cotton");

		e1.displayInfo();
		System.out.println();
		c1.displayInfo();
	}

}
