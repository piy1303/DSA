package codefoeces;

import java.util.Scanner;

public class Creating_Abbrevative {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        
        while (t-- > 0) {
            
            int wordc = sc.nextInt();
            int abbc = sc.nextInt();
            sc.nextLine();

            String[] arr = new String[wordc];
            String[] mat = new String[abbc];

            boolean[]  toogle = new boolean[26];


            for (int i = 0; i < wordc; i++) {
                arr[i] = sc.nextLine();

                char c = arr[i].charAt(0);

                toogle[c-'a'] = true;

            }

            for (int i = 0; i < mat.length; i++) {
                mat[i] = sc.nextLine().toLowerCase();
            }

            boolean valid = true;
            
            for (int i = 0; i < abbc; i++) {
                
                String s = mat[i];

                for (int j = 0; j < s.length(); j++) {
                    
                    char ch = s.charAt(j);

                    if (toogle[ch-'a'] == false) {
                        System.out.println("NO");
                        valid = false;
                        break;
                    }
                }

            }

            if (valid) {
                System.out.println("YES");
            }


        }



    }
}