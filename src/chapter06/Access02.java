package chapter06;

public class Access02 {

	
	private int aa;
	public int bb;
	int cc;
	
	public void setAa(int aa) {
		this.aa = aa;
	}
	
	public void setBb(int bb) {
		this.bb = bb;
	}
	
	public void setCc(int cc) {
		this.cc = cc;
	}
	
	public void Disp() {
		System.out.println("aa값: "+aa+"bb값: "+bb+"cc값: "+cc);
	}
	
	public static void main(String[] args) {
		Access02 obj=new Access02();
		
		obj.aa = 10;


		obj.setAa(20);
		System.out.println("obj.setAa(20)=>"+obj.aa);
		
		obj.setBb(30);
		System.out.println("obj.setBb(20)=>"+obj.bb);
		
		obj.setCc(40);
		System.out.println("obj.setCc(20)=>"+obj.cc);
		
		obj.Disp();
	}

}
