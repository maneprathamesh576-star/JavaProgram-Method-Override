package com.method_override_2;

public class Cow extends Animal{

	private String color;

	public Cow(String name, int age, String color) {
		super(name, age);
		this.color = color;
	}

	public Cow() {
		super();
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
	@Override
	public void acceptData() {
		super.acceptData();
		System.out.println("Enter Cow Color -: ");
		setColor(scanner.nextLine());
	}

	@Override
	public String toString() {
		return super.toString()+" Cow [color=" + color + "]";
	}
	
}
