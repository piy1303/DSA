package leetcode.medium;

public class Lexicographical_Numbers {
    public static void main(String[] args) {
        int n = 13;
        Lexicographical(0, n);
    }

    public static void Lexicographical(int curr ,  int n){

        if (curr > n) {
            return;
        }

        if (curr > 0) {
            System.out.println(curr);
        }
        
        int i =0;

        if (curr == 0) {
            i = 1;
        }

        for (; i <= 9 ; i++) {
            if ( (curr * 10 + i ) < n) {
                Lexicographical( curr * 10 + i , n);
            }
            
        }


    }
}
