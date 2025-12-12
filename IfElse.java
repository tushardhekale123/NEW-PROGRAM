// import java.util.Scanner;

// public class IfElse {
//    public IfElse() {
//    }

//    public static void main(String[] var0) {
//       Scanner var1 = new Scanner(System.in);
//       System.out.println("Enter The Age");
//       int var2 = var1.nextInt();
//       if (var2 > 18) {
//          System.out.println("Adult");
//       } else {
//          System.out.println("Not Adult");
//       }

//    }
// }
  


import java.util.Scanner;
public class IfElse{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter");

        int number = sc.nextInt();

        if (number>=0){
            System.out.println("positive");
        } 
        else {
            System.err.println("negative");
        }


    }
}
