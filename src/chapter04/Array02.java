package chapter04;

public class Array02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		double[] data=new double[5];
		
		//3개만 요소
		data[0]=10.0;
		data[1]=20.0;
		data[2]=30.0;
		
		double toTal = 1.0;
		
		for(int i=0;i<data.length;i++) {
			System.out.print(data[i]);
			toTal*=data[i];
		}
		
		System.out.print("Total: "+toTal);

	}

}
