class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int l=0,r=nums.length-1,max=Integer.MIN_VALUE,min=Integer.MAX_VALUE;
        while(l<nums.length-1 && nums[l]<=nums[l+1]){
            l++;
        }
        if(l==nums.length-1){
            return 0;
        }
        while(r>0 && nums[r-1]<=nums[r]){
            r--;
        }
        for(int i=l;i<=r;i++){
            min=Math.min(min,nums[i]);
            max=Math.max(max,nums[i]);
        }
        while(l>0 && nums[l-1]>min){
            l--;
        }
        while(r<nums.length-1 && nums[r+1]<max){
            r++;
        }
        return r-l+1;
    }
}