package com.method_override_2;

import java.util.Scanner;

public class Payment {
	protected static Scanner scanner=new Scanner(System.in);
	private String customerName;
    private double amount;
    
	public Payment(String customerName, double amount) {
		super();
		this.customerName = customerName;
		this.amount = amount;
	}
	public Payment() {
		super();
	}
	
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public void acceptData() {
		System.out.println("Enter Customer Name -: ");
		setCustomerName(scanner.nextLine());
		System.out.println("Enter Amount -: ");
		setAmount(scanner.nextDouble());
		scanner.nextLine();
	}
	@Override
	public String toString() {
		return "Payment [customerName=" + customerName + ", amount=" + amount + "]";
	}
    

}
