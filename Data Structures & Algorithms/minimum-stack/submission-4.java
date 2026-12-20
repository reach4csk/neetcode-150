class MinStack {

    Deque<Integer> nstack = new ArrayDeque<>();
    Map<Integer, Integer> nmap = new HashMap<>();
    int min = 0;

    public MinStack() {
        
    }
    
    public void push(int val) {
        if (nstack.isEmpty()) {
            min = val;
        } else {
            min = Math.min(val, min);
        }
        nstack.push(val);
        nmap.put(nstack.size(), min);
    }
    
    public void pop() {
        nmap.remove(nstack.size());
        nstack.pop();
        if (!nstack.isEmpty()) {
            min = nmap.get(nstack.size());
        }
    }
    
    public int top() {
        return nstack.peek();   
    }
    
    public int getMin() {
        return nmap.get(nstack.size());
    }
}
