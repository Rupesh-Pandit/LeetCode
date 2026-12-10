class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set = new HashSet<>(wordList);
        Queue<String> q = new LinkedList<>();

        q.add(beginWord);
        int level = 0;

        if (!set.contains(endWord))
            return level;

        while (!q.isEmpty()) {
            int len = q.size();
            level++;
            for (int i = 0; i < len; i++) {
                String word = q.remove();
                if (word.equals(endWord))
                    return level;
                char chars[] = word.toCharArray();

                for (int j = 0; j < chars.length; j++) {
                    char orginal = chars[j];
                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        chars[j] = ch;
                        String next = new String(chars);
                        if (set.contains(next)) {
                            q.add(next);
                            set.remove(next);
                        }
                    }
                        chars[j] = orginal;
                }
            }
        }
        return 0;
    }
}