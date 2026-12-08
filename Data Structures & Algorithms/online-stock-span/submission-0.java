class StockSpanner {
    private List<Integer> prices;
    public StockSpanner() {
        prices = new ArrayList<>();
    }
    
    public int next(int price) {
        int count = 0;
        prices.add(price);
        for (int i= prices.size()-1; i>=0; i--) {
            if (prices.get(i) <= price) {
                count++;
            } else{
                break;
            }
        }

        return count;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */