class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        List<Integer> ls = new ArrayList<>(map.values());

        Collections.sort(ls);

        int diff = ls.size() - k;

        if (diff <= 0)
            return 0;

        int ans = 0;

        for (int i = 0; i < diff; i++) {
            ans += ls.get(i);
        }

        return ans;
    }
}
