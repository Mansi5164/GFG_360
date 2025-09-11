class Solution {
    public boolean isVowel(char ch){
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
    public String sortVowels(String s) {
        int n = s.length();
        if(n == 1) return s;
        List<Character> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(isVowel(ch)){
                list.add(ch);
            }
        }
        Collections.sort(list);
        StringBuilder sb = new StringBuilder();
        sb.append(s);
        int j = 0;
        for(int i =0; i<n;i++){
            char ch = sb.charAt(i);
            if(isVowel(ch)){
                sb.setCharAt(i,list.get(j));
                j++;
            }
        }
        return sb.toString();
    }
}