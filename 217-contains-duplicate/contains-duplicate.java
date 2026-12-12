class Solution {
    public boolean containsDuplicate(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<n;i++){
            int m=nums[i];
            hm.put(m,hm.getOrDefault(m,0)+1);
        }
        for(int aks:hm.keySet()){
            if(hm.get(aks)>1){
                return true;
            }
        }
        return false;
    }
}