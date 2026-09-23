public class CreatingATrie {
    static class Node {
        Node childern[] = new Node[26];
        boolean eow = false;

        Node() {
            for(int i=0; i<26; i++) {
                childern[i] = null;
            }
        }
    }

    public static Node root = new Node();

    public static void insert(String word) { //O(L) where L is the length of largest word
        Node curr = root;
        for(int level=0; level<word.length(); level++) {
            int idx = word.charAt(level) - 'a';
            if(curr.childern[idx] == null) {
                curr.childern[idx] = new Node();
            }
            curr = curr.childern[idx];
        }

        curr.eow = true;
    }

    public static boolean search(String key) { //O(L)
        Node curr = root;
        for(int level = 0; level<key.length(); level++) {
            int idx = key.charAt(level) - 'a';
            if(curr.childern[idx] == null) {
                return false;
            }

            curr= curr.childern[idx];
        }

        return curr.eow ==true;
    }

    public static boolean wordBreak(String key) { //O(L)
        if(key.length() == 0) {
            return true;
        }
        for(int i=1; i<=key.length(); i++) {
            if(search(key.substring(0, i)) &&
                wordBreak(key.substring(i))) {
                    return true;
            }
        }

        return false;
    }

    public static boolean startWith(String prefix) { //O(L) L - length of the prefix
        Node curr = root;

        for(int i=0; i<prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';

            if(curr.childern[idx] == null) {
                return false;
            }

            curr = curr.childern[idx];
        }

        return true;
    }

    public static int countNodes(Node root) {
        if(root == null) {
            return 0;
        }

        int count = 0;
        for(int i=0; i<26; i++) {
            if(root.childern[i] != null) {
                count += countNodes(root.childern[i]);
            }
        }

        return count+1;
    }

    public static String ans = "";
    public static void longestWord(Node root, StringBuilder temp) {
        if(root == null) {
            return;
        }

        for(int i=0; i<26; i++) {
            if(root.childern[i] != null && root.childern[i].eow == true) {
                char ch = (char)(i+'a');
                temp.append(ch);
                if(temp.length() > ans.length()) {
                    ans = temp.toString();
                }
                longestWord(root.childern[i], temp);
                temp.deleteCharAt(temp.length()-1); //backtrack

            }
        }
    }

    public static void main(String args[]) {
    //    String words[] = {"the", "a", "there", "their", "any", "thee"};
    //    for(int i=0; i<words.length; i++) {
    //        insert(words[i]);
    //    }

    //    System.out.println(search("thee"));
    //    System.out.println(search("theer"));


//        String arr[] = {"i","like", "sam","samsung","mobile", "ice"};
//        for(int i=0; i<arr.length; i++) {
//            insert(arr[i]);
//        }
//
//        String key ="ilikesam";
//        System.out.println(wordBreak(key));


//        String words[] = {"apple", "app", "mango", "man", "woman"};
//        String prefix1 = "app";
//        String prefix2 = "moon";
//
//        for(int i=0; i<words.length; i++) {
//            insert(words[i]);
//        }
//
//        System.out.println(startWith(prefix1));
//        System.out.println(startWith(prefix2));


//        String str = "apple"; //ans = 10
//
//        //suffix -> insert in trie
//        for(int i=0; i<str.length(); i++) {
//            String suffix = str.substring(i);
//            insert(suffix);
//        }
//
//        System.out.println(countNodes(root));

        String words[] = {"a", "banana", "app", "appl", "ap", "apply", "apple"};

        for(int i=0; i<words.length; i++) {
            insert(words[i]);
        }

        longestWord(root, new StringBuilder(""));
        System.out.println(ans);
    }
}
