package chapter05;

import javax.swing.JOptionPane;

public class Func03 {

	public static void Display1(String[] A) {
		String res="";
		//A배열변수방의 요소를 모두 res에 저장하는 메소드
		
		for(int i=0;i<A.length;i++) {
			res += A[i];
		}
		
		System.out.println(res);
		JOptionPane.showConfirmDialog(null,"배열릐 요소: "+res);
	}//Display1
	
	public static void Display2(String[] A) {
		String res="";
		//A배열변수방의 요소를 모두 res에 저장하는 메소드
		
		for(int i=0;i<A.length;i++) {
			res += A[i];
		}
		
		System.out.println(res);
		JOptionPane.showConfirmDialog(null,"배열릐 요소: "+res);
	
	}//Display2
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str[] = { "Java ", "Oracle ", "JSP ", "HTML5 ", "CSS ", "SpringBoot" };
		
		Display2(str);
		
		

	}

}
