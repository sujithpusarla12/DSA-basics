package recursion.dp;

import java.util.Arrays;
import java.util.Scanner;

import static java.lang.Math.abs;
import static java.lang.Math.min;

public class FrogKJumps {
    public static void main(String[] a){
        System.out.println("Input the energies at each level");
        Scanner sc = new Scanner(System.in);
        String[] inp = sc.nextLine().split(",");
        System.out.println("Input the number of steps allowed to jump");
        int k = sc.nextInt();
        int n = inp.length;
        int[] engs = new int[n];
        for(int i=0; i<n; i++)
            engs[i] = Integer.parseInt(inp[i]);
        int[] dp = new int[n];
        Arrays.fill(dp, 0);
        dp[0] = 0;
        for(int i=1; i<n; i++){
            int best = Integer.MAX_VALUE;
            for(int j=1; j<=k; j++){
                int curr;
                if(i>j-1) {
                    curr = dp[i - j] + abs(engs[i] - engs[i-j]);
                    best = min(best, curr);
//                  dp[i - j] + abs(h[i] - h[i - j]), is the cost of one specific way to reach stone i:
//                  the frog first reaches stone i - j as cheaply as possible, then makes one jump of length j to stone i.
//                  The best = min(best, ...) part is what turns “one way” into “the best way”.
                }
                dp[i] = best;
            }
        }
        System.out.println(dp[n-1]);
//      This works because the frog’s last jump into stone i must come from some stone i - j with 1 <= j <= k.
//      For each such choice, the cheapest way to get there is dp[i-j] (optimal substructure), plus the cost of that final jump.
//      Taking the minimum over all choices gives the best way to reach i. By the time the loop reaches i,
//      every dp[i-j] is already computed, so the recurrence is valid. By induction from the base case dp[0] = 0,
//      every dp[i] is correct, including dp[n-1].
    }
}
