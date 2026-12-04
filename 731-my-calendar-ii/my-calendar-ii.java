class MyCalendarTwo {
    List<int[]> booking;
    List<int[]> overlapping;
    public MyCalendarTwo() {
        booking=new ArrayList<>();
        overlapping=new ArrayList<>();
    }
    
    public boolean book(int startTime, int endTime) {
        for(int[] overlap:overlapping){
            if(startTime<overlap[1] && endTime>overlap[0]){
                return false;
            }
        }
        for(int[] book:booking){
            int overlapstart=Math.max(startTime,book[0]);
            int overlapend=Math.min(endTime,book[1]);
            if(overlapstart<overlapend){
                overlapping.add(new int[]{overlapstart,overlapend});
            }
        }
        booking.add(new int[]{startTime,endTime});
        return true;
    }
}

/**
 * Your MyCalendarTwo object will be instantiated and called as such:
 * MyCalendarTwo obj = new MyCalendarTwo();
 * boolean param_1 = obj.book(startTime,endTime);
 */