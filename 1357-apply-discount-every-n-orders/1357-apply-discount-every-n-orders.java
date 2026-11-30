class Cashier {
    int n, discount, count = 0;
    int[] prices = new int[201];

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            this.prices[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0;
        for (int i = 0; i < product.length; i++) {
            total += prices[product[i]] * amount[i];
        }
        return (++count % n == 0) ? total * (100 - discount) / 100.0 : total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */