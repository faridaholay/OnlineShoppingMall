package shoppingmall;

import java.util.ArrayList;

public class ShoppingCart 
{
	//Initializing Instance Variables
	private ArrayList<Product> products;
	private ArrayList<Integer> quantities;
	
	//Constructor
	public ShoppingCart()
	{
		this.products = new ArrayList<Product>();
		this.quantities = new ArrayList<Integer>();
	}
	
	//Adder
	public boolean addToCart(Product product, int quantity)
	{
		if (product == null || quantity <= 0 || quantity > 
			product.getProductQuantity())
		{
			return false;
		}
		else
		{
			if (this.products.contains(product))
			{
				int indexOfProduct = this.products.indexOf(product);
				int newQuantity = this.quantities.get(indexOfProduct) + quantity;
				
				if (newQuantity > product.getProductQuantity())
				{
					return false;
				}
				else
				{
					this.quantities.set(indexOfProduct, newQuantity);
					return true;
				}
			}
			else
			{
				this.products.add(product);
				this.quantities.add(quantity);
				return true;
			}
		}
	}
	
	//Remover
	public boolean removeFromCart(Product product, int quantity)
	{
		if (product == null || quantity <= 0 || 
				this.products.indexOf(product) == -1)
		{
			return false;
		}
		else
		{
			int index = this.products.indexOf(product);
			
			if (quantity > this.quantities.get(index))
			{
				return false;
			}
			else if (quantity - this.quantities.get(index) == 0)
			{
				this.products.remove(index);
				this.quantities.remove(index);
				return true;
			}
			else
			{
				this.quantities.set(index, 
						this.quantities.get(index) - quantity);
				return true;
			}
		}
	}
	
	public void clearCart()
	{
		this.products.clear();
		this.quantities.clear();
	}
	
	//Getters
	public double getSubtotal()
	{
		double subtotal = 0;
		
		for (int i = 0; i < this.products.size(); i++)
		{
			subtotal += this.products.get(i).getProductPrice() * 
					this.quantities.get(i);
		}
		
		return subtotal;
	}
	
	public int getCartQuantity(Product product)
	{
		if (product == null || this.products.indexOf(product) == -1)
		{
			return 0;
		}
		else
		{
			return this.quantities.get(this.products.indexOf(product));
		}
	}
	
	//toString
	@Override
	public String toString()
	{
		if (this.products.size() == 0)
		{
			return "Shopping cart is empty";
		}
		else
		{
			String str = "Shopping Cart\n";
			
			for (int i = 0; i < this.products.size(); i++)
			{
				str += this.products.get(i).getProductName() + " - Quantity: " + 
						this.quantities.get(i) + " - Subtotal: $" + 
						this.products.get(i).getProductPrice() * 
						this.quantities.get(i) + "\n";
			}
			
			str += "Cart Subtotal: $" + this.getSubtotal();
			return str;
		}
	}
}
