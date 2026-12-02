package sorting;

public class insertion_short {
    public static void main(String[] args) {
        int[] arr={1,3,4,5,6,9,2};


        
    }
    public static void insertion_short(int[] arr){

        for(int i =1 ; i< arr.length;i++){
            insert_last_element(arr, i);
        }


    }

    //Ques: pura array shi hai last element chhod ker shi kero-->
    public static void insert_last_element(int[] arr , int i){

        int item = arr[i];
        int j = i-1;
        while (j>=0 && arr[j] > item) {
            arr[j+1] = arr[j];
            arr[j] = item;
            j--;
        }
        //correct index -->  return j+1;
    }

}


