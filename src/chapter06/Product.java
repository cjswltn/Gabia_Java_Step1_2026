package chapter06;

public class Product {
	String name;
	int price;
	float discountRate;
	
	//기본 생성자
	public Product() {
		
	}
	public Product(String name, int price) {
		this.name = name;
		this.price = price;
		this.discountRate=0.1f;
	}
	
	public Product(String name, int price, float discountRate) {
		this.name = name;
		this.price = price;
		this.discountRate = discountRate;
	}
	public int getDiscountPrice() {
		return (int) (price-(price * discountRate));
	}
	
	public void showInfo() {
		int discountPrice = (int)(price-(price * discountRate));
		
		System.out.println("상품명: "+name+"원가: "+price+" | "+"힐인율: "+ discountRate+" | "+getDiscountPrice());
		
	}

}
