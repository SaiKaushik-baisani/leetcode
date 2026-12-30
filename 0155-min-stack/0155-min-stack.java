class MinStack {
    private Stack<Integer> st;
    private Stack<Integer> mst;

    public MinStack() {
        st = new Stack<>();
        mst = new Stack<>();
    }

    public void push(int value) {
        st.push(value);
        if (mst.isEmpty() || mst.peek() >= value) {
            mst.push(value);
        }
    }

    public void pop() {
        int removed = st.pop();
        if (removed == mst.peek()) {
            mst.pop();
        }
    }

    public int top() {
        return st.peek();
    }

    public int getMin() {
        return mst.peek();
    }
}