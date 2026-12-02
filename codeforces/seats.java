import java.util.Scanner;

public class seats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();

            int[] arr = new int[n];

            for (int i = 0; i < arr.length; i++) {
                String s = sc.next();
                int a  = Integer.valueOf(s);
                arr[i] = a;
            }

            int s_count = 0;
            
            for (int i = 0; i < arr.length; i++) {

                if (arr[i] == 1){
                    s_count++;
                    continue;
                }

                if ( i == n-1 || i == 0 ) {
                    continue;
                }

                
                if (arr[i-1] == 0 && arr[i+1] == 0  ) {
                    arr[i] = 1;
                    s_count++;
                }
            }

            System.out.println(s_count);
        }
    }
}
