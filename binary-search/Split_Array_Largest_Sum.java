class Solution {
    public boolean cansplit(int[] nums,int k,int m){
        int pieces=1,curr=0;
        for(int n:nums){
            if(curr+n>m){
                pieces++;
                curr=n;
                if(pieces>k){
                    return false;
                }
            }
            else{
                curr+=n;
            }
        }
        return true;
    }
    public int splitArray(int[] nums, int k) {
        int s=0,max=Integer.MIN_VALUE;
        for(int n:nums){
            max=Math.max(max,n);
            s+=n;
        }
        int l=max,r=s;
        while(l<r){
            int m=l+(r-l)/2;
            if(cansplit(nums,k,m)){
                r=m;
            }
            else{
                l=m+1;
            }
        }
        return l;
    }
}