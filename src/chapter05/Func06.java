package chapter05;

import java.util.Scanner;

public class Func06 {
	
	public static String EduStep(int edu) {
		
		String step="초급";
		
		switch(edu) {
		case 1: {
			step="초급";
			break;
		}
		case 2: {
			step="중급";
			break;
		}
		case 3: {
			step="고급";
			break;
		}
		case 4: {
			step="특급";
			break;
		}
		default:
			System.out.println("X");
			step="0";
		}
		
		return step;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.print("단게");
		int edu = scan.nextInt();
		
		String step = EduStep(edu);
		System.out.print("현재 수업 단계 "+step+"단계입니다");

	}

}
