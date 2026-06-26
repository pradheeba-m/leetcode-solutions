class Solution {
    public void f(int ind,List<Integer> curr,List<List<Integer>> ans,int[] candidates,int target){
        if(ind==candidates.length || target<0){
            return;
        }
        if(target==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(candidates[ind]);
        f(ind,curr,ans,candidates,target-candidates[ind]);
        curr.remove(curr.size()-1);
        f(ind+1,curr,ans,candidates,target);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> lst=new ArrayList<>();
        f(0,lst,ans,candidates,target);
        return ans;
    }
}