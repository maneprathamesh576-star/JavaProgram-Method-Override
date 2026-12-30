package com.method_override_2;

import java.util.Scanner;

public class Animal {
	protected static Scanner scanner=new Scanner(System.in);
	
	private String name;
	private int age;
	
	public Animal(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	public Animal() {
		super();
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public void acceptData() {
		System.out.println("Enter Animal Name -: ");
		setName(scanner.nextLine());
		System.out.println("Enter Animal Age -: ");
		setAge(scanner.nextInt());
		scanner.nextLine();
	}
	@Override
	public String toString() {
		return "Animal [name=" + name + ", age=" + age + "]";
	}
	

}
