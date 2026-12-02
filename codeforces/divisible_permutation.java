import java.util.Scanner;

public class divisible_permutation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();

        while (t-- > 0) {
            
            int n = sc.nextInt();

            if (n==1) {
                System.out.println(1);
                continue;
            }

            if (n==2) {
                System.out.print(1 + " ");
                System.out.println(2);
                continue;
            }

            if (n==3) {
                System.out.print(2 + " ");
                System.out.print(3 + " ");
                System.out.println(1);
                continue;
            }

            int[] ans = new int[n];
            ans[n-1] = n;
            ans[n-2] = 1;
            ans[n-3] = n-1;
            ans[0] = ((n-1)/2)+1;

            if (n%2==0) {
                
                boolean p_sign = true;
                int k = 1;

                for (int i = 1; i < n-2; i++) {

                    if(p_sign == true){
                        ans[i] = ans[i-1] + k;
                        k++;
                        p_sign = false;
                    }

                    else{
                        ans[i] = ans[i-1] - k;
                        k++;
                        p_sign = true;
                    }
                }
            }

            else{

                boolean n_sign = true;
                int k = 1;

                for (int i = 1; i < n-2; i++) {

                    if(n_sign == true){
                        ans[i] = ans[i-1] - k;
                        k++;
                        n_sign = false;
                    }

                    else{
                        ans[i] = ans[i-1] + k;
                        k++;
                        n_sign = true;
                    }
                }

            }

            for (int i = 0; i < ans.length; i++) {
                    System.out.print(ans[i] + " ");
            }

            System.out.println();
        }
    }
}
