//lc 2006 t.c ->O(n) and s.c ->O(n)\class Solution {
    public int countKDifference(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //         if(Math.abs(nums[i]-nums[j])  == k){
        //             count++;
        //         }
        //     }
        // }

        Map<Integer,Integer> m = new HashMap<>();
        for(int i : nums){
            m.put(i,m.getOrDefault(i,0)+1);
        }
        for(int i=0;i<n;i++){
            if(m.containsKey(nums[i] - k)){
                count = count+m.get(nums[i] - k);
            }
        }
        return count;
    }
} 
