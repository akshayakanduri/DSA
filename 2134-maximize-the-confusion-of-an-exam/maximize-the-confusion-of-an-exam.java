class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int l=0;
        int n=answerKey.length();
        int countT=0,ans=0,countF=0;
        for(int r=0;r<n;r++){
            if(answerKey.charAt(r)=='T'){
                countT++;//2//4
            }
            if(answerKey.charAt(r)=='F'){
                countF++;//1//2
            }
            while(Math.min(countT,countF)>k){
                if(answerKey.charAt(l)=='T'){
                    countT--;
                }else{
                    countF--;
                }
                l++;
            }
            ans=Math.max(ans,r-l+1);
        }
        return ans;
    }
}