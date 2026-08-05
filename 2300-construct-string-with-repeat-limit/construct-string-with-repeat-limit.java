class Solution {
    public String repeatLimitedString(String s, int repeatLimit) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        PriorityQueue<Limit> pq=new PriorityQueue<>((a,b)->b.key-a.key);
        for(char ch:hm.keySet()){
            Limit temp=new Limit(ch,hm.get(ch));
            pq.add(temp);
        }
        StringBuilder sb=new StringBuilder();
        while(!pq.isEmpty()){
            Limit top=pq.poll();
            char c=top.key;
            int count=top.value;
            int countToBeAdded=Math.min(count,repeatLimit);
            for(int i=0;i<countToBeAdded;i++){
                sb.append(c);
            }
            if(!pq.isEmpty() && count>repeatLimit){
                Limit top2=pq.poll();
                char c2=top2.key;
                int count2=top2.value;
                sb.append(c2);
                count2--;
                if(count2>0){
                    pq.add(new Limit(c2,count2));
                }
                pq.add(new Limit(c,count-repeatLimit));
            }
        }
        return sb.toString();
    }
}
class Limit{
    char key;
    int value;
    Limit(char key,int value){
        this.key=key;
        this.value=value;
    }
}