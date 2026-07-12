class Solution {
    public int longestSubarray(int[] nums) {
        // Init
        int maxLength = 0;
        int startIdx = 0;
        int curZeroIdx = -1;

        // Expand
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                continue;
            } else if (nums[i] == 0 && curZeroIdx == -1) {
                curZeroIdx = i;
            } else {
                int curLength = i - startIdx - 1;
                maxLength = curLength > maxLength ? curLength : maxLength;
                startIdx = curZeroIdx + 1;
                curZeroIdx = i;
            }
        }
        // Handle the case where the longest subarray is at the end
        int curLength = nums.length - startIdx - 1;
        maxLength = curLength > maxLength ? curLength : maxLength;
        return maxLength;
    }
}

public class SolutionMain {
    public static void main(String[] args) {
        System.out.println((new Solution()).longestSubarray(new int[] { 0, 1, 1, 1, 0, 1, 1, 0, 1 }));
    }
}