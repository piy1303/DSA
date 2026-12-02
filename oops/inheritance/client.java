package oops.inheritance;

public class client {
    public static void main(String[] args) {
        // parent obj = new parent();
    
        // System.out.println(obj.d);
        // System.out.println(obj.d1);


        //case--2

        parent obj = new child();

        System.out.println(obj.d);
        System.out.println(((child)obj)d);//typecast
    }


    

}
