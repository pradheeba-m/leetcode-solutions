class Solution {
    public String decodeString(String s) {
        Stack<String> stringSt=new Stack<>();
        Stack<Integer> countSt=new Stack<>();
        String curr="";
        int num=0;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                num=num*10+ch-'0';
            }
            else if(ch=='['){
                countSt.push(num);
                stringSt.push(curr);
                curr="";
                num=0;
            }
            else if(ch==']'){
                String prev=stringSt.pop();
                int count=countSt.pop();
                for(int i=0;i<count;i++){
                    prev+=curr;
                }
                curr=prev;
            }
            else{
                curr+=ch;
            }
        }
        return curr;
    }
}