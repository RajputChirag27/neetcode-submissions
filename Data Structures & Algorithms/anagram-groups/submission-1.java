class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();

        for(int i=0; i<strs.length; i++){
            char [] c = strs[i].toCharArray();
            Arrays.sort(c);
            String sortedStr = new String(c);

            if(!map.containsKey(sortedStr)){
                map.put(sortedStr, new ArrayList<>());
            }

            map.get(sortedStr).add(strs[i]);
        }

        return new ArrayList<>(map.values());
    }
}
