class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null){
            return ans;
        }
        Deque<TreeNode> qt=new LinkedList<>();
        boolean flag=false;
        qt.offer(root);
        while(!qt.isEmpty()){
            List<Integer> temp=new ArrayList<>();
            int n=qt.size();
            for(int i=0;i<n;i++){
                if(!flag){
                    TreeNode tmp=qt.pollFirst();
                    temp.add(tmp.val); 
                    if(tmp.left!=null){
                        qt.addLast(tmp.left);
                    }
                    if(tmp.right!=null){
                        qt.addLast(tmp.right);
                    }
                }
                else{
                    TreeNode tmp=qt.pollLast();
                    temp.add(tmp.val);
                    if(tmp.right!=null){
                        qt.addFirst(tmp.right);
                    }
                    if(tmp.left!=null){
                        qt.addFirst(tmp.left);
                    }
                }
            }
            ans.add(temp);
            flag=!flag;
        }
        return ans;
    }
}