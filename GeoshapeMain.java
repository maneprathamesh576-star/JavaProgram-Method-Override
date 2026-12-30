package com.method_override_2;

public class GeoshapeMain {
	public static void main(String[] args) {
		Circle circle=new Circle();
		circle.acceptData();
		System.out.println(circle);
		
		Square square=new Square();
		square.acceptData();
		System.out.println(square);
		
		Rectangle rectangle=new Rectangle();
		rectangle.acceptData();
		System.out.println(rectangle);
		
		Triangle triangle=new Triangle();
		triangle.acceptData();
		System.out.println(triangle);
	}

}
