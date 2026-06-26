class Solution {
    int ans=0;
    public void f(int ind,Set<String> h,String s){
        if(ind==s.length()){
            ans=Math.max(ans,h.size());
            return;
        }
        for(int i=ind;i<s.length();i++){
            String sub=s.substring(ind,i+1);
            if(!h.contains(sub)){
                h.add(sub);
                f(i+1,h,s);
                h.remove(sub);
            }
        }
    }
    public int maxUniqueSplit(String s) {
        Set<String> h=new HashSet<>();
        f(0,h,s);
        return ans;
    }
}