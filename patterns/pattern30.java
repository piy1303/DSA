package patterns;
import java.util.Scanner;
/*      fibbonachi triangle
                                        0
                                        1       1
                                        2       3       5
                                        8       13      21      34
                                        55      89      144     233     377
 */

public class pattern30 {
    public static void main(String[] args) {
         
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int a = 1;
        int b =0;
        int temp=0;
        int row=1;
        int star=1;

while(row<=n){
    
    int i=1;
    while(i<=star){
        if(row==1){
            System.out.print(0);   
            i++;
        }
        else{
            temp += a;
            a=b;
            b=temp;
            System.out.printf("%d\t",temp);
            i++;}
        
    }
    row++;
    star++;
    System.out.println();
    
}
    }
}
