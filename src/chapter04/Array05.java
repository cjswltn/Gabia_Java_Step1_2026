package chapter04;

public class Array05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		char[] alpa = new char[26];
		char ch = 'A';//65
		
		for(int i=0;i<alpa.length;i++) {
			alpa[0]=ch++;
			System.out.print(alpa[0]+" ");
		}
		
		for(int i=0;i<alpa.length;i++, ch++) {
			alpa[0]=ch;
			System.out.print(alpa[0]+" ");
		}

	}

}
