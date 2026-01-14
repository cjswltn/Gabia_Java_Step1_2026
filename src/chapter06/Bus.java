package chapter06;

public class Bus {
	int busNumber;
	int passengerCount;
	int money;
	
	//생성자 오버로딩
	public Bus (int busNumber) {
		this.busNumber=busNumber;
	}

	//메서드
	public void take(int money) {
		this.money += money;
		passengerCount++;
	}
	
	public void showinfo() {
		System.out.println(busNumber + "번 버스의 승객은 " + passengerCount + "명이고, 수입은 " + money + "원 입니다.");
	}
}
