package leetcode;

public class remove_element {
    public static void main(String[] args) {
        
    }
    public static int remove(int[] arr , int target){
        int k =0;

        for(int i =0 ; i<arr.length; i++){
            if (arr[i]!=target) {
                arr[k] =arr[i];
                k++;
            }
        }
        return k ;
    }
}
