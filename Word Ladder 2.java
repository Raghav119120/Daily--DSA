//lc t.c ->O(n*l*26) s.c ->O(n)
class Solution {
    String b;
    List<List<String>> ans;
    HashMap<String,Integer> map;
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Set<String> st = new HashSet<>();
        int len = wordList.size();
        for(int i=0;i<len;i++){
            st.add(wordList.get(i));
        }
        Queue<String> q = new LinkedList<>();
        b = beginWord;
        q.add(beginWord);
        map = new HashMap<>();
        map.put(beginWord,1);
        int sizee = beginWord.length();
        st.remove(beginWord);
        while(!q.isEmpty()){
            String word = q.peek();
            int steps = map.get(word);
            q.remove();
            if(word.equals(endWord)) break;
            for(int i=0;i<sizee;i++){
                for(char ch = 'a';ch<='z';ch++){
                    char replacedCharArray[] = word.toCharArray();
                    replacedCharArray[i] = ch;
                    String replacedWord = new String(replacedCharArray);
                    if(st.contains(replacedWord) == true){
                        q.add(replacedWord);
                        st.remove(replacedWord);
                        map.put(replacedWord,steps+1);

                    }
                }
            }
        }
        ans = new ArrayList<>();
        if(map.containsKey(endWord) == true){
            List<String> seq = new ArrayList<>();
            seq.add(endWord);
            dfs(endWord,seq);

        }
        return ans;
    }
    private void dfs(String endword,List<String> seq){
        if(endword.equals(b)){
            List<String> dup = new ArrayList<>(seq);
            Collections.reverse(dup);
            ans.add(dup);
            return;
        }
        int steps = map.get(endword);
        int sz = endword.length();
        for(int i=0;i<sz;i++){
            for(char ch = 'a';ch<='z';ch++){
                char replacedCharArray[] = endword.toCharArray();
                replacedCharArray[i] = ch;
                String replacedWord = new String(replacedCharArray);
                if(map.containsKey(replacedWord)
                  && map.get(replacedWord)+1 == steps){
                        seq.add(replacedWord);
                        dfs(replacedWord,seq);
                        seq.remove(seq.size()-1);
                }
            }
        }
    }
}
