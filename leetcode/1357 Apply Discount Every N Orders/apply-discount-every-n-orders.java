/**
 * Problem: 1357. Apply Discount Every n Orders
 * Difficulty: Medium
 * Language: Java
 * Runtime: 123
ms
 * Memory: 85.81
MB
 * LeetCode: https://leetcode.com/problems/apply-discount-every-n-orders/
 */

class Cashier {
    int count=0;
    int n;
    HashMap<Integer,Integer>productPrice;
    int discount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        productPrice=new HashMap<>();
        for(int i=0;i<products.length;i++){
          productPrice.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double totalPrice=0;
        for(int i=0;i<amount.length;i++){
          totalPrice+=productPrice.get(product[i])*amount[i];
          }
          
          if(count==n){
            totalPrice-=discount*totalPrice/100;
              count=0;
            }
            return totalPrice;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
