class StockSpanner {
    private List<List<Integer>> stack;
    public StockSpanner() {
        stack = new ArrayList<>();
    }
    
    public int next(int price) {
        int span = 1;
        while(!stack.isEmpty() && stack.get(stack.size()-1).get(0) <= price) {
            span += stack.get(stack.size() -1).get(1);
            stack.remove(stack.size()-1);
        }

        stack.add(Arrays.asList(price, span));
        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */