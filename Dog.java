package com.method_override_2;

public class Dog extends Animal{
	private String color;
	private String breed;
	
	public Dog(String name, int age, String color, String breed) {
		super(name, age);
		this.color = color;
		this.breed = breed;
	}
	public Dog() {
		super();
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getBreed() {
		return breed;
	}

	public void setBreed(String breed) {
		this.breed = breed;
	}
    @Override
	public void acceptData() {
    	super.acceptData();
		System.out.println("Enter Dog Color -: ");
		setColor(scanner.nextLine());
		System.out.println("Enter Dog Breed -: ");
		setBreed(scanner.nextLine());
	}
	@Override
	public String toString() {
		return super.toString()+ " Dog [color=" + color + ", breed=" + breed + "]";
	}
	
}
