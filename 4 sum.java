//lc 18  //user input version
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> tokens = new ArrayList<>();
        while (sc.hasNextInt()) {
            tokens.add(sc.nextInt());
        }
        if (tokens.size() < 5) {
            System.out.print("[]");
            return;
        }

        int target = tokens.remove(tokens.size() - 1);
        System.out.print(func(tokens, target));
    }

    public static List<List<Integer>> func(List<Integer> nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.size();
        if (n < 4) return res;

        Collections.sort(nums);

        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums.get(i).equals(nums.get(i - 1))) continue;

            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums.get(j).equals(nums.get(j - 1))) continue;

                int k = j + 1;
                int l = n - 1;

                while (k < l) {
                    long sum = (long) nums.get(i) + nums.get(j) + nums.get(k) + nums.get(l);
                    if (sum < target) {
                        k++;
                    } else if (sum > target) {
                        l--;
                    } else {
                        res.add(Arrays.asList(nums.get(i), nums.get(j), nums.get(k), nums.get(l)));
                        int kv = nums.get(k);
                        int lv = nums.get(l);
                        while (k < l && nums.get(k) == kv) k++;
                        while (k < l && nums.get(l) == lv) l--;
                    }
                }
            }
        }
        return res;
    }
}

//lc version
class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        if (n < 4) return ans;
        Arrays.sort(nums);
        for(int i=0;i<n-3;i++){
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for(int j=i+1;j<n-2;j++){
                if(j>(i+1) && nums[j]==nums[j-1]) continue;
                int k = j+1;
                int l = n-1;
                while(k<l){
                    long sum = (long) nums[i]+nums[j]+nums[k]+nums[l];
                    if(sum<target){
                        k++;
                    }
                    else if(sum>target){
                        l--;
                    }
                    else{
                        ans.add(Arrays.asList(nums[i],nums[j],nums[k],nums[l]));
                        k++;
                        l--;
                        while(k<l && nums[k]==nums[k-1]) k++;
                        while(k<l && nums[l]==nums[l+1]) l--;
                    }
                }
            }
        }
        return ans;
    }
}
