class Solution {
    public int compress(char[] chars) {
        int i=0,write=0;
        while(i<chars.length){
            char currentChar=chars[i];
            int c=0;
            while(i<chars.length && chars[i]==currentChar){
                c++;
                i++;
            }
            chars[write++]=currentChar;
            if(c>1){
                for(char ch:String.valueOf(c).toCharArray()){
                    chars[write++]=ch;
                }
            }
        }
        return write;
    }
}