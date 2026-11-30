class Cashier {
    HashMap<Integer,Integer> hm=new HashMap<>();
    int N;
    int dis;
    int cur=0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        N=n;
        dis=discount;
        for(int i=0;i<products.length;i++)
        {
            hm.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        cur++;
        System.out.println(cur);
        double total=0.0;
        for(int i=0;i<product.length;i++)
        {
            int pr=hm.get(product[i]);
            int am=amount[i];
            total=total+pr*am;
        }
        if(cur==N)
        {
        cur=0;
        total=total-((dis/100.0)*total);
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */