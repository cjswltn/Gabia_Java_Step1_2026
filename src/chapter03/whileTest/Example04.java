package chapter03.whileTest;

import java.util.Scanner;

public class Example04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		boolean run=true;
		int balance=0;
		int save=0;
		
		Scanner scan=new Scanner(System.in);
		
		while(run) {
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			
			int menu = Integer.parseInt(scan.nextLine()); // 메뉴 선택
			
			
			
				if (menu == 1) {
					System.out.print("예금액> ");
					 balance += Integer.parseInt(scan.nextLine());
					
					 if (balance <=0) {
						 System.out.print("잔액 부족 ");
					 }else {
						 save +=balance;
					 }
					 
					 
				} else if (menu == 2) { // 출금
	                System.out.print("출금액> ");
	                int amount = Integer.parseInt(scan.nextLine());

	                if (amount <= 0) {
	                    System.out.println("0원 이하 출금 불가");
	                } else if (amount > balance) {
	                    System.out.println("잔액 부족");
	                } else {
	                    balance -= amount;
	                    System.out.println("출금 완료. 잔고> " + balance);
	                }
	                
	                
				}else if(menu == 3) {
					System.out.print("잔고> "+ balance );
					 balance += Integer.parseInt(scan.nextLine());
					
				}else {
					System.out.println("종료");
					break;
				}
					
                    
				
				
			
			
			
			
		}
		

	}

}
