package codeskiller;

import java.util.Scanner;
//print all possible path
//but question is unique but it will work
/*Input

5 4
OXOO
OOOX
XOXO
XOOX
XXOO


Output

1 0 0 0
1 1 0 0
0 1 0 0
0 1 1 0
0 0 1 1 */
public class Rat_Chases_its_cheese {
    
    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        char[][] maze = new char[n][m];

        for(int i =0 ; i < maze.length ; i++){
            for (int j = 0; j < maze[0].length; j++) {
                maze[i][j] = sc.next().charAt(0);
            }
        }

        int[][] ans = new int[n][m];
        printt(maze, 0,0 , ans);

        if (val ==0) {
            System.out.println("NO PATH FOUND");
        }


    }

    static int val = 0;
    public static void printt(char[][] maze , int cr , int cc , int[][] ans){
    
        if (cr < 0 || cc <0 || cr >= maze.length || cc >= maze[0].length || maze[cr][cc] == 'X') {
            return;
        }

        

        if (cr == maze.length-1 && cc == maze[0].length-1) { 
            ans[cr][cc] =1;
            Display(ans);
            val = 1;
            return;
        }

        maze[cr][cc] = 'X';
        ans[cr][cc] =1;

        // method 1 
        int[] r = {-1,0,1,0};
        int[] c = {0,-1,0,1};

        for (int i = 0; i < c.length; i++) {
            printt(maze, cr+r[i], cc+c[i], ans);
        }

        //method 2

        // printt(maze, cr-1, cc,ans); //up
        // printt(maze, cr, cc-1,ans); //left
        // printt(maze, cr+1, cc,ans); //down
        // printt(maze, cr, cc+1,ans); //right

        maze[cr][cc] = 'O';
        ans[cr][cc] = 0; 

    }

    public static void Display(int[][] ans){

        for (int i = 0; i < ans.length; i++) {
            for (int j = 0; j < ans[0].length; j++) {
                System.out.print(ans[i][j] + " ");
            }
            System.out.println();
        }
    }

}
