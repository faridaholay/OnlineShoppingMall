package tests;

import static org.junit.Assert.*;

import org.junit.Test;

import shoppingmall.Product;
import shoppingmall.Store;
import shoppingmall.ShoeStore;

public class PublicTests 
{
	//Product Tests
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
	public void testProductToString()
	{
		Product sneakers = new Product("Sneakers", 65.00, 10, "Burlington");
		
		String expected = "Product: Sneakers\nPrice: $65.0\n"
				+ "Quantity Available: 10\nStore: Burlington";
		
		assertEquals(expected, sneakers.toString());
	}
	
	
	
	//Store Tests
	@Test
	public void testStoreConstructor()
	{
		Store store = new Store("Burlington");
		
		assertEquals("Burlington", store.getStoreName());
		assertEquals("No products available", store.getInventory());
	}
	
	@Test
	public void testAddProduct()
	{
		Store store = new Store("Burlington");
		Product sneakers = new Product("Sneakers", 65.00, 10, "Burlington");
		
		assertTrue(store.addProduct(sneakers));
		assertEquals(sneakers, store.findProduct("Sneakers"));
	}
	
	@Test
	public void testInvalidAddProduct()
	{
		Store store = new Store("Burlington");
		
		assertFalse(store.addProduct(null));
		
		Product sneakers = new Product("Sneakers", 65.00, 10, "Macy's");
		
		assertFalse(store.addProduct(sneakers));
		
		assertEquals("No products available", store.getInventory());
	}
	
	@Test
	public void testFindProduct()
	{
		Store store = new Store("Burlington");
		Product sneakers = new Product("Sneakers", 65.00, 10, "Burlington");
		store.addProduct(sneakers);
		
		assertNull(store.findProduct("Fanny pack"));
	}
	
	@Test
	public void testGetInventory()
	{
		Store store = new Store("Burlington");
		Product sneakers = new Product("Sneakers", 65.00, 10, "Burlington");
		store.addProduct(sneakers);
		String expected = "Inventory for Burlington\n\n" + sneakers.toString();
		
		assertEquals(expected, store.getInventory());
	}
	
	@Test
	public void testStoreToString()
	{
		Store store = new Store("Burlington");
		Product sneakers = new Product("Sneakers", 65.00, 10, "Burlington");
		store.addProduct(sneakers);
		String expected = "Store: Burlington\nNumber of Products: 1";
		
		assertEquals(expected, store.toString());
	}
	
	
	
	//ShoeStore Tests
	@Test
	public void testShoeStoreConstructor()
	{
		ShoeStore store = new ShoeStore("Foot Locker", 20.0);
		
		assertEquals("Foot Locker", store.getStoreName());
		assertEquals(20.0, store.getDiscountPercentage(), 0.001);
		assertEquals("No products available", store.getInventory());
	}
	
	@Test
	public void testInvalidDiscountPercentage()
	{
		ShoeStore store1 = new ShoeStore("Foot Locker", -20.0);
		
		assertEquals(0.0, store1.getDiscountPercentage(), 0.001);
		
		ShoeStore store2 = new ShoeStore("Foot Locker", 120.0);
		
		assertEquals(0.0, store2.getDiscountPercentage(), 0.001);
	}
	
	@Test
	public void testGetDiscountedPrice()
	{
		ShoeStore store = new ShoeStore("Foot Locker", 20.0);
		Product sneakers = new Product("Sneakers", 65.00, 10, "Foot Locker");
		store.addProduct(sneakers);
		
		assertEquals(52.0, store.getDiscountedPrice("Sneakers"), 0.001);
	}
	
	@Test
	public void testInvalidGetDiscountedPrice()
	{
		ShoeStore store = new ShoeStore("Foot Locker", 20.0);
		Product sneakers = new Product("Sneakers", 65.00, 10, "Foot Locker");
		store.addProduct(sneakers);
		
		assertEquals(-1.0, store.getDiscountedPrice("Sandals"), 0.001);
	}
	
	@Test
	public void testShoeStoreToString()
	{
		ShoeStore store = new ShoeStore("Foot Locker", 20.0);
		Product sneakers = new Product("Sneakers", 65.00, 10, "Foot Locker");
		store.addProduct(sneakers);
		String expected = "Store: Foot Locker\nNumber of Products: 1\n"
				+ "Discount Percentage: 20.0%";
		
		assertEquals(expected, store.toString());
	}
}
