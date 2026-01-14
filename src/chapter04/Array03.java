package chapter04;

public class Array03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double[] data=new double[5];
		int size = 0;
		
		data[0]=10.0;
		size++; //size=size+1; -> 1
		data[1]=20.0;
		size++;// -> 2
		data[2]=30.0;
		size++;// -> 3
		
		double toTal=1.0;
		
		System.out.println(size);
		
		for(int i=0;i<size;i++) {
			System.out.println(data[i]);
			toTal*=data[i];
		}
		System.out.println("Total: "+toTal);

	}

}
