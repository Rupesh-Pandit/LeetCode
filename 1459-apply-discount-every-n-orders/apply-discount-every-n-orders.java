class Cashier {
     int dist;
     int []  pdt;
     int [] pris;
     int cNo;
     int count =0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        dist= discount;
        pdt = new int [prices.length];
        pris = new int [products.length];
        cNo = n;

        for(int i=0; i<prices.length; i++){
            pdt[i] = products[i];
            pris[i] = prices[i];
        }
    }
      
    public int findPrice(int id){
      int i=0; 
      for( i=0; i<pdt.length; i++){
        if(pdt[i] == id) break;
      }
      return pris[i];
    }
    public double getBill(int[] product, int[] amount) {
        count +=1;
        double totalPrice=0;

        for(int i=0; i<product.length; i++){
            int price = findPrice(product[i]);
            totalPrice +=(double) price * amount[i];
        }

        if(count %cNo == 0){
            totalPrice =(double) (totalPrice * (100-dist)/100);
        }
        return totalPrice;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */