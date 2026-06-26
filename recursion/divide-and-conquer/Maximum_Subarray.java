class Solution {
    public int f(int[] nums,int beg,int end){
        if(beg==end){
            return nums[beg];
        }
        int mid=(beg+end)/2;
        int leftmax=f(nums,beg,mid),rightmax=f(nums,mid+1,end);
        int leftsum=Integer.MIN_VALUE,rightsum=Integer.MIN_VALUE,sum=0;
        for(int i=mid;i>=beg;i--){
            sum+=nums[i];
            leftsum=Math.max(sum,leftsum);
        }
        sum=0;
        for(int i=mid+1;i<=end;i++){
            sum+=nums[i];
            rightsum=Math.max(sum,rightsum);
        }
        int crosssum=leftsum+rightsum;
        return Math.max(Math.max(leftmax,rightmax),crosssum);
    }
    public int maxSubArray(int[] nums) {
        return f(nums,0,nums.length-1);
    }
}