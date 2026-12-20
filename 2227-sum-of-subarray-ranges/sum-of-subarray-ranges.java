class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        int[] stack = new int[n];
        int top = 0;
        long answer = 0;

        for (int i = 0; i <= n; i++) {
            while (top > 0 && (i == n || nums[stack[top - 1]] <= nums[i])) {
                int mid = stack[--top];
                int left = top == 0 ? -1 : stack[top - 1];
                answer += (long) nums[mid] * (mid - left) * (i - mid);
            }
            if (i < n) stack[top++] = i;
        }

        top = 0;
        for (int i = 0; i <= n; i++) {
            while (top > 0 && (i == n || nums[stack[top - 1]] >= nums[i])) {
                int mid = stack[--top];
                int left = top == 0 ? -1 : stack[top - 1];
                answer -= (long) nums[mid] * (mid - left) * (i - mid);
            }
            if (i < n) stack[top++] = i;
        }
        return answer;
    }
}