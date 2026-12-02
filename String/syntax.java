package String;
// in heap there is a specical place known as string pool / intern pool

import java.util.Scanner;

public class syntax {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        String s = sc.nextLine();
        
        // only universal two ways to create  pool baki kuch kuch bhi bol de sb heap mein hi bnega
   
    String a1 = "hello";   //   1.make in pool                                         --> 1st way to make in pool
    String a2 = "hello";    //make in pool
    String a3 = new String("hello"); // make in heap
    String a4 = new String("hello");//make in heap

        System.out.println(a1==a2);//compare address 
        System.out.println(a3==a2);//compare address 
        System.out.println(a3==a4);//compare address 

        System.out.println(a1.equals(a3)); //compare insides 


        String s = a1 + "bye"; // a1.concat("bye")          ---> any one will join two string            --> make in heap
        System.out.println(s);


        String a9 = "hello" + "bye"; // 2.  make in pool

        //-------------------------------------------------------------
        System.out.println("hello" + 10 + 20 + "bye");     //output : hello 10 20 bye
        System.out.println(10 + 20 + "bye");               //output : 30 bye
        System.out.println("hello" +( 10 + 20) + "bye");   //output : hello 30 bye

    }
}
