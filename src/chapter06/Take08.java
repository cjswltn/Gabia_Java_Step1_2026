package chapter06;

public class Take08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StdInfo studentJameS = new StdInfo("JameS", 20000);
		StdInfo studentTom = new StdInfo("Tom", 23000);
		
		Bus bus100 = new Bus(100);
	    Bus bus999 = new Bus(999);
	    
	    
		//studentJameS가 bus100번 타기
	    studentJameS.takeBus(bus100);
	    
		//학생 잔액 확인
		studentJameS.showinfo();
		
		//버스 수입
		bus100.showinfo();
		
		System.out.println("-------------------------");
		
		//studentTom가 bus999번 타기
		studentTom.takeBus(bus999);
		
		//학생 잔액 확인
		studentTom.showinfo();
		
		//버스 수입
		bus999.showinfo();	
		
		System.out.println("==============================");
		Subaway subawayGreen = new Subaway("2호선");
		studentJameS.takeSubaway(subawayGreen);
		
		
		studentJameS.showinfo();
		
		subawayGreen.showinfo();
		
		
		System.out.println("------------------------");
		Subaway subawayOrange = new Subaway("3호선");
		studentTom.takeSubaway(subawayOrange);
		
		studentTom.showinfo();
		
		subawayOrange.showinfo();
	}

}
