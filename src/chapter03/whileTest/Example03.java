package chapter03.whileTest;

import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		boolean run=true;
		int balance=0;
		
		Scanner scan=new Scanner(System.in);
		
		while(run) {
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			
			int menu = Integer.parseInt(scan.nextLine()); // 메뉴 선택
			
			switch (menu) {
			
				case 1:
					System.out.print("예금액> ");
					balance += Integer.parseInt(scan.nextLine());
                    break;
                    
				case 2:
					System.out.print("출금액> ");
					balance -= Integer.parseInt(scan.nextLine());
                    break;
				
				case 3:
					System.out.println("잔고> "+ balance );
                    break;
                    
				case 4:
					run = false;
					System.out.println("종료");
                    break;
                    
				default:
                    System.out.println("잘못된 선택입니다.");
				
			
			
			
			}
		}
		

	}

}
