class Solution {
    public int maxDepth(String s) {
        int ans=Integer.MIN_VALUE;
        int count=0;
        for(int i=0;i<s.length();i++){
            // Stack<Character> sb=new Stack<>();
            char ch=s.charAt(i);
            if(ch=='('){
                count++;
            }else if(ch==')'){
                count--;
            }
            ans=Math.max(count,ans);
        }
        return ans;
    }
}