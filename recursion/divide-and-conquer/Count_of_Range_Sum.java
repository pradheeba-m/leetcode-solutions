class Solution {
    public void merge(int l,int m,int r,long[] prefix){
        int i=l,j=m+1;
        List<Long> temp=new ArrayList<>();
        while(i<=m && j<=r){
            if(prefix[i]<=prefix[j]){
                temp.add(prefix[i]);
                i++;
            }
            else{
                temp.add(prefix[j]);
                j++;
            }
        }
        while(i<=m){
            temp.add(prefix[i]);
            i++;
        }
        while(j<=r){
            temp.add(prefix[j]);
            j++;
        }
        for(int k=l;k<=r;k++){
            prefix[k]=temp.get(k-l);
        }
    }
    public int f(int l,int r,long[] prefix,int lower,int upper){
        if(l>=r){
            return 0;
        }
        int c=0,m=l+(r-l)/2;
        c+=f(l,m,prefix,lower,upper);
        c+=f(m+1,r,prefix,lower,upper);
        int low=m+1,high=m+1;
        for(int i=l;i<=m;i++){
            while(low<=r && prefix[low]-prefix[i]<lower){
                low++;
            }
            while(high<=r && prefix[high]-prefix[i]<=upper){
                high++;
            }
            c+=high-low;
        }
        merge(l,m,r,prefix);
        return c;
    } 
    public int countRangeSum(int[] nums, int lower, int upper) {
        long[] prefix=new long[nums.length+1];
        for(int i=0;i<nums.length;i++){
            prefix[i+1]=prefix[i]+nums[i];
        }
        return f(0,prefix.length-1,prefix,lower,upper);
    }
}