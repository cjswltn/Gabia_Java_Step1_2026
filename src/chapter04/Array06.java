package chapter04;

public class Array06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * for이용 score점수 출력 => score[0]: 98 sum변수방에 점수 누적 avg변수방 선언후 평균 출력(단 실수타입)
		 */
		
		int score[] = {98,90,87};
		int sum =0;
		
		for(int i=0;i<score.length;i++ ) {
			sum += score[i];
			System.out.println("score[" + i + "] : " + score[i]);
			
			
		}
	
		double avg = (double) sum / score.length;

		System.out.println("합계 : " + sum);
		System.out.println("평균 : " + avg);
		

	}

}
