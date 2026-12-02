package oops.method_overloading;

public class addition {
    public static void main(String[] args) {
        System.out.println(add(2,7));
        System.out.println(add(2,7,9));
        System.out.println(add(2,7 , 9.9));
    }

    public static int add(int a , int b){
        return a+b;
    }

    public static int add(int a , int b , int c){
        return a+b+c;
    }

    public static int add(int a , int b , double c){
        return (int) (a+b+c);
    }
}
