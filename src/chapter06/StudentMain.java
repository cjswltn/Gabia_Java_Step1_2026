package chapter06;

public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student07 student1=new Student07();

		//이름 주소입력하고 출력showStudentInfo
		student1.setStudentName("댕댕");
		student1.setAddress("인천");
		student1.showStudentInfo();

		System.out.println();

		//생성자를 이용한 초기화 student2
		Student07 student2 = new Student07("지수", "서울");
		//출력 showStudentInfo
		student2.showStudentInfo();

		System.out.println();

		//getter,setter를 이용한 초기화 student3
		Student07 student3 = new Student07();
		student3.setStudentName("밍밍");
		student3.setAddress("부산");
		//출력 showStudentInfo
		student3.showStudentInfo();

		System.out.println();

		//getstudentName / getaddress
		System.out.println(student3.getStudentName());
		System.out.println(student3.getAddress());
		
		
	}

}
