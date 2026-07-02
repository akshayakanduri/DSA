class Solution {
    public int countGoodSubstrings(String s) {
        int l=0,n=s.length(),count=0,sl=3;
        HashMap <Character,Integer> hm =new HashMap<>();
        for(int r=0;r<n;r++){
            char ch=s.charAt(r);
            hm.put(ch,hm.getOrDefault(ch,0)+1);

            if(r-l==sl){
                char temp=s.charAt(l);
                hm.put(temp,hm.get(temp)-1);
                if(hm.get(temp)==0){
                    hm.remove(temp);
                }
                l++;
            }

            if(hm.size()==sl){
                count++;
            }
        }
        return count;
    }
}