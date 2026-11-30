class Cashier {
    int n;
    int dis;
    int c;
    Map<Integer,Integer> map;

    public Cashier(int n, int dis, int[] products, int[] prices) {
        this.n = n;
        this.dis = dis;
        this.c = 0;
        this.map = new HashMap<>();
        for(int i=0;i<products.length;i++) map.put(products[i], prices[i]);
    }
    
    public double getBill(int[] product, int[] amount) {
        c++;
        double res = 0.0;
        for(int i=0;i<product.length;i++) res+=map.get(product[i])*amount[i];
        if(c%n==0) res = res*((100.0-dis)/100.0);
        return res;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */