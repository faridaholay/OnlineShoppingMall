package tests;

import static org.junit.Assert.*;

import org.junit.Test;

import shoppingmall.Product;
import shoppingmall.Store;
import shoppingmall.ShoeStore;
import shoppingmall.JewelryStore;
import shoppingmall.ClothingStore;
import shoppingmall.ShoppingCart;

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
	
	
	
	//JewelryStore Tests
	@Test
	public void testJewelryStoreConstructor()
	{
		JewelryStore store = new JewelryStore("Pandora", 5.0);
		
		assertEquals("Pandora", store.getStoreName());
		assertEquals(5.0, store.getGiftWrappingFee(), 0.001);
		assertEquals("No products available", store.getInventory());
	}
	
	@Test
	public void testInvalidGiftWrappingFee()
	{
		JewelryStore store = new JewelryStore("Pandora", -5.0);
		
		assertEquals(0.0, store.getGiftWrappingFee(), 0.001);
	}
	
	@Test
	public void testGetGiftWrappedPrice()
	{
		JewelryStore store = new JewelryStore("Pandora", 5.0);
		Product bracelet = new Product("Bracelet", 65.00, 10, "Pandora");
		store.addProduct(bracelet);
		
		assertEquals(70.0, store.getGiftWrappedPrice("Bracelet"), 0.001);
	}
	
	@Test
	public void testInvalidGetGiftWrappedPrice()
	{
		JewelryStore store = new JewelryStore("Pandora", 5.0);
		Product bracelet = new Product("Bracelet", 65.00, 10, "Pandora");
		store.addProduct(bracelet);
		
		assertEquals(-1.0, store.getGiftWrappedPrice("Necklace"), 0.001);
	}
	
	@Test
	public void testJewelryStoreToString()
	{
		JewelryStore store = new JewelryStore("Pandora", 5.0);
		Product bracelet = new Product("Bracelet", 65.00, 10, "Pandora");
		store.addProduct(bracelet);
		String expected = "Store: Pandora\nNumber of Products: 1\n"
				+ "Gift Wrapping Fee: $5.0";
		
		assertEquals(expected, store.toString());
	}
	
	
	
	//ClothingStore Tests
	@Test
	public void testClothingStoreConstructor()
	{
		ClothingStore store = new ClothingStore("H&M", 4.99, 50.0);
		
		assertEquals("H&M", store.getStoreName());
		assertEquals(4.99, store.getShippingFee(0.0), 0.001);
		assertEquals(50.0, store.getMinimumSpendingRequirement(), 0.001);
		assertEquals("No products available", store.getInventory());
	}
	
	@Test
	public void testInvalidClothingStoreConstructor()
	{
		ClothingStore store1 = new ClothingStore("H&M", -4.99, 50.0);
		ClothingStore store2 = new ClothingStore("H&M", 4.99, -50.0);
		
		assertEquals("H&M", store1.getStoreName());
		assertEquals(0.0, store1.getShippingFee(0.0), 0.001);
		assertEquals(50.0, store1.getMinimumSpendingRequirement(), 0.001);
		assertEquals(0.0, store2.getMinimumSpendingRequirement(), 0.001);
		assertEquals("No products available", store1.getInventory());
	}
	
	@Test
	public void testGetShippingFee()
	{
		ClothingStore store = new ClothingStore("H&M", 4.99, 50.0);
		
		assertEquals(4.99, store.getShippingFee(30.0), 0.001);
	}
	
	@Test
	public void testInvalidGetShippingFee()
	{
		ClothingStore store = new ClothingStore("H&M", 4.99, 50.0);
		
		assertEquals(-1.0, store.getShippingFee(-30.0), 0.001);
	}
	
	@Test
	public void testFreeShipping()
	{
		ClothingStore store = new ClothingStore("H&M", 4.99, 50.0);
		
		assertEquals(0.0, store.getShippingFee(50.0), 0.001);
		assertEquals(0.0, store.getShippingFee(75.0), 0.001);
	}
	
	@Test
	public void testClothingStoreToString()
	{
		ClothingStore store = new ClothingStore("H&M", 4.99, 50.0);
		Product jacket = new Product("Jacket", 65.00, 10, "H&M");
		store.addProduct(jacket);
		String expected = "Store: H&M\nNumber of Products: 1\n"
				+ "Shipping Fee: $4.99\nMinimum Spending Requirement: $50.0";
		
		assertEquals(expected, store.toString());
	}
	
	
	
	//ShoppingCart Tests
	@Test
	public void testShoppingCartConstructor()
	{
		ShoppingCart cart = new ShoppingCart();
		
		assertEquals(0.0, cart.getSubtotal(), 0.001);
		assertEquals("Shopping cart is empty", cart.toString());
		assertEquals(0, cart.getCartQuantity(null));
	}
	
	@Test
	public void testAddToCart()
	{
		ShoppingCart cart = new ShoppingCart();
		Product sneakers = new Product("Sneakers", 65.00, 10, "Foot Locker");
		
		assertTrue(cart.addToCart(sneakers, 2));
		assertEquals(2, cart.getCartQuantity(sneakers));
		assertEquals(130.0, cart.getSubtotal(), 0.001);
		assertEquals(10, sneakers.getProductQuantity());
	}
	
	@Test
	public void testInvalidAddToCart()
	{
		ShoppingCart cart = new ShoppingCart();
		Product sneakers = new Product("Sneakers", 65.00, 10, "Foot Locker");
		
		assertFalse(cart.addToCart(null, 2));
		assertFalse(cart.addToCart(sneakers, 0));
		assertFalse(cart.addToCart(sneakers, -2));
		assertFalse(cart.addToCart(sneakers, 11));
		assertTrue(cart.addToCart(sneakers, 7));
		assertFalse(cart.addToCart(sneakers, 4));
		assertEquals(7, cart.getCartQuantity(sneakers));
		assertEquals(10, sneakers.getProductQuantity());
	}
	
	@Test
	public void testRemoveFromCart()
	{
		ShoppingCart cart = new ShoppingCart();
		Product sneakers = new Product("Sneakers", 65.00, 10, "Foot Locker");
		
		assertTrue(cart.addToCart(sneakers, 5));
		assertTrue(cart.removeFromCart(sneakers, 2));
		assertEquals(3, cart.getCartQuantity(sneakers));
		assertEquals(195.0, cart.getSubtotal(), 0.001);
		assertEquals(10, sneakers.getProductQuantity());
	}
	
	@Test
	public void testInvalidRemoveFromCart()
	{
		ShoppingCart cart = new ShoppingCart();
		Product sneakers = new Product("Sneakers", 65.00, 10, "Foot Locker");
		Product bracelet = new Product("Bracelet", 65.00, 10, "Pandora");
		cart.addToCart(sneakers, 5);
		
		assertFalse(cart.removeFromCart(null, 2));
		assertFalse(cart.removeFromCart(sneakers, 0));
		assertFalse(cart.removeFromCart(sneakers, -2));
		assertFalse(cart.removeFromCart(bracelet, 1));
		assertFalse(cart.removeFromCart(sneakers, 6));
		assertEquals(5, cart.getCartQuantity(sneakers));
		assertEquals(325.0, cart.getSubtotal(), 0.001);
		assertEquals(10, sneakers.getProductQuantity());
	}
	
	@Test
	public void testRemoveEntireProduct()
	{
		ShoppingCart cart = new ShoppingCart();
		Product sneakers = new Product("Sneakers", 65.00, 10, "Foot Locker");
		
		assertTrue(cart.addToCart(sneakers, 5));
		assertTrue(cart.removeFromCart(sneakers, 5));
		assertEquals(0, cart.getCartQuantity(sneakers));
		assertEquals(0.0, cart.getSubtotal(), 0.001);
		assertEquals("Shopping cart is empty", cart.toString());
		assertEquals(10, sneakers.getProductQuantity());
	}
	
	@Test
	public void testAddExistingProduct()
	{
		ShoppingCart cart = new ShoppingCart();
		Product sneakers = new Product("Sneakers", 65.00, 10, "Foot Locker");
		
		assertTrue(cart.addToCart(sneakers, 2));
		assertTrue(cart.addToCart(sneakers, 3));
		assertEquals(5, cart.getCartQuantity(sneakers));
		assertEquals(325.0, cart.getSubtotal(), 0.001);
		assertEquals(10, sneakers.getProductQuantity());
	}
	
	@Test
	public void testClearCart()
	{
		ShoppingCart cart = new ShoppingCart();
		Product sneakers = new Product("Sneakers", 65.00, 10, "Foot Locker");
		Product bracelet = new Product("Bracelet", 30.00, 10, "Pandora");
		
		assertTrue(cart.addToCart(sneakers, 2));
		assertTrue(cart.addToCart(bracelet, 3));
		assertEquals(220.0, cart.getSubtotal(), 0.001);
		
		cart.clearCart();
		
		assertEquals("Shopping cart is empty", cart.toString());
		assertEquals(0, cart.getCartQuantity(sneakers));
		assertEquals(0, cart.getCartQuantity(bracelet));
		assertEquals(0.0, cart.getSubtotal(), 0.001);
	}
	
	@Test
	public void testShoppingCartToString()
	{
		ShoppingCart cart = new ShoppingCart();
		
		assertEquals("Shopping cart is empty", cart.toString());
		
		Product sneakers = new Product("Sneakers", 65.00, 10, "Foot Locker");
		cart.addToCart(sneakers, 5);
		String expected = "Shopping Cart\nSneakers - Quantity: 5 - Subtotal: "
				+ "$325.0\nCart Subtotal: $325.0";
		
		assertEquals(expected, cart.toString());
	}
}
