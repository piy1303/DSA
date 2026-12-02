/*Input: bank = ["011001","000000","010100","001000"]
Output: 8
Explanation: Between each of the following device pairs, there is one beam. In total, there are 8 beams:
 * bank[0][1] -- bank[2][1]
 * bank[0][1] -- bank[2][3]
 * bank[0][2] -- bank[2][1]
 * bank[0][2] -- bank[2][3]
 * bank[0][5] -- bank[2][1]
 * bank[0][5] -- bank[2][3]
 * bank[2][1] -- bank[3][2]
 * bank[2][3] -- bank[3][2]
Note that there is no beam between any device on the 0th row with any on the 3rd row.
This is because the 2nd row contains security devices, which breaks the second condition. */
public class leetcode2125 {
    public static void main(String[] args) {
        String[] bank = {"0101" , "1000"};
        System.out.println(laser(bank));
    }

    public static int laser(String[] arr){

        int  k =0 ;

        int[] seen = new int[arr.length];

        for (int row = 0; row < arr.length; row++) {

            int c =0;

            for (int col = 0; col < arr[0].length(); col++) {
            
                if (arr[row].charAt(col) == '1') {
                   c++;
                }
            }

            if (c>0) {
                seen[k] = c;
                k++;
            }
            
        }

        int ans = 0;

        for (int i = 0; i < k; i++) {
            ans += seen[i] * seen[i+1];
        }

        return ans;
     
    
    }
}
