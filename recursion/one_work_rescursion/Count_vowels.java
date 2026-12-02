package recursion.one_work_rescursion;

public class Count_vowels {
    public static void main(String[] args) {
        String s =  "coding";
        s = s.toLowerCase();

        System.out.println(vovel(s, 0, 0));

    }

    public static int vovel(String s , int i , int count){

        if (s.length() == i) {
            return count;
        }

        int ch = s.charAt(i);

        if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
            count++;
        }

        return vovel(s, i+1, count);

    }


}
