class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anag = new HashMap<>();
        List<List<String>> res= new ArrayList<>();

        for (int i = 0; i < strs.length; i++) {
            String t = sortString(strs[i]);
            anag.computeIfAbsent(t, k -> new ArrayList<>()).add(strs[i]);
        }
        anag.forEach((key, value) -> {
            res.add(value);
        });
        return res;
    }

    public String sortString(String st) {
        char[] stChars = st.toCharArray();
        Arrays.sort(stChars);
        return new String(stChars);
    }
}
