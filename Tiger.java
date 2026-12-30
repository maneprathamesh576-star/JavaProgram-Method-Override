package com.method_override_2;

public class Tiger extends Animal{
	private String foodType;

	public Tiger(String name, int age, String foodType) {
		super(name, age);
		this.foodType = foodType;
	}
	public Tiger() {
		super();
	}

	public String getFoodType() {
		return foodType;
	}
	public void setFoodType(String foodType) {
		this.foodType = foodType;
	}
	@Override
	public void acceptData() {
		super.acceptData();
		System.out.println("Enter Tiger Food-Type -: ");
		setFoodType(scanner.nextLine());
	}
	@Override
	public String toString() {
		return super.toString()+" Tiger [foodType=" + foodType + "]";
	}	
}
