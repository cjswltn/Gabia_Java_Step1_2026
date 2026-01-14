package chapter04;

import javax.swing.JOptionPane;

public class Array01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String[] student = new String[3];
		String[] phone = new String[3];
		
		for(int i=0;i<student.length;i++) {
			student[i] = JOptionPane.showInputDialog("이름");
			phone[i] = JOptionPane.showInputDialog("번호");
			
			System.out.print("이름: "+ student[i]+ ", 번호: " +phone[i] );
			
		}

	}

}
