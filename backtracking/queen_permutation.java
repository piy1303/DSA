package backtracking;
// all permutation
public class queen_permutation {
    public static void main(String[] args) {
        int n =4;
        boolean[] board = new boolean[n];//board free hai ki nhi
        int tq = 2    ; //total queen
        permutation(board, tq, "", 0 );


    }

    public static void permutation(boolean[] board , int tq , String ans , int queen_place_so_far ){

        if (queen_place_so_far == tq) {
            System.out.println(ans);
            return;
        }
        
        for (int i = 0; i < board.length; i++) {
            if (board[i] == false) {
                board[i] = true;//mtlb yeha pr apne side se queen place ker diya
                permutation(board, tq, ans + "b" + i + "q" + queen_place_so_far, queen_place_so_far + 1);
                board[i] = false;//mtlb yeha pr apne side se queen remove ker diya      -->          backtracking
            }
        }

    }
}
