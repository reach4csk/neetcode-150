class MinStack {

    Deque<Integer> nstack = new ArrayDeque<>();
    Map<Integer, Integer> nmap = new HashMap<>();

    public MinStack() {
        
    }
    
    public void push(int val) {
        int min = nstack.isEmpty() ? val : Math.min(val, nmap.get(nstack.size()));
        nstack.push(val);
        nmap.put(nstack.size(), min);
    }
    
    public void pop() {
        nmap.remove(nstack.size());
        nstack.pop();
    }
    
    public int top() {
        return nstack.peek();   
    }
    
    public int getMin() {
        return nmap.get(nstack.size());
    }
}
