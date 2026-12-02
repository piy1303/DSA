package recursion.multi_recursive_call;
import java.util.*;
public class all_path1 {
    public static void main(String args[]) {
        Scanner  sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();
        char[] ch = {'V' , 'H'};

        List<String> ll = new ArrayList<>();

        all_path(0,0,r-1,c-1,ll , ch , "");

        for(String x : ll){
            System.out.print(x + " ");
        }

        System.out.println();
        System.out.println(count);
        
    }

    static int count =0;

    public static void all_path(int cr , int cc , int er , int ec , List<String> ans , char[] ch , String path){

        if(cr == er && cc == ec){
            ans.add(path);
            count++;
            return;
        }

        if(cr > er || cc > ec){
            return;
        }

        int[] row = {1 , 0};
        int[] col = {0 , 1};

        for(int i =0 ; i < 2 ; i++){
            all_path(cr+row[i] , cc+col[i] , er , ec , ans , ch , path + ch[i]);  
        }


    }
}
