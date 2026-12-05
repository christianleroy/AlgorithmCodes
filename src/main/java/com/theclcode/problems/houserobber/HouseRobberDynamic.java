package com.theclcode.problems.houserobber;

//Dynamic
public class HouseRobberDynamic {

    private Integer[] answerTable;
    private int max;

    public static void main(String[] args) {
        int[][] houses = {
                {1, 2, 3, 1},
                {2, 7, 9, 3, 1},
                {1, 0, 0, 5, 4},
                {3, 0, 1, 5, 4, 2, 6},
                {7, 1, 2, 5, 6, 12, 5, 0, 1, 1, 5, 9, 19},
                {6, 16, 0, 4, 5, 2, 1, 22, 13, 0, 23},
                {1, 2},
                {3, 0, 1, 4}
        };
        for(int i=0; i<houses.length; i++){
            System.out.println(new HouseRobberDynamic().robCopied(houses[i]));

        }
    }

    public int robCopied(int[] houses){

        if(houses == null || houses.length == 0) {
            return 0;
        }

        int[] dp = new int[houses.length];
        dp[0] = houses[0];

        if(houses.length > 1) {
            dp[1] = Math.max(dp[0], houses[1]);
            for(int i = 2; i < dp.length; i++) {a
                dp[i] = Math.max(dp[i - 1], dp[i - 2] + houses[i]);
            }
        }

        return dp[houses.length - 1];
    }
}
