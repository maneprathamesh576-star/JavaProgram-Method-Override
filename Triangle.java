package com.method_override_2;

public class Triangle extends GeoShape{
	private double base,height;
	private double area;
	
	public Triangle(String color, double base, double height, double area) {
		super(color);
		this.base = base;
		this.height = height;
		this.area = area;
	}
	public Triangle() {
		super();
	}
	
	public double getBase() {
		return base;
	}
	public void setBase(double base) {
		this.base = base;
	}
	public double getHeight() {
		return height;
	}
	public void setHeight(double height) {
		this.height = height;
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
		System.out.println("Enter Trinagle Base & Height -: ");
		setBase(scanner.nextDouble());
		setHeight(scanner.nextDouble());
	}
	@Override
	public String toString() {
		return super.toString()+" Triangle [base=" + base + ", height=" + height + ", area=" + 0.5*base*height+ "]";
	}
	
}
