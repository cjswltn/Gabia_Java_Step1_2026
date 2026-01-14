package chapter03.whileTest;

import java.util.Scanner;

public class Example02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 팩토리얼 알고리즘
				/*
				 * 5! -> 5x4x3x2x1 => n! -> n*(n-1)*(n-2)*(n-3)*(n-4)
				 */
		int number=5;
		int factorial = 1; //factorial=factorial*number => factorial*=number
		
		
		while(number > 0) {
		    factorial *= number;
		    number--; 
		
		}
		System.out.println("팩토리얼 결과 값: " + factorial);
		//===================================================
		int number2=9;
		int factorial2 = 1;
		
		while(number2 >0) {
			factorial2 *= number2;
			number2--;
		}
		System.out.println("팩토리얼 결과 값: " + factorial2);
		

	}

}

		