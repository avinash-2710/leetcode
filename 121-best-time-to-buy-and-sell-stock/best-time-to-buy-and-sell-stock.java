class Solution {
    public int maxProfit(int[] prices) {
       int maxa=0;
       int mini=prices[0];
       for(int i=1;i<prices.length;i++){
         mini=Math.min(mini,prices[i]);
        int cost=prices[i]-mini;
        maxa=Math.max(maxa,cost);
      

       }
       return maxa;
        }
}