package twoD_Arrays;

public class web_print {
    
    public static void main(String[] args) {
        
    
    int[][] arr = {  {1,2,3,4} ,
                     {5,6,7,8} ,
                     {9,10,11,12}     };


    int h=0;int k = 0;

    for(int i=0; i<arr[0].length;i++){
        if (i%2==0) {
            for(int j=0 ; j<arr.length;j++){
                System.out.print(arr[j][i] + "\t");
               
            }
            System.out.println();
        }

        else{
            for(int j=arr.length -1 ; j>=0;j--){
                System.out.print(arr[j][i] + "\t");
               
            }
            System.out.println();
        }
       
        
    }
    
   

}
}