package com.method_override_2;

public class Circle extends GeoShape{
	private double radius;
	private double area;
	
	public Circle(String color, double radius, double area) {
		super(color);
		this.radius = radius;
		this.area = area;
	}
	public Circle() {
		super();
	}

	public double getRadius() {
		return radius;
	}
	public void setRadius(double radius) {
		this.radius = radius;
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
		System.out.println("Enter Circle Radius -: ");
		setRadius(scanner.nextDouble());
	}
	@Override
	public String toString() {
		return super.toString()+"  Circle [radius=" + radius + ", area of cicrle=" + 3.14*radius*radius + "]";
	}
	
}
