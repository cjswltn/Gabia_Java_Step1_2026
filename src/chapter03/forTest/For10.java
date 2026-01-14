package chapter03.forTest;

public class For10 {

   public static void main(String[] args) {

      for (int item=1; item <=3; item++) {
         String name = "";
         int price = 0;
         int t = 0;

         if(item ==1) {
        	name = "전사";
        	price = 1000;

         }else if(item==2) {
        	name = "마법사";
        	price = 1500;
         }else{
        	name = "궁수";
        	price = 1200;
         }
         System.out.println("=== "+name+" ===");

         for(int c=1;c<=4;c++) {
            int a = price*c;t+=price*c;
            System.out.println("레벨 "+c+" → "+(c+1)+": "+a+"골드"+", 누적: "+t+"골드");
         }
         System.out.println(name+" 총 획득 골드: "+ t + "골드");
      }
      System.out.println();
      System.out.println("게임 끝! 모험을 즐기세요!");

   }

}

