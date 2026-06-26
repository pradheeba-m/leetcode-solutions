class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer,Integer> h=new HashMap<>();
        int s=0,m=0;
        h.put(0,-1);
        for(int i=0;i<nums.length;i++){
            s+=nums[i]==0?-1:1;
            if(h.containsKey(s)){
                m=Math.max(m,i-h.get(s));
            }
            else{
                h.put(s,i);
            }
        }
        return m; 
    }
}