class Solution {
    public void merge(int l,int m,int r,int[] nums){
        int i=l,j=m+1;
        List<Integer> temp=new ArrayList<>();
        while(i<=m && j<=r){
            if(nums[i]<=nums[j]){
                temp.add(nums[i]);
                i++;
            }
            else{
                temp.add(nums[j]);
                j++;
            }
        }
        while(i<=m){
            temp.add(nums[i]);
            i++;
        }
        while(j<=r){
            temp.add(nums[j]);
            j++;
        }
        for(int k=l;k<=r;k++){
            nums[k]=temp.get(k-l);
        }
    }
    public int countPairs(int l,int m,int r,int[] nums){
        int c=0,j=m+1;
        for(int i=l;i<=m;i++){
            while(j<=r && (long)nums[i]>2L*nums[j]){
                j++;
            }
            c+=j-(m+1);
        }
        return c;
    }
    public int mergeSort(int l,int r,int[] nums){
        if(l==r){
            return 0;
        }
        int c=0,m=l+(r-l)/2;
        c+=mergeSort(l,m,nums);
        c+=mergeSort(m+1,r,nums);
        c+=countPairs(l,m,r,nums);
        merge(l,m,r,nums);
        return c;
    }
    public int reversePairs(int[] nums) {
        return mergeSort(0,nums.length-1,nums);
    }
}