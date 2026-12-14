package shoppingmall;

public class ClothingStore extends Store
{
	//Initializing Instance Variables
	private double shippingFee;
	private double minimumSpendingRequirement;
	
	//Constructor
	public ClothingStore(String storeName, double shippingFee, 
			double minimumSpendingRequirement)
	{
		super(storeName);
		
		if (shippingFee >= 0)
		{
			this.shippingFee = shippingFee;
		}
		else
		{
			this.shippingFee = 0;
		}
		
		if (minimumSpendingRequirement >= 0)
		{
			this.minimumSpendingRequirement = minimumSpendingRequirement;
		}
		else
		{
			this.minimumSpendingRequirement = 0;
		}
	}
	
	//Getters
	public double getMinimumSpendingRequirement()
	{
		return this.minimumSpendingRequirement;
	}
	
	public double getShippingFee(double total)
	{
		if (total < 0)
		{
			return -1.0;
		}
		else if (total >= this.minimumSpendingRequirement)
		{
			return 0;
		}
		else
		{
			return this.shippingFee;
		}
	}
	
	//toString
	@Override
	public String toString()
	{
		return super.toString() + "\nShipping Fee: $" + this.shippingFee + 
				"\nMinimum Spending Requirement: $" + 
				this.minimumSpendingRequirement;
	}
}
