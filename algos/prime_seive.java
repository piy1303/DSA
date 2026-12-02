package algos;
public class prime_seive {
    //seive_of_eratoshenes
    public static void main(String[] args) {
        int n = 120;
    }

    public static int prime_seive(int n){

        int[] prime = new int[n+1];

        prime[0] = prime[1] = 1;// 1 --> not prime

        for (int i = 2; i*i < prime.length; i++) {
            if (prime[i] == 0) {//ye prime hai
                for (int j = 2; i*j < prime.length; j++) {
                    prime[i*j] = 1;
                }
            }
        }

        int count =0;
        for (int i = 2; i < prime.length; i++) {
            if (prime[i] == 0) {
                count++;
            }
        }

        return count;

    }
}