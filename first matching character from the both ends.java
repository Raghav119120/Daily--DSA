//lc 3884 t.c ->O(n/2) s.c ->O(1)
class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for(int i=0;i<=n/2;i++){
            //for(int j=n-1;j>=0;j--){
                //char ch1 = s.charAt(i);
                //char ch2 = s.charAt(j);
                if(s.charAt(i) == s.charAt(n-i-1)){
                    return i;
                }
                // else{
                //     i++;
                //     j--;
                // }
            //}
        }
        return -1;
    }
}
