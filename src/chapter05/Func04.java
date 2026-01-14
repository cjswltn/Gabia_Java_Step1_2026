package chapter05;

public class Func04 {

	public int channelUP(int volume) {
		System.out.println("소리는 "+volume+"입니다");
	
		
		return volume +10;
	}
	
	public void channelDown(int volume) {
		System.out.println("소리를 "+volume+"만큼 내립니다");
		//return volume;
	}
	//---------------------------------------------
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Func04 tv=new Func04();
		
		int volume = 5;
		int v=tv.channelUP(volume);
		System.out.println("소리를 "+v+"로 올립니다.");
		System.out.println("------------------------");
		tv.channelDown(volume);

	}

}
