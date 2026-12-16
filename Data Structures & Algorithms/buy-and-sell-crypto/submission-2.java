class Solution {
    public int maxProfit(int[] prices) {

        int sellPrice=1;
        int buyPrice=0;
        int maxProfit=0;
        while(sellPrice<prices.length){
            if(prices[buyPrice]>prices[sellPrice]){
                buyPrice=sellPrice;
                sellPrice++;
                
            }else if(prices[sellPrice]>prices[buyPrice]){
                int profit=prices[sellPrice]-prices[buyPrice];
                if(profit>maxProfit)
                    maxProfit=profit;
              
                    sellPrice++;
              
            }else{
                sellPrice++;
            }

        }
        return maxProfit;
        
    }
}
