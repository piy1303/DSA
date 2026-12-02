package algos;

public class kadanes_algo {
    public static void main(String[] args) {
        int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(max_Sum(arr));
        
    }

    public static int max_Sum(int[] arr){

        int answer = Integer.MIN_VALUE;
        int sum = 0;
        for(int i = 0 ; i< arr.length;i++){

            sum += arr[i];

            answer = Math.max(answer, sum);

            if (sum<0) {
                sum=0;
            }

        }
        return answer;
    }
}
