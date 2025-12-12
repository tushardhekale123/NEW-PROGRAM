import java.util.Scanner;
// import java.util.Scanner;
// public class ForLoop {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter ");
//         int n = sc.nextInt();

//         for(int i=0;i<n;i++){
//             System.out.println("Hello World");
//         }
//     } 
// }



//  import java.util.Scanner;
// public class Loop {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter");
//         int n = sc.nextInt();

//          for(int i=0;i<n;i++){
//          System.out.println("Hello World");
//          }

//         for(int i=1;i<n;i++)
//         System.out.println(i);
//     }
// }



// public class Loop {
//     public static void main (String args[]) {
        
//         int i= 0;
//         while (i<100) {
//             System.out.println(i);
//             i =i+1; 
            
//         }
//     }
// }



public class Loop{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;

         int num= sc.nextInt();
        
        for (int i=1;i<=num;i++)
        {
            sum = sum + i;
        }
         System.out.println(sum);

    }
}


