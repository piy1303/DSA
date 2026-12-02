package binary_search;

// question: find the highest number which is equal or less than number               -->      (answer ^ k <= number )

public class kth_root {
    public static void main(String[] args) {

        int n = 100;

        int bad = 30;
    }
    
    public static int kth_ROOT(int n , int k){

        int low =1;

        int high =n;
        
        int answer =0;

        while (low<=high) {

            int mid = (low+high)/2;

            if (Math.pow(mid, k) <= n ) {

                answer = mid ;

                low = mid +1 ;

            }

            else{

                high = mid -1 ;

            }
        }

        return answer;
    }
}









