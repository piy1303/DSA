package leetcode.Hard;

public class leetcode4 {
    public static void main(String[] args) {
        int[] arr1 = {1,3, 15 , 20};
        int[] arr2 = {2 , 5 , 9 };

        int[] newArr = new int[arr1.length + arr2.length];

        int i = 0;
        int j =0;
        int idx =0;

        while(i<arr1.length && j < arr2.length){

            if(arr1[i] < arr2[j]){
                newArr[idx++] = arr1[i];
                i++;
            }
            else{
                newArr[idx++] = arr2[j];
                j++;
            }
            
        }

        while (i < arr1.length) {

            newArr[idx++] = arr1[i];
            i++;
        }

        while (j < arr2.length) {
            newArr[idx++] = arr2[j];
            j++;
        }

        int mid = newArr.length / 2 ;

        if (newArr.length % 2 ==0) {
            System.out.println((newArr[mid] + newArr[mid-1] / 2));
        }

        else{
            System.out.println(newArr[mid]);
        }

    }
}
    

