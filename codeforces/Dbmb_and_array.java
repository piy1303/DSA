import java.util.*;

public class Dbmb_and_array {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        int  t = sc.nextInt();
 
        int k =0;
 
        while (k<t) {
            
            int n = sc.nextInt();
            int target = sc.nextInt();
            int ops = sc.nextInt();
 
            int[] arr = new int[n];
 
            int sum = 0;
 
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
                sum += arr[i];
            }
 
            if ((target - sum) == 0) {
                System.out.println("YES");
            }
 
            if (target < sum ) {
                System.out.println("NO");
            }
 
            if (target > sum && (target - sum)%ops == 0) {
               System.out.println("YES");
            }
            
            else{
                System.out.println("NO");
            }
                
       
 
            k++;
        }
    }
}
