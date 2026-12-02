package String Builder;

public class intro {
    
    public static void main(String[] args) {
        
        StringBuilder sb2 = new StringBuilder();                                       // grow size --> {2*size+2}
        StringBuilder sb = new StringBuilder(100);
        StringBuilder sb1 = new StringBuilder("LOL");


        System.out.println(sb2.capacity());  // default 16
        System.out.println(sb.capacity());   // parameter 100
        System.out.println(sb1.capacity());   // 16+str.sizee


        sb.append("gh");
        sb.append(true);
        sb.append(1);
        sb.append('a');

        System.out.println(sb.length());
        System.out.println(sb);
        System.out.println(sb.charAt(3));

        System.out.println(sb.substring(1,3));
        System.out.println(sb.substring(1));

        String s = sb.toString();
        System.out.println(s);
    }
}
