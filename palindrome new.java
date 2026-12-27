//lc 46
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> l = new ArrayList<>();
        int n = nums.length;
        boolean[] freq = new boolean[n];
        permute(nums,l,res,freq);
        return res;
    }
    private void permute(int[] arr,List<Integer> l,List<List<Integer>> res,boolean[] freq){
        if(l.size() == arr.length){
            res.add(new ArrayList<>(l));
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(!freq[i]){
                freq[i] = true;
                l.add(arr[i]);
                permute(arr,l,res,freq);
                l.remove(l.size()-1);
                freq[i] = false;
            }
        }
    }
}
