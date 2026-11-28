package recursion.dp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import static java.lang.Math.abs;
import static java.lang.Math.min;

// DP - memoization, tabulation, space optimization - frog can jump 1 or 2 steps. min energy to reach nth step.
public class FrogJump {
    public static void main(String[] a){
        System.out.println("Input the energies at each level");
        Scanner sc = new Scanner(System.in);
        String[] inp = sc.nextLine().split(",");
        List<Integer> engs = new ArrayList<>();
        for(String i : inp)
            engs.add(Integer.parseInt(i));
        int n = engs.size();
//        int leastEng = Jump(eng, n-1);
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        //int leastEng1 = JumpBetter(engs, n-1, dp);
        int leastEng2 = JumpEvnBetter(engs, n);
        int leastEng3 = JumpMuchBetter(engs,n);
        System.out.println(leastEng2);
    }

    // just recursion
    private static Integer Jump(List<Integer> engs, int indx){
        if(indx == 0) return 0;
        int l = Jump(engs, indx -1) + abs(engs.get(indx) - engs.get(indx -1));
        int r = 1000; // MAX_INT -> used when index is 1 - min(l,r) to give l value by default
        if(indx>1)
            r = Jump(engs, indx -2) + abs(engs.get(indx) - engs.get(indx -2));
        return min(l,r);
    }

    // memoization (using dp array) - reduced time complexity -> space - O(n) dp arr + O(n) rec. stack, time - O(n)
    private static Integer JumpBetter(List<Integer> engs, int indx, int[] dp){
        if(indx == 0) return 0;
        if(dp[indx] != -1) return dp[indx];
        int l = JumpBetter(engs, indx -1, dp) + abs(engs.get(indx) - engs.get(indx -1));
        int r = 1000; // MAX_INT -> used when index is 1 - min(l,r) to give l value by default
        if(indx>1)
            r = JumpBetter(engs, indx -2, dp) + abs(engs.get(indx) - engs.get(indx -2));
        return dp [indx] = min(l,r);
    }

    // Tabulation - ans will be always at last index(n-1) -> space reduced - just O(n), time - O(n)
    private static Integer JumpEvnBetter(List<Integer> engs, int n){
        int[] dp = new int[n];
        Arrays.fill(dp, 0);
        dp[0] = 0;
        for(int i=1; i<n; i++){
            int fs = dp[i-1] + abs(engs.get(i) - engs.get(i-1));
            int ss = 1000;
            if(i>1) ss = dp[i-2] + abs(engs.get(i) - engs.get(i-2));
            dp[i] = min(fs, ss);
        }
        return dp[n-1];
    }

    // Tabulation with space optimization - space- O(1), time - O(n)
    private static Integer JumpMuchBetter(List<Integer> engs, int n){
        int prev = 0, prev2 = 0;
        for(int i=1; i<n; i++){
            int fs = prev + abs(engs.get(i) - engs.get(i-1));
            int ss = 1000;
            if(i>1) ss = prev2 + abs(engs.get(i) - engs.get(i-2));
            prev2 = prev;
            prev = min(fs, ss);
        }
        return prev;
    }
}
