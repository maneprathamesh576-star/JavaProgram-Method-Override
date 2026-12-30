package com.method_override_2;

public class NetBankingPayment extends Payment{
	private String accountHolder;
    private String bankName;
    
	public NetBankingPayment(String customerName, double amount, String accountHolder, String bankName) {
		super(customerName, amount);
		this.accountHolder = accountHolder;
		this.bankName = bankName;
	}
	public NetBankingPayment() {
		super();
	}
	
	public String getAccountHolder() {
		return accountHolder;
	}
	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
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
		System.out.println("Enter Account-Holder -: ");
		setAccountHolder(scanner.nextLine());
		System.out.println("Enter Bank-Name -: ");
		setBankName(scanner.nextLine());
	}
	@Override
	public String toString() {
		return super.toString()+" NetBankingPayment [accountHolder=" + accountHolder + ", bankName=" + bankName + "]";
	}
    
}
