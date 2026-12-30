package com.method_override_2;

public class DebitCardPayment extends Payment{
	private String cardNumber;
    private String bankName;
    
	public DebitCardPayment(String customerName, double amount, String cardNumber, String bankName) {
		super(customerName, amount);
		this.cardNumber = cardNumber;
		this.bankName = bankName;
	}
	public DebitCardPayment() {
		super();
	}
	
	public String getCardNumber() {
		return cardNumber;
	}
	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	@Override
	public void acceptData() {
		super.acceptData();
		System.out.println("Enter Card-Number -: ");
		setCardNumber(scanner.nextLine());
		System.out.println("Enter Bank-Name -: ");
		setBankName(scanner.nextLine());
	}
	@Override
	public String toString() {
		return super.toString()+" DebitCardPayment [cardNumber=" + cardNumber + ", bankName=" + bankName + "]";
	}
    
}
