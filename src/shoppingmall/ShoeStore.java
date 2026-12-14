package shoppingmall;

public class ShoeStore extends Store
{
	//Initializing Instance Variables
	private double discountPercentage;
	
	//Constructor
	public ShoeStore(String storename, double discountPercentage)
	{
		super(storename);
		
		if (discountPercentage >= 0 && discountPercentage <= 100)
		{
			this.discountPercentage = discountPercentage;
		}
	}
	
	//Getters
	public double getDiscountPercentage()
	{
		return this.discountPercentage;
	}
	
	public double getDiscountedPrice(String productName)
	{
		Product temp = findProduct(productName);
		
		if (temp == null)
		{
			return -1.0;
		}
		else
		{
			return temp.getProductPrice() - this.discountPercentage / 100 * 
					(temp.getProductPrice());
		}
	}
	
	//toString
	@Override
	public String toString()
	{
		return super.toString() + "\nDiscount Percentage: " + 
				this.discountPercentage + "%";
	}
}
