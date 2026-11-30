class MinStack {

    Stack<Integer> min;
    Stack<Integer> max;

    public MinStack() {
        min = new Stack<>();
        max = new Stack<>();
    }
    
    public void push(int val) {
        int minV = !min.isEmpty() && min.peek() < val ? min.peek() : val;
        min.push(minV);
        max.push(val); 
    }
    
    public void pop() {
        min.pop();
        max.pop();
    }
    
    public int top() {
        return max.peek();
    }
    
    public int getMin() {
        return min.peek();
    }
}
