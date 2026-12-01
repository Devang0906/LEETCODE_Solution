class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        //     TLE
        // int n = nums.length;
        // int[] ans = new int[n - k + 1];
        // for (int i = 0; i < n - k + 1; i++) {
        //     int end = i + k - 1;
        //     int max = nums[i];
        //     for (int j = i + 1; j <= end; j++) {
        //         if (nums[j] > max) {
        //             max = nums[j];
        //         }
        //     }
        //     ans[i] = max;
        // }
        // return ans;
        int n=nums.length;
        int[] r=new int[n-k+1];
        Deque<Integer>q=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!q.isEmpty() && q.peek()<i-k+1){
                q.poll();
            }
            while(!q.isEmpty() && nums[q.peekLast()]<nums[i]){
                q.pollLast();
            }
            q.offer(i);
            if(i>=k-1){
                r[i-k+1]=nums[q.peek()];
            }
        }
        return r;
        
    }
}
