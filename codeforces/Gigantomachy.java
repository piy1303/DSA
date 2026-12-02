import java.util.Scanner;

public class Gigantomachy {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
        
            int bee = sc.nextInt();
            int veer = sc.nextInt();

            int[] arr1 = new int[bee];
            int[] arr2  = new int[veer];

            int sum1 = 0;
            int sum2 = 0;

            for (int i = 0; i < arr1.length; i++) {
                arr1[i] = sc.nextInt();
                sum1 += arr1[i];
            }

            for (int i = 0; i < arr2.length; i++) {
                arr2[i] = sc.nextInt();
                sum2 += arr2[i];
            }

            //waste b lock

            int waste1 = 0;
            int waste2 =0;

            for (int i = 0; i < arr1.length -1; i++) {
                waste1 += (arr1[i+1] - 1); 
            }

            for (int i = 0; i < arr2.length -1; i++) {
                waste2 += (arr2[i+1] - 1); 
            }
            

            int final1 = sum1 - waste1;
            int final2 = sum2 - waste2;

            if (final1 > final2 || final1 == final2) {
                System.out.println("1");
            }

            else System.out.println("2");



        }

        






    }
}
