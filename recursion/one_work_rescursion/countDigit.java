package recursion.one_work_rescursion;

public class countDigit {
    public static void main(String[] args) {
        int n = 14511;
        System.out.println(countt(n ,0));
    }

    public static int countt(int n , int count){

        if (n == 0) {
            return count;
        }

        return countt(n/10, count+1);
    }
}
