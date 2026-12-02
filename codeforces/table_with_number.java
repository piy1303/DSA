import java.util.*;

public class table_with_number{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        int t =0;
        
        while(t-- > 0){
            
            int n = sc.nextInt();
            int h = sc.nextInt();
            int l = sc.nextInt();
            
            int max = Math.max(h,l);
            int min = Math.min(h,l);
            
            int count_h = 0;
            int count_l = 0;
            int count_equal =0;
            
            
            int[] arr = new int[n];
            
            for(int i =0; i<n;i++){
            
                arr[i] = sc.nextInt();
                
                
                if(arr[i] > max){
                    //continue
                }
                
                else if(arr[i] == h && arr[i] == l ){
                    count_equal++;
                }
                
                else if(arr[i] <= min){
                     count_l++;
                }
                
 
                else{
                    count_h++;
                }
                
            }
                int ans = 0;
                
                if(h == l){
                     ans = (count_equal)/2;
                }
                
                else if (count_l > count_h){
                    int a = (count_l - count_h) /2 ;
                    ans = a + count_h;
                }
                
                else{
                  ans = count_l;
                }
            
            
                System.out.println(ans);
        
        }
    }
}