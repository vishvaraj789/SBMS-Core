package com.sbms.util;

public class IdGenerator {
	private static int userId = 1;
	private static int customerId = 1; 
	private static int productId = 1;
	
	public static int getNextUserId() {
		return userId++;
	}
	
	public static int getNextCustomerId() {
		return customerId++;
	}
	
	public static int getNextProductId() {
		return productId++;	
	}
}
