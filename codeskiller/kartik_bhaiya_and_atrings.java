package codeskiller;

import java.util.Scanner;

public class kartik_bhaiya_and_atrings {
    public static void main(String args[]) {

		Scanner sc  = new Scanner(System.in);
		int k = 2;
		String s = "abba";

		int flipa = slide(s,k,'a');
		int flipb =slide(s,k,'b');

		System.out.print(Math.max(flipa,flipb));

    }

	public static int slide(String s , int k , char ch){

		int si =0;
		int ed =0;
		int ans =0;
		int flip =0;

		while(ed<s.length()){
			//grow
			if(s.charAt(ed) == ch){
				flip++;
			}

			//shrink
			while(flip>k){
				if(s.charAt(si) == ch){
					flip--;
				}
				si++;
			}

			//ans
			ans = Math.max( ans, (ed-si+1));

			ed++;
		}

		return ans;
	}
}
