package chapter06;

public class Subaway {
	public String lineNumber;
	int passengerCount;
	int money;
	
	//생성자 오버로딩
	public Subaway (String busNumber) {
		this.lineNumber=lineNumber;
	}

	//메서드
	public void take(int money) {
		this.money += money;
		passengerCount++;
	}
	
	public void showinfo() {
		System.out.println(lineNumber + "호선의 승객은 " + passengerCount + "명이고, 수입은 " + money + "원 입니다.");
	}
}



