package com.method_override_2;

public class AnimalMain {
	public static void main(String[] args) {
		
		Dog dog=new Dog();
		System.out.println("dog Details -: ");
		dog.acceptData();
		System.out.println(dog);
		System.out.println("-------------------------------------------------");
		
		Tiger tiger=new Tiger();
		System.out.println("Tiger Details -: ");
		tiger.acceptData();
		System.out.println(tiger);
		System.out.println("-------------------------------------------------");
		
		Cow cow=new Cow();
		System.out.println("Cow Details -: ");
		cow.acceptData();
		System.out.println(cow);
		System.out.println("-------------------------------------------------");
	}

}
