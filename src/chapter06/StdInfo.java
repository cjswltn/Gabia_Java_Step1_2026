package chapter06;

public class StdInfo {
	public String stusentName;
	public int grade;
	public int money;
	
	//생성사 오버로딩
	public StdInfo(String Name, int money) {
		this.stusentName = Name;
		this.money = money;
	}
	
	//버스
	public void takeBus(Bus bus) {
		bus.take(1400);
		this.money -= 1400;
	}
	
	//지하철
	public void takeSubaway(Subaway subaway) {
		subaway.take(1800);
		this.money -= 1800;
	}
	
	public void showinfo() {
		System.out.println(stusentName+"잔액은 "+ money+"원");
	}

}
