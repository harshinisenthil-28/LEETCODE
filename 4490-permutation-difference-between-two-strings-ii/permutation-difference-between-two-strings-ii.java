class Solution {
    public long findPermutationDifference(String s, String t) {
        HashMap<Character,List<Integer>> smap=new HashMap<>();
        HashMap<Character,List<Integer>> tmap=new HashMap<>();
        for(int i=0;i<s.length();i++){
            smap.put(s.charAt(i),smap.getOrDefault(s.charAt(i),new ArrayList<>()));
            smap.get(s.charAt(i)).add(i);
        }
        for(int i=0;i<t.length();i++){
            tmap.put(t.charAt(i),tmap.getOrDefault(t.charAt(i),new ArrayList<>()));
            tmap.get(t.charAt(i)).add(i);
        }
        long ans=0;
        for(Map.Entry<Character,List<Integer>> entry:smap.entrySet()){
                List<Integer> sam=entry.getValue();
                for(int i=0;i<sam.size();i++){
                    ans+=Math.abs(sam.get(i)-tmap.get(entry.getKey()).get(i));
                }
        }
        return ans;
    }
}