package chapter06;

public class TeamGroup {
	
	private TeamMember05[] member=new TeamMember05[6];
	private TeamMember05[] membe1r=new TeamMember05[6];
	
	public void init() {
		member[0]=new TeamMember05("천지수", "여");	
		member[1]=new TeamMember05("부팀장","여");
		member[2]=new TeamMember05("팀원1","남");
		member[3]=new TeamMember05("팀원2","남");
		member[4]=new TeamMember05("팀원3","여");
		member[5]=new TeamMember05("팀원4","남");
		
		
	}
	
	public void Disp() {
		
		for(int i=0;i<member.length;i++) {
			System.out.println("성명: "+(member[0].getName()));
			System.out.println("성명: "+(member[0].getGender()));
		}
	}

	

}
