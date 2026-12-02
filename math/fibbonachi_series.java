package math;

public class fibbonachi_series {
    public static void main(String[] args) {
        
        int n=5;
        int number=1;
        int a = 1;
        int b =0;
        int temp=0;
        while (number<=n) {
            
            System.out.println(temp);
            temp += a ;
            a=b;
            b=temp;
            number++;
        }

    }
}
