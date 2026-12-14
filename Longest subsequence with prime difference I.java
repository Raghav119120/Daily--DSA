//lc 4139 t.c and s.c ->O(1)
class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        return ((n-1)/2)+1;
    }
}
