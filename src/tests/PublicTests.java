package tests;

import static org.junit.Assert.*;

import org.junit.Test;

import shoppingmall.Product;

public class PublicTests 
{
	@Test
	public void testProductConstructor() 
	{
		Product sneakers = new Product("Sneakers", 65.00, 10, "Burlington");
		
		assertEquals("Sneakers", sneakers.getProductName());
		assertEquals(65.00, sneakers.getProductPrice(), 0.001);
		assertEquals(10, sneakers.getProductQuantity());
		assertEquals("Burlington", sneakers.getStoreName());
	}
	
	@Test
	public void testDecreaseQuantity()
	{
		Product sneakers = new Product("Sneakers", 65.00, 10, "Burlington");
		
		assertTrue(sneakers.decreaseQuantity(3));
		assertEquals(7, sneakers.getProductQuantity());
	}
	
	@Test
	public void testInvalidDecreaseQuantity()
	{
		Product sneakers = new Product("Sneakers", 65.00, 10, "Burlington");
		
		assertFalse(sneakers.decreaseQuantity(15));
		assertEquals(10, sneakers.getProductQuantity());
		
		assertFalse(sneakers.decreaseQuantity(-10));
		assertEquals(10, sneakers.getProductQuantity());
	}
	
	@Test
	public void testIncreaseQuantity()
	{
		Product sneakers = new Product("Sneakers", 65.00, 10, "Burlington");
		
		assertTrue(sneakers.increaseQuantity(3));
		assertEquals(13, sneakers.getProductQuantity());
	}
	
	@Test
	public void testInvalidIncreaseQuantity()
	{
		Product sneakers = new Product("Sneakers", 65.00, 10, "Burlington");
		
		assertFalse(sneakers.increaseQuantity(0));
		assertEquals(10, sneakers.getProductQuantity());
		
		assertFalse(sneakers.increaseQuantity(-10));
		assertEquals(10, sneakers.getProductQuantity());
	}
	
	@Test
	public void testToString()
	{
		Product sneakers = new Product("Sneakers", 65.00, 10, "Burlington");
		
		String expected = "Product: Sneakers\nPrice: $65.0\n"
				+ "Quantity Available: 10\nStore: Burlington";
		
		assertEquals(expected, sneakers.toString());
	}
}
