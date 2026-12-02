package data_types;

public class decTObinary {
    public static void main(String[] args) {
        
        int n=37;
        int sum=0;
        int mult=1;

        while (n>0) {
            int rem = n%2;
            sum += rem*mult;
            mult *= 10;
            n=n/2;
        }
        System.out.println((sum));
    }
}
