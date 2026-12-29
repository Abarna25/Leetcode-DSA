import java.util.*;
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int total=1<<n;
        int[] pre=new int[n];
        for(int[] e:edges){
            pre[e[1]]|=1<<e[0];
        }
        long[] dp=new long[total];
        Arrays.fill(dp,Long.MIN_VALUE);
        dp[0]=0;
        for(int mask=0;mask<total;mask++){
            if(dp[mask]==Long.MIN_VALUE) continue;
            int pos=Integer.bitCount(mask)+1;
            for(int i=0;i<n;i++){
                if((mask&(1<<i))==0 && (mask&pre[i])==pre[i]){
                    int next=mask|(1<<i);
                    dp[next]=Math.max(dp[next],dp[mask]+(long)score[i]*pos);
                }
            }
        }
        return (int)dp[total-1];
    }
}