package chapter05;

public class Method12 {

	
	
	public static void main(String[] args) {
		int sum = (int) add(5, 7);
		double sumDouble = add(3.5, 7.2);

		System.out.println("합계(int): " + sum);
		System.out.println("합계(double): " + sumDouble);

	}
	
	public static int sdd(int a, int b) {
		return a+b;
		
	}
	
	 public static double add(double a, double b) {
	        return a + b;
	    }

}
