//LC 127 t.c ->O(log n*word.length*26*n) s.c ->O(n)
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<pair> q = new LinkedList<>();
        q.add(new pair(beginWord,1));
        Set<String> st = new HashSet<>();
        int len = wordList.size();
        for(int i=0;i<len;i++){
            st.add(wordList.get(i));
        }
        st.remove(beginWord);
        while(!q.isEmpty()){
            String word = q.peek().first;
            int steps = q.peek().second;
            q.remove();
            if(word.equals(endWord) == true) return steps;
            for(int i=0;i<word.length();i++){
                for(char ch = 'a';ch<='z';ch++){
                    char replaced[] = word.toCharArray();
                    replaced[i] = ch;
                    String replacedWord = new String(replaced);
                    if(st.contains(replacedWord) == true){
                        st.remove(replacedWord);
                        q.add(new pair(replacedWord,steps+1));
                    }
                }
            }
        }
        return 0;
    }
}
class pair{
    String first;
    int second;
    pair(String _first,int _second){
        this.first = _first;
        this.second = _second;
    }
}
