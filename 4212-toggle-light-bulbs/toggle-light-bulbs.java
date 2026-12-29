class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> on=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            if(on.contains(bulbs.get(i))){
                on.remove(bulbs.get(i));
            }
            else{
                on.add(bulbs.get(i));
            }
        }
        Collections.sort(on);
        return on;
    }
}