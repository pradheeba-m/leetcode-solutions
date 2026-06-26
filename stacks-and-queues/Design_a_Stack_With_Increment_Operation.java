class CustomStack {
    int size,top;
    int[] stack,inc;
    public CustomStack(int maxSize) {
        size=maxSize;
        top=-1;
        stack=new int[size];
        inc=new int[size];
    }
    
    public void push(int x) {
        if(top<stack.length-1){
            stack[++top]=x;
        }
    }
    
    public int pop() {
        if(top==-1){
            return -1;
        }
        int ans=stack[top]+inc[top];
        if(top>0){
            inc[top-1]+=inc[top];
        }
        inc[top]=0;
        top--;
        return ans;
    }
    
    public void increment(int k, int val) {
        int ind=Math.min(k-1,top);
        if(ind>=0){
            inc[ind]+=val;
        }
    }
}