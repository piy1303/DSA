package array;

public class some_part_reverse {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8,9,0};
        int index1 =2;
        int index2 =5;
        index_to_index(arr,index1,index2);

    }

    public static void index_to_index(int[] arr ,int i ,int j){
        
        while (i<j) {
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j] =temp;
            i++;
            j--;
        }
        int k=0;
            while (k<arr.length) {
                System.out.print(arr[k]+" ");
                k++;
            }
    }
}
