class Solution {
    public int[][] merge(int[][] intervals) {
        if(intervals.length <= 1){
            return intervals;
        }

        int result[][] = new int[intervals.length][2];

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int k = 0;
        result[k++] = intervals[0];

        for(int i = 1; i < intervals.length; i++){
            int last[] = result[k - 1];
            int current[] = intervals[i];

            if(current[0] <= last[1]){
                last[1] = Math.max(last[1], current[1]);
            }else{
                result[k++] = current;
            }
        }

        return Arrays.copyOf(result, k);
    }
}