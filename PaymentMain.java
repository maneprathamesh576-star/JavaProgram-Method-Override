package com.method_override_2;

public class PaymentMain {
	public static void main(String[] args) {
		
		DebitCardPayment payment=new DebitCardPayment();
		System.out.println("Debit-Card Payment Deatils -: ");
		payment.acceptData();
		System.out.println(payment);
		
		NetBankingPayment payment2=new NetBankingPayment();
		System.out.println("Net-Banking Payment Deatils -: ");
		payment2.acceptData();
		System.out.println(payment2);
	}

}
