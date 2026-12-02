package recursion.one_work_rescursion;

public class palindrome {
    public static void main(String[] args) {
        int n =133331;
        int sum =0;
        ispal(n,sum, n);

    }

    public static void ispal(int n , int sum , int temp){

        if (n == 0) {
            if (sum == temp) {
                System.out.println(true);
                return;
            }
            else{
                System.out.println(false);
                return;
            }
        }

        int a = n%10;
        sum = a + sum *10;

         ispal(n/10, sum , temp);


    }

}


