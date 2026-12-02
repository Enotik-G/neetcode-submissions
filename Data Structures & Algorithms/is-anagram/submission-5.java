class Solution {
    public boolean isAnagram(String s, String t) {
        char[] charS = s.toCharArray();
        char[] charT = t.toCharArray();

        if(charS.length != charT.length) {
            return false;
        }

        Map<Character, Integer> cnt1 = new HashMap<>();
        Map<Character, Integer> cnt2 = new HashMap<>();

        for(int i = 0; i < charS.length; i++) {
            cnt1.put(charS[i], cnt1.getOrDefault(charS[i], 0) + 1);
        }

        for(int i = 0; i < charT.length; i++) {
            cnt2.put(charT[i], cnt2.getOrDefault(charT[i], 0) + 1);
        }

        return cnt1.equals(cnt2);

        }
    }

