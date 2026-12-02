package recursion.two_task_rescursion;
// task1 = fibo(n-1)
// task2 = fibo(n-2)

public class nth_fibonacchi {
     public static void main(String[] args) {
        int n =5;

        System.out.println(fibo(n));
    }

    public static int fibo(int n){

        if (n==0 || n==1) {
            return n;
        }

        int f1 = fibo(n-1);
        int f2 = fibo(n-2);

        return f1+f2;
    }

    static void product(int[][] x){
        x={{1,2,3},
            1,2,3};


            
    }

}