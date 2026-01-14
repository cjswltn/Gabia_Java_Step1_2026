package chapter06;

public class TeamMember05 {
	public String teamName;
	public String mName;
	public String mphone;
	public String aName;
	public String name;
	public String gender;
	//생성자- overload 가 있을시 생략 불가
	public TeamMember05() {
		
	}
	
	public TeamMember05(String teamName, String mName, String mphone, String aName, String name, String gender) {
		super();
		this.teamName = teamName;
		this.mName = mName;
		this.mphone = mphone;
		this.aName = aName;
		this.name = name;
		this.gender = gender;
	}

	public String getTeamName() {
		return teamName;
	}

	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}

	public String getmName() {
		return mName;
	}

	public void setmName(String mName) {
		this.mName = mName;
	}

	public String getMphone() {
		return mphone;
	}

	public void setMphone(String mphone) {
		this.mphone = mphone;
	}

	public String getaName() {
		return aName;
	}

	public void setaName(String aName) {
		this.aName = aName;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}
	 
	

	//get/set
	

	
}
