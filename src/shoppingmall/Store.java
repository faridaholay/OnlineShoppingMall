package shoppingmall;

import java.util.ArrayList;

public class Store 
{
	//Initializing Instance Variables
	private String storeName;
	private ArrayList<Product> inventory;
	
	//Constructor
	public Store(String storeName)
	{
		this.storeName = storeName;
		this.inventory = new ArrayList<Product>();
	}
	
	//Getters
	public String getStoreName()
	{
		return this.storeName;
	}
	
	public String getInventory()
	{
		if (this.inventory.size() == 0)
		{
			return "No products available";
		}
		String inv = "Inventory for " + this.storeName + "\n";
		
		for (int i = 0; i < inventory.size(); i++)
		{
			inv += "\n" + inventory.get(i).toString() + "\n";
		}
		return inv.substring(0, inv.length() - 1);
	}
	
	//Adders
	public boolean addProduct(Product product)
	{
		if (product == null || !(product.getStoreName().equals(this.storeName)))
		{
			return false;
		}
		inventory.add(product);
		return true;
	}
	
	//Finder
	public Product findProduct(String productName)
	{
		for (int i = 0; i < inventory.size(); i++)
		{
			if (inventory.get(i).getProductName().equals(productName))
			{
				return inventory.get(i);
			}
		}
		return null;
	}
	
	//toString
	@Override
	public String toString()
	{
		return "Store: " + this.storeName + "\nNumber of Products: " + 
				this.inventory.size();
	}
}
