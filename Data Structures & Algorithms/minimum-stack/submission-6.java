class MinStack {

    Deque<Integer> nstack = new ArrayDeque<>();
    Deque<Integer> minStack = new ArrayDeque<>();

    public MinStack() {
        
    }
    
    public void push(int val) {
        int min = nstack.isEmpty() ? val : Math.min(val, getMin());
        nstack.push(val);
        minStack.push(min);
    }
    
    public void pop() {
        nstack.pop();
        minStack.pop();
    }
    
    public int top() {
        return nstack.peek();   
    }
    
    public int getMin() {
        return minStack.peek();
    }
}
