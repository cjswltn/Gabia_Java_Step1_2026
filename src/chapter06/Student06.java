package chapter06;

public class Student06 {
	
	int studentID;
	private String studentName;
	int grade;
	String sddress;
	
	public Student06() {
		
	}

	public Student06(int studentID, String studentName, int grade, String sddress) {
		super();
		this.studentID = studentID;
		this.studentName = studentName;
		this.grade = grade;
		this.sddress = sddress;
	}

	public int getStudentID() {
		return studentID;
	}

	public void setStudentID(int studentID) {
		this.studentID = studentID;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public int getGrade() {
		return grade;
	}

	public void setGrade(int grade) {
		this.grade = grade;
	}

	public String getSddress() {
		return sddress;
	}

	public void setSddress(String sddress) {
		this.sddress = sddress;
	}

	

}
