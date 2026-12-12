package shoppingmall;

public class Product 
{
	//Initializing Instance Variables
	private String name;
	private double price;
	private int quantity;
	private String storeName;
	
	//Constructor
	public Product(String name, double price, int quantity, String storeName)
	{
		this.name = name;
		this.price = price;
		this.quantity = quantity;
		this.storeName = storeName;
	}
	
	//Getters
	public String getProductName()
	{
		return this.name;
	}
	
	public double getProductPrice()
	{
		return this.price;
	}
	
	public int getProductQuantity()
	{
		return this.quantity;
	}
	
	public String getStoreName()
	{
		return this.storeName;
	}
	
	//Quantity Changers
	public boolean decreaseQuantity(int amount)
	{
		if (amount > 0 && amount <= this.quantity)
		{
			this.quantity = this.quantity - amount;
			return true;
		}
		else
		{
			return false;
		}
	}
	
	public boolean increaseQuantity(int amount)
	{
		if (amount > 0)
		{
			this.quantity = this.quantity + amount;
			return true;
		}
		else
		{
			return false;
		}
	}
	
	//toString
	@Override
	public String toString()
	{
		return "Product: " + this.name + "\nPrice: $" + this.price + 
				"\nQuantity Available: " + this.quantity + "\nStore: " + 
				this.storeName;
	}
}
