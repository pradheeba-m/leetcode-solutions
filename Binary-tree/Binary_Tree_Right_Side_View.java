class Solution {
    public void dfs(TreeNode root,int counter,List<Integer> ans){
        if(root==null){
            return;
        }
        if(ans.size()==counter){
            ans.add(root.val);
        }
        dfs(root.right,counter+1,ans);
        dfs(root.left,counter+1,ans);
    }
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        int counter=0;
        dfs(root,counter,ans);
        return ans;