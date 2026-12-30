package com.method_override_2;

public class Rectangle extends GeoShape{
	private double length,breadth;
	private double area;
	
	public Rectangle(String color, double length, double breadth, double area) {
		super(color);
		this.length = length;
		this.breadth = breadth;
		this.area = area;
	}
	public Rectangle() {
		super();
	}

	public double getLength() {
		return length;
	}
	public void setLength(double length) {
		this.length = length;
	}

	public double getBreadth() {
		return breadth;
	}
	public void setBreadth(double breadth) {
		this.breadth = breadth;
	}
	public double getArea() {
		return area;
	}
	public void setArea(double area) {
		this.area = area;
	}
	@Override
	public void acceptData() {
		super.acceptData();
		System.out.println("Enter Rectangle of length & breadth -: ");
		setLength(scanner.nextDouble());
		setBreadth(scanner.nextDouble());
	}

	@Override
	public String toString() {
		return super.toString()+" Rectangle [length=" + length + ", breadth=" + breadth + ", area of rectangle=" + length*breadth + "]";
	}
	
}
