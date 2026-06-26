class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> h=new HashMap<>();
        h.put(0,1);
        int s=0,c=0;
        for(int i=0;i<nums.length;i++){
            s+=nums[i];
            if(h.containsKey((s%k+k)%k)){
                c+=h.get((s%k+k)%k);
            }
            h.put((s%k+k)%k,h.getOrDefault((s%k+k)%k,0)+1);
        }
        return c;
    }
}