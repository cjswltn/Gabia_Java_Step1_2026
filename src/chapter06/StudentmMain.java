package chapter06;

public class StudentmMain {
	public static void main(String[] arge) {
		
		Student06 studentchoi=new Student06(1004, "앵두", 5,"정릉동");
		
		System.out.println(studentchoi.studentID);
		System.out.println(studentchoi.grade);
		System.out.println(studentchoi.sddress);
		System.out.println(studentchoi.getStudentName());
		
		System.out.println();
		
		Student06 studentKim=new Student06();
		studentKim.setStudentName("김군");
		System.out.println(studentKim.getStudentName());
		
		studentKim.address="종로구";
		System.out.println(studentKim.address);
		
	}
		
