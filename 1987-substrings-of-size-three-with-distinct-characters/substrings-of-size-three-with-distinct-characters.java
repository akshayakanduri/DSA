class Solution {
    public int countGoodSubstrings(String s) {
        //akshaya
        int n=s.length();
        int sl=3;
        int count=0;
        String m="";
        for(int i=0;i<=n-sl;i++){
            m="";
            for(int j=i;j<=i+(sl-1);j++){
                m+=s.charAt(j);
            }
            int a=m.length();
            boolean isEqual=false;
            for(int v=0;v<a-1;v++){
                for(int q=v+1;q<a;q++){
                    if(m.charAt(v)==m.charAt(q)){
                        isEqual=true;
                        break;
                    }
                }
            }
            if(isEqual==false){
                count++;
            }
        }
        return count;
    }
}