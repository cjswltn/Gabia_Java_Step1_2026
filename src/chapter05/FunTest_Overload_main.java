package chapter05;

public class FunTest_Overload_main {

	public static void main(String[] args) {
		Func08 objFunc08=new Func08();
		
		objFunc08.getResult(5);
		objFunc08.getResult('A');
		objFunc08.getResult("월요일");
		objFunc08.getResult(4,"2026");
	}
}
