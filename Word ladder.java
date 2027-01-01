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



//user input
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

public class WordLadder {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        if(!sc.hasNext()) return;
        String beginWord = sc.next();
        if(!sc.hasNext()) return;
        String endWord = sc.next();
        int n = sc.nextInt();

        List<String> words = new ArrayList<>();
        for (int i = 0; i < n && sc.hasNext(); i++) {
            words.add(sc.next());
        }
        System.out.print(func(beginWord,endWord,words));
    }
    public static int func(String beginWord,String endWord,List<String> words){
        Queue<pair> q = new LinkedList<>();
        q.add(new pair(beginWord,1));
        Set<String> st = new HashSet<>(words);
        // int len = words.length();
        // for(int i=0;i<len;i++){
        //     st.get(words.get(i));
        // }
        st.remove(beginWord);
        while(!q.isEmpty()){
            pair curr = q.poll();
            String word = curr.first;
            int steps = curr.second;
            if(word.equals(endWord)) return steps;
            char[] replacedCharArray = word.toCharArray();
            for(int i=0;i<word.length();i++){
                char original = replacedCharArray[i];
                for(char ch = 'a';ch<='z';ch++){
                    
                    replacedCharArray[i] = ch;
                    String replacedWord = new String(replacedCharArray);
                    if(st.contains(replacedWord) == true){
                        st.remove(replacedWord);
                        q.add(new pair(replacedWord,steps+1));
                    }
                }
                replacedCharArray[i] = original;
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

