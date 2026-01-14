package chapter04;

public class Args01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//배열
		int number[]=new int[5];
		
		number[0]=10;
		number[1]=20;
		number[2]=30;
		number[3]=40;
		number[4]=50;
		
		int len=number.length;
		System.out.print("갯수"+len);
		System.out.println();
		
		for(int i=0;i<number.length;i++) {
			System.out.println(i+"번 첨자의 요소: " + number[i]);
			
		}

	}

}
