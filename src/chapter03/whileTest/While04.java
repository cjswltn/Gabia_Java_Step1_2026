package chapter03.whileTest;

import java.util.Scanner;

public class While04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		
		while(true) {
			System.out.print("Java 교과목 점수를 입력: ");
			int scr=scan.nextInt();
			
			
			if(scr<0 || scr >100) {
				 System.out.println("0~100");
				 break;
			}else if(scr >= 60) {
				System.out.println("합격");
				break;
			}else
				System.out.println("불합격");
			break;
		}
		System.out.println("종료");
		
	}

}
