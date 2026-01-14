package chapter06;

import java.util.Random;

public class UpDown {
	
	private int answer;
	private int count;

	 // 생성자
    public UpDown() {
        Random rand = new Random();
        answer = rand.nextInt(50) + 1; // 1~50
        count = 0;
    }
    
    public String checkNumber(int num) {
        count++;
        if(num > answer) {
        	return "DOWN";
        }else if(num < answer){
			return "UP";
		}else {
			return "정답";
		}
    }
    public int getCount() {
        return count;
    	
    }


}
