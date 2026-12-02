package sorting;

public class selection_short {
    public static void main(String[] args) {
        int[] arr ={4,-1,5,3,1,2};
        int idx =2;



    }
    public static void selection_sorting(int[] arr){
       
        for(int i =0 ;i<arr.length;i++){

            int idx = Min_index(arr, i);

            int temp = arr[idx];

            arr[idx]=arr[i];

            arr[i]=temp;
       
        }
    }

    public static int Min_index(int[] arr , int idx){
        int mini = idx;
        for(int i =idx +1 ;i<arr.length;i++){
            if(arr[i]<arr[mini]){
                mini = i;
            }
        }
        return mini;
    }
}
