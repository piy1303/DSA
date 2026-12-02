package patterns;
import java.util.Scanner;

public class pattern31 {
    public static void main(String[] args) {
        /*
        for n=6;
        
            6                       6
            6 5                   5 6
            6 5 4               4 5 6
            6 5 4 3           3 4 5 6
            6 5 4 3 2       2 3 4 5 6
            6 5 4 3 2 1   1 2 3 4 5 6
            6 5 4 3 2 1 0 1 2 3 4 5 6
            6 5 4 3 2 1   1 2 3 4 5 6
            6 5 4 3 2       2 3 4 5 6
            6 5 4 3           3 4 5 6
            6 5 4               4 5 6
            6 5                   5 6
            6                       6

         */

Scanner sc =new Scanner(System.in);
int n =sc.nextInt();
int row=1;
int star=1;
int space=2*n-1;
int count = n;

while(row<=2*n+1){
    
    //star
    int i=1;
    int p = count;
    while(i<=star){
        System.out.printf("%d ",p);
        if (i!=star) {
            p--;
        }
        i++;
    }

    //space
    int j=1;
    while (j<=space) {
        System.out.print("  ");
        j++;
    }


    //star
    int k=1;
   
    if(row==n+1){
        k=2;
        p++;
    }
    while (k<=star) {
        System.out.printf("%d ",p);
        k++;
        p++;
    }

    //mirror
    if(row<n+1){
        star++;
        space -=2;
    }
    else{
        star--;
        space+=2;
    }

    //next line
    row++;
    System.out.println();
    
}
    }
}
