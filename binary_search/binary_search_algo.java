package binary_search;

public class binary_search_algo {
    public static void main(String[] args) {
        int[] arr = { 2 , 3 , 4 , 5 , 7 , 8 , 9 , 13 , 16 , 18 , 19 , 20 , 21 };
        int item = 13;
        System.out.println(Search(arr, item));
    }

    public static int Search(int[] arr , int item){

        int low = 0;
        int high = arr.length - 1 ;

        while (low<=high) {

            int mid = (low+high)/2;

            //if you find your item in arr
            if (arr[mid]==item) {

                return mid;
            }

            //if your pointer item cross the index which you have to find.
            else if (arr[mid] > item ){

                high = mid -1 ;
            }
            
             //if you find pointer item is behind the index which you have to find.
            else{
                low = mid + 1 ;
            }
        }


        return -1;

    }
}
