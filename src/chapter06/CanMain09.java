package chapter06;

import java.util.Scanner;

public class CanMain09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		int money=0;
		
		//음료준비
		Vending ven = new Vending();
		
		//준비 완료
		ven.init();
		
		//돈 투입
		System.out.println("돈 투입");
		money = Integer.parseInt(scan.nextLine());
		
		//사용가능 한 음료만 출력
		ven.showCans(money);
		System.out.println("======================");
		
		//선택한 음료만 출력
		System.out.println("음료");
		String select = scan.nextLine();

		ven.outCan(select);
	}

}
