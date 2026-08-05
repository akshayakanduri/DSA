class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i:gifts){
            pq.add(i);
        }
        for(int i=0;i<k;i++){
            int num=pq.poll();
            int sq=(int)Math.sqrt(num);
            pq.add(sq);
        }
        long ans=0;
        for(int i:pq){
            ans+=i;
        }
        return ans;
    }
}