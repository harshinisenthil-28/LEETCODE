class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> a[0]-b[0]);
        ArrayList<Integer> s=new ArrayList<>();
        ArrayList<Integer> e=new ArrayList<>();
        for(int i=0;i<intervals.length;i++){
                if(s.isEmpty() && e.isEmpty()){
                    s.add(intervals[i][0]);
                    e.add(intervals[i][1]);
                }
                else if(intervals[i][0]<=e.get(e.size()-1)){
                    if(intervals[i][1]>e.get(e.size()-1)){
                        e.remove(e.size()-1);
                        e.add(intervals[i][1]);
                    }
                    
                }
                else{
                    s.add(intervals[i][0]);
                    e.add(intervals[i][1]);
                }
        }
        ArrayList<int[]> answer=new ArrayList<>();
        for(int i=0;i<s.size();i++){
                int[] sample=new int[2];
                sample[0]=s.get(i);
                sample[1]=e.get(i);
                answer.add(sample);
        }
        return answer.toArray(new int[answer.size()][]);
    }
}