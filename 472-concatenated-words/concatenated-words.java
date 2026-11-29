class Solution {
    public HashMap<String, Boolean>map = new HashMap<>();
    public HashSet<String>set = new HashSet<>();

   public boolean isConcatinated(String word){
    if(map.containsKey(word)) return map.get(word);

    for(int i=0; i<word.length(); i++){
        String prefix = word.substring(0, i+1);
        String suffix = word.substring(i+1, word.length());

        if(set.contains(prefix) && set.contains(suffix) || set.contains(prefix) && isConcatinated(suffix)){
        map.put(word, true);
        return true;
        }
    }
    map.put(word, false);
    return false;
   }

    public List<String> findAllConcatenatedWordsInADict(String[] words) {
       List<String> list = new ArrayList<>();
        for(int i=0; i<words.length; i++){
            set.add(words[i]);
           
        }

        for(int i=0; i<words.length; i++){
            if(isConcatinated(words[i]))
            list.add(words[i]);
        }
        return list;
    }
}