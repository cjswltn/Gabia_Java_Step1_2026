package chapter05;

import javax.swing.JOptionPane;

public class Func02 {
	public static void sum (int num1, int num2) {
		int sum=num1+num2;
		System.out.println(sum);
	}
//---------------------------------------------------------------------
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a, b;
		a= Integer.parseInt(JOptionPane.showInputDialog("1"));
		b= Integer.parseInt(JOptionPane.showInputDialog("2"));
		
		Func02 obj=new Func02();
		obj.sum(a, b);

	}

}