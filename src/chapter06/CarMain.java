package chapter06;

public class CarMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Car04 myCar = new Car04();
		
		System.out.println(myCar.company);
		System.out.println(myCar.model);
		System.out.println(myCar.color);
		System.out.println(myCar.maxSpeed);
		System.out.println(myCar.speed);
		
		myCar.speed=60;
		System.out.println(myCar.speed);
		
	}

}
