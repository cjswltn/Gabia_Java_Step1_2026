package chapter06;

public class Can {
	
	private String canName;
	private int price;
	
	//오버로딩
	public Can(String canName, int price) {
		super();
		this.canName = canName;
		this.price = price;
	}

	public String getCanName() {
		return canName;
	}

	public int getPrice() {
		return price;
	}
	
	
	

}
