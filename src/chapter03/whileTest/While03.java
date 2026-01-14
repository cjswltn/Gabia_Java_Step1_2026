package chapter03.whileTest;

public class While03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1부터 100까지의 합
		int num=1;
		int sum = 0;
		
		while(num<=100) {
			
			sum+=num;
			num++;
		}
		System.out.println("합: "+ sum);

	}

}
