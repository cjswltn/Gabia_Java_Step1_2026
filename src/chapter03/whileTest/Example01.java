package chapter03.whileTest;

import java.util.Scanner;

public class Example01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*사용자가 no를 입력하기 전까지 계속해서 입력 받고 출력 하는 프로그램*/
		
		Scanner scan=new Scanner(System.in);
		
		System.out.println("메세지를 입력");
		System.out.println("종료하려면 no를 입력하세요");
		
		String inputString;
		
		
		do {
			System.out.println(">");
			inputString=scan.nextLine();
			System.out.println("inputString");
			
		}while(!inputString.equals("no"));
		
		
		System.out.println("프로그램 종료");
		
		//===============================
		

	}

}
