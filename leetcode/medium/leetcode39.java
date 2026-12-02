package leetcode.medium;

import java.util.ArrayList;
import java.util.List;

public class leetcode39{

    public static void main(String[] args) {
        int[] coins = { 2, 3 , 5};
        int amount = 8;

        List<Integer> ll = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();


        combination(coins, amount, ans , 0 , ll);
    }

    public static void combination(int[] coin , int amount , List<List<Integer>> ans , int idx , List<Integer> ll){

        if (amount == 0) {
            ans.add( new ArrayList<>(ll));
            return;
        }

        for (int i = idx; i < coin.length; i++) {

            if (amount >= coin[i]) {

                ll.add(coin[i]);
                
                combination(coin, amount - coin[i] , ans , i , ll );
                
                ll.remove(ll.size()-1);

            }

        }


    }
}

