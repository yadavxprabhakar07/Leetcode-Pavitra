class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0;i<chars.length();i++){
            map.put(chars.charAt(i),limits[i]);

        }
        int score = 0;
        for(char ch : word.toCharArray()){
            if(map.getOrDefault(ch,0)>0){
                map.put(ch,map.get(ch)-1);
                score++;
            }
        }
        return score;
    }
}