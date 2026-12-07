class PrefixTree {

    class Trie {
        Map<Character, Trie> children;
        boolean end;

        public Trie(){
            children = new HashMap<>();
            end = false;
        }
    }

    Trie head;

    public PrefixTree() {
        head = new Trie();
    }

    public void insert(String word) {
        Trie cur = head;
        for(char c : word.toCharArray()){
            if(!cur.children.containsKey(c)) cur.children.put(c, new Trie());
            cur = cur.children.get(c);
        }
        cur.end = true;
    }

    public boolean search(String word) {
        Trie cur = head;
        for(char c : word.toCharArray()){
            if(!cur.children.containsKey(c)) return false;
            cur = cur.children.get(c);
        }
        return cur.end;
    }

    public boolean startsWith(String prefix) {
        Trie cur = head;
        for(char c : prefix.toCharArray()){
            if(!cur.children.containsKey(c)) return false;
            cur = cur.children.get(c);
        }
        return true;
    }
}
