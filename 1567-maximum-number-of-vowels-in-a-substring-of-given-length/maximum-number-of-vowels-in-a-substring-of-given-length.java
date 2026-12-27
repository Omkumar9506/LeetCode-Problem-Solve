class Solution {
    public int maxVowels(String s, int k) {
        int currCnt = 0;
        int maxCnt = 0;

        for(int i=0; i<k; i++){
            if(isVowel(s.charAt(i))){
                currCnt++;
            }
        }

        maxCnt = currCnt;
        for(int i=k; i<s.length(); i++){
            if(isVowel(s.charAt(i))){
                currCnt++;
            }

            if(isVowel(s.charAt(i-k))){
                currCnt--;
            }

            maxCnt = Math.max(maxCnt, currCnt);
        }
        return maxCnt;
    }


    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}