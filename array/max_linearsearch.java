package array;

public class max_linearsearch {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1,6,7,2,8,32,0,2,6,334,87};
        System.out.println(max_search1(arr));
        // System.out.println(max_search2(arr));
    }
    public static int max_search1(int[] arr ){
        int max=arr[0];
        
        for(int i=1 ;i<arr.length-1;i++){
            if (arr[i]>max) {
                max =arr[i];
            }
        }
        return max;
    }

    // if you dont want to take a[0] as max in starting and instead of if you can use math module.
    
    // public static int max_search2(int[] arr ){
    //     int max=Integer.MIN_VALUE;  //-2^31
    //     for(int i=0 ;i<arr.length;i++){
    //        max=Math.max(max, arr[i]);
    //     }
    //     return max;        
    // }


}    

