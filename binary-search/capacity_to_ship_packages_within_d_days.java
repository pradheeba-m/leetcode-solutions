class Solution {
    public boolean f(int[] weights,int days,int m){
        int d=0,s=0;
        for(int w:weights){
            s+=w;
            if(s>m){
                d++;
                s=w;
            }
        }
        d++;
        return d<=days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int s=0,max=0;
        for(int w:weights){
            max=Math.max(max,w);
            s+=w;
        }
        int l=max,r=s;
        while(l<r){
            int m=l+(r-l)/2;
            if(!f(weights,days,m)){
                l=m+1;
            }
            else{
                r=m;
            }
        }
        return l;
    }
}