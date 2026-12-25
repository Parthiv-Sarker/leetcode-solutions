class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int result[][] = new int[intervals.length + 1][2];

        // Insert newInterval in the correct position...
        int k = 0;
        boolean isInserted = false;

        for(int arr[] : intervals){
            if(arr[0] >= newInterval[0] && !isInserted){
                result[k++] = newInterval;
                isInserted = true;
            }

            result[k++] = arr;
        }
        
        // Edge case
        if(!isInserted){
            result[k] = newInterval;
        }

        // Merge the intervals so that no overlapping exists...
        int ans[][] = new int[result.length + 1][2];
        
        k = 0;
        ans[k++] = result[0];

        for(int i = 1; i < result.length; i++){
            int current[] = result[i];
            int last[] = ans[k - 1];

            if(current[0] <= last[1]){
                last[1] = Math.max(last[1], current[1]);
            }else{
                ans[k++] = current;
            }
        }

        return Arrays.copyOf(ans, k);
    }
}