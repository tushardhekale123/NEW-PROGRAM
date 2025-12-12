
import java.util.Scanner;
public class Percantage {
    public static void main(String[] args) {
         Scanner sc = new Scanner (System.in);

         System.out.println("Enter math per");
         float math = sc.nextFloat();

          System.out.println("Enter phy per");
          float phy = sc.nextFloat();

          System.out.println("Enter chi per");
          float chi = sc.nextFloat();

          System.out.println("Enter bio per");
          float bio = sc.nextFloat();

          System.out.println("Enter Eng per");
          float Eng = sc.nextFloat();

          float Percentage = (math + phy + chi + bio + Eng)/5.0f;
          System.out.println("percentage");
          System.out.println(Percentage);

    }
}