package chapter03.whileTest;

import java.util.Scanner;

public class Example07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		boolean run = true;
		int choice, count, temperature, size;
		String menu; 
		int totalPrice = 0;
		
		while(run) {
			System.out.println("         ☕ 스마트 카페 주문 시스템 ☕         ");
			System.out.println("------------------------------------------");
			System.out.println("1. 커피 주문 | 2.디저트 주문 | 3.영수증 출력");
			System.out.println("------------------------------------------");
			System.out.print("선택>>");
			
			choice =Integer.parseInt(scan.nextLine());
			
		if(choice ==1 ) {
			System.out.print("주문 수량: ");
			count = Integer.parseInt(scan.nextLine());
			
			System.out.print("온도 선택 (1.HOT / 2.ICE): ");
            temperature = Integer.parseInt(scan.nextLine());

            System.out.print("사이즈 선택 (1.Regular / 2.Large): ");
            size = Integer.parseInt(scan.nextLine());
            
            int price = 0;
            String tempStr = " ";
            String sizeStr = " ";
            
            
            if (temperature == 1) {
            	tempStr = "HOT 아메리카노" + choice;
            	price = 4000;
                
            } else if (temperature == 2) {
            	tempStr = "ICE 아메리카노" + choice;
            	price = 4500;
                price += 500;   // ICE 추가 요금
                
                
            }else if (size == 2) {
            	sizeStr = "Large " + choice;
                price += 500;
                
            }else {
            	sizeStr = "Regular " + choice;
            }
           
            System.out.println(" ===커피 주문 내역 ===");
            
            totalPrice += price * count;

            int dessertPrice = 0;
            for (int i = 1; i <= count; i++) {
                System.out.println(i + ". " + tempStr + " - " + price + "원");
            }
            System.out.println("✔ 총 금액: " + totalPrice + "원");
            
		}else if (choice ==2 ) {
			System.out.print("주문 수량: ");
			count = Integer.parseInt(scan.nextLine());
			
			System.out.print("디저트 종류(케이크/ 쿠키/ 마카롱): ");
			menu = scan.nextLine();
			
			int dessertPrice = 0;
			String emoji = "";
			
			if (menu.equals("케이크")) {
			    dessertPrice = 4000;
			    emoji = "🍰";
			} else if (menu.equals("쿠키")) {
			    dessertPrice = 1500;
			    emoji = "🍪";
			} else if (menu.equals("마카롱")) {
			    dessertPrice = 2500;
			    emoji = "🧁";
			} else {
			    System.out.println("❌ 없는 메뉴입니다!");
			    continue;
			}
			
			System.out.println("=== 디저트 주문 내역 ===");
            for (int i = 1; i <= count; i++) {
                System.out.println(i + ". " + emoji + " " + menu + " - " + dessertPrice + "원");
            }

            totalPrice += dessertPrice * count;
            System.out.println("✔ 총 금액: " + totalPrice + "원");
			
		}else if (choice ==3 ){
			System.out.println("\n╔═════════════════════════════════════╗");
            System.out.println("║            📜 영 수 증 📜               ║");
            System.out.println("╠═══════════════════════════════════════╣");
            System.out.println("║"+ totalPrice +"원");
            System.out.println("║  스마트 카페에서 구매해주셔서                 ║");
            System.out.println("║  감사합니다!                             ║");
            System.out.println("╚═══════════════════════════════════════╝\n");
			
		}

		}

	}

}
