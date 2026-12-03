/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        int size = intervals.size();
        int[] startTime = new int[size];
        int[] endTime = new int[size];
        
        for(int i=0; i<size; i++){
            startTime[i]=intervals.get(i).start;
            endTime[i]=intervals.get(i).end;
        }

        Arrays.sort(startTime);
        Arrays.sort(endTime);
        
        int minMeetingRooms=0;
        int count = 0;

        int i = 0;
        int j = 0;
        while(i<size){

            if(startTime[i]<endTime[j]){
                i++;
                count++;
                minMeetingRooms = Math.max(minMeetingRooms,count);
            }else if (startTime[i]>=endTime[j]){
                j++;
                count--;
            }
        }

        return minMeetingRooms;
    
    }
}
