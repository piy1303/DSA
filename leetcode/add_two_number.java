package leetcode;


public class add_two_number {
    public static void main(String[] args) {
        int[] l1 = {2,4,3} ;
        int[] l2 = {5,6,4} ;



    }


    public static int[] fff(int[] l1 , int[] l2 ){

        int list1 = reverse(l1);
        int list2 = reverse(l2);
        int n =0; int sum=0;
        
        int final_list= list1 + list2 ;  //807 -->  708 

        while (final_list>0) {

            int last = final_list%10;

            l1[n] = last   ;
            n++;      

            final_list /=10;
        }



        return l1;    
    }

    public static int reverse(int[] list){

        int count =1; int sum=0;
        int n =list.length-1;

        for(int i=0;i<list.length;i++){

            sum += list[i] * Math.pow(10, n);
            n--;
        }
        return sum;
    }
}
