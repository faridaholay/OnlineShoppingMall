package shoppingmall;

public class JewelryStore extends Store
{
	//Initializing Instance Variables
	private double giftWrappingFee;
	
	//Constructor
	public JewelryStore(String storeName, double giftWrappingFee)
	{
		super(storeName);
		
		if (giftWrappingFee >= 0)
		{
			this.giftWrappingFee = giftWrappingFee;
		}
		else
		{
			this.giftWrappingFee = 0;
		}
	}
	
	//Getters
	public double getGiftWrappingFee()
	{
		return this.giftWrappingFee;
	}
	
	public double getGiftWrappedPrice(String productName)
	{
		Product temp = findProduct(productName);
		
		if (temp == null)
		{
			return -1.0;
		}
		else
		{
			return temp.getProductPrice() + this.giftWrappingFee;
		}
	}
	
	//toString
	@Override
	public String toString()
	{
		return super.toString() + "\nGift Wrapping Fee: $" + 
				this.giftWrappingFee;
	}
}
