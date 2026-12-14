//lc 4140 t.c ->O(n) s.c ->O(1)
class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = digit(nums[i]);

        }
        int[] count = new int[82];
        long ans = 0;
        for(int j=0;j<n;j++){
            int i = j-d;
            if(i>=0){
                count[arr[i]]++;
            }
            ans += count[arr[j]];
        }
        return ans;
    }
    private int digit(int num){
        int sum = 0;
        while(num>0){
            int d = num%10;
            sum += d;
            num = num/10;
        }
        return sum;
    }
}
