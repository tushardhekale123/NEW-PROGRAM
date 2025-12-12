// import java.util.Scanner;

// public class Functions {
//     public static void printMyName (String name ){
//         System.out.println(name);
//         return;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter The Name ");
//         String name = sc.nextLine();

//         printMyName(name);
//     }
// }

// import java.util.Scanner;

// public  class Function {
//     public static int calculation (int a, int b){
//         int sum = a+b;
//         return sum;

//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter The 1nd num");
//         int a = sc.nextInt();
//         System.out.println("Enter The 2nd num");
//         int b = sc.nextInt();

//         int sum = calculation(a, b);
//         System.out.println("Sum is = "+sum);
//     }
// }      





// public class Function {

//     static String Fuction(){
//         return "Tushar";
//     }
//     public static void main(String[] args) {
//         System.out.println(Fuction());
//     }
// }

// import java.util.Scanner;
// public class Function{
//     public static int multiplication(int a, int b){
//         int multi = a*b;
//         return multi;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter = ");
//         int a = sc.nextInt();
//         System.out.print("Enter = ");
//         int b = sc.nextInt();

//         int multi = multiplication(a,b);
//         System.out.println("Multi is = "+multi);
        
//     }
// }


// public class Function{
//     public static void main(String[] args) {
//         int factorial = 1;
//         for (int i=5;i>=1;i--){
//             factorial = factorial*i;
//         }
//         System.out.println("Enter"+factorial);
//     }
// }


import java.util.Scanner;
public class  Fuction{
    public static void printFactorial(int n){
        int factorial =1;

        for (int i=n;i>=1;i--){
        factorial = factorial*i;
        }
            System.out.println(factorial);
            return;
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter = ");
         int n = sc.nextInt();

        System.out.print("ANS = ");
        printFactorial(n);

    }
}



 