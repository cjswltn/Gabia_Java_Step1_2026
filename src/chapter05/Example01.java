package chapter05;

public class Example01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Example01 rectang01 = new Example01();
		double area1 = rectang01.calculateArea(5.0, 3.0);
        double area2 = rectang01.calculateArea(4);

		System.out.println("직사각형 넓이: " + area1);
        System.out.println("정사각형 넓이: " + area2);

	}
	
	public double calculateArea(double width, double height) {
        return width * height;
    }
	public double calculateArea(double side) {
        return side * side;
    }


}
