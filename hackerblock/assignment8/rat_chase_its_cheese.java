package hackerblock.assignment8;

import java.util.Scanner;

/*You are given an N*M grid. Each cell (i,j) in the grid is either blocked, or empty. The rat can move from a position towards left, right, up or down on the grid.
Initially rat is on the position (1,1). It wants to reach position (N,M) where it's cheese is waiting for. If a path exists-it is always unique. Find that path and help the rat reach its cheese.


Input Format
First line contains 2 integers N and M denoting the rows and columns in the grid.
Next N line contains M characters each. An 'X' in position (i,j) denotes that the cell is blocked and ans 'O' denotes that the cell is empty.


Constraints
1 <= N , M <= 10


Output Format
Print N lines, containing M integers each. A 1 at a position (i,j) denotes that the (i,j)th cell is covered in the path and a 0 denotes that the cell is not covered in the path.
If a path does not exits then print "NO PATH FOUND"


Sample Input
5 4
OXOO
OOOX
XOXO
XOOX
XXOO
Sample Output
1 0 0 0 
1 1 0 0 
0 1 0 0 
0 1 1 0 
0 0 1 1  */
public class rat_chase_its_cheese {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();
        
        sc.nextLine();

        String[][] maze = new String[r][c];

        for (int i = 0; i < maze.length; i++) {
            String z = sc.nextLine();
            for (int j = 0; j < maze[0].length; j++) {
                maze[i][j] = z.charAt(j) +"";
            }
        }

        int[][] ans = new int[r][c];

        rat(maze, 0, 0, r-1, c-1 , ans );

        if (!seen) {
            System.out.println("NO PATH FOUND");
        }

    }
    
    public static boolean seen = false;

    public static void rat(String[][] maze , int cr , int cc , int er , int ec , int[][] ans ){

        if (cr < 0 || cc < 0 || cr > er || cc > ec || maze[cr][cc].equals("X")) {
            return;
        }

        if (cr == er && cc == ec) {
            ans[cr][cc] = 1;
            printt(ans);
            seen = true;
            return;
        }

        ans[cr][cc] = 1;

        maze[cr][cc] = "X"; //jha se aa gye usse block ker do temporarly
        
        rat(maze, cr-1, cc, er, ec ,ans);//up
        rat(maze, cr+1, cc, er, ec , ans);//down
        rat(maze, cr, cc-1, er, ec , ans);//left
        rat(maze, cr, cc+1, er, ec , ans);//right
        
        maze[cr][cc] = "O";
        ans[cr][cc] = 0;


    }

    public static void printt(int[][] arr){

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
