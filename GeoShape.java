package com.method_override_2;

import java.util.Scanner;

public class GeoShape {
	protected static Scanner scanner=new Scanner(System.in);
	
	private String color;

	public GeoShape(String color) {
		super();
		this.color = color;
	}

	public GeoShape() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
	public void acceptData() {
		System.out.println("Enter GeoShape Color -: ");
		setColor(scanner.nextLine());
		scanner.nextLine();
	}

	@Override
	public String toString() {
		return "GeoShape [color=" + color + "]";
	}
	

}
