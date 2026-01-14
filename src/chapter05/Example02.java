package chapter05;

public class Example02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Example02 result = new Example02();
		
		int num1=10;
		int num2=20;
		//반환 값 있는 메서드
		int result = sum(num1, num2);
		System.out.println("반환값: " + result);
		
		//반환값 없는 메서드
		total(num1,num2);

	}
	 public static int sum (int a, int b) {
	     int hap=a+b;   
		 return hap;
	    }
	 
	 public static void total() {
		
	}

}
