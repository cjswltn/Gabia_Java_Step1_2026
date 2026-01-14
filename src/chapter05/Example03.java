package chapter05;



public class Example03 {
	
	public static int(int[] arr) {
		int  max = 0;
		
		for(int num:arr) {
			if(max<num) {
				max=num;
			}
		}
		return max;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
