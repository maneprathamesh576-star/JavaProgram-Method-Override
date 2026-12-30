package com.method_override_2;

public class Square extends GeoShape{
	private double side;
	private double area;
	
	public Square(String color, double side, double area) {
		super(color);
		this.side = side;
		this.area = area;
	}
	public Square() {
		super();
	}
	
	public double getSide() {
		return side;
	}
	public void setSide(double side) {
		this.side = side;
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
		System.out.println("Enter Square of Side -: ");
		setSide(scanner.nextDouble());
	}
	@Override
	public String toString() {
		return super.toString()+" Square [side=" + side + ", area of square=" + side*side + "]";
	}
	

}
