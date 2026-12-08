package TagTest;

/*

4. Maximum Equal Height Fence / Tallest Billboard (Medium – 60 Mins)

• Problem. Given an array of rod lengths (often without the array size N explicitly given on the first line), partition the elements into two disjoint subsets such that the sum of elements in both subsets is equal. Find the maximum possible equal sum. You do not have to use all elements.
• Example. Input: [2, 4, 3, 6] → Output: 6 (using subsets {2, 4} and {6}).
• Key Concept. Dynamic Programming (state tracking the difference between two subset sums) or pruning-based recursion/backtracking.
 */

import java.util.*;
import java.io.*;
public class MaximumEqualHeightFence {
    static int helper(int[] rods,int i,int diff,int[][]dp){
        if(i==rods.length) return diff==0?0:-1000000;
        if(dp[i][diff]!=-1) return dp[i][diff];
        int rod = rods[i];
        int notPick = helper(rods,i+1,diff,dp);
        int pickInLargeGroup = helper(rods,i+1,diff+rod,dp);
        int newDiff = Math.abs(diff-rod);
        int pickInSmallGroup = Math.min(diff,rod) + helper(rods,i+1,newDiff,dp);
        return dp[i][diff] = Math.max(notPick,Math.max(pickInLargeGroup,pickInSmallGroup));
    }
    public static void main(String[] args) throws Exception {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String[] rods = bf.readLine().split(" ");
        int[] rodsInt = new int[rods.length];
        int totalSum = 0;
        for(int i=0;i< rods.length;i++){
            rodsInt[i] = Integer.parseInt(rods[i]);
            totalSum += rodsInt[i];
        }
        int[][] dp = new int[rods.length][totalSum+1];
        for(int[] nums: dp){
            Arrays.fill(nums,-1);
        }
        System.out.println(helper(rodsInt,0,0,dp));
    }
}
