class Solution {

    public String encode(List<String> strs) {
        StringBuilder encode = new StringBuilder();
        for( String s : strs){
            encode.append(s.length()).append("#").append(s);
        }
        return encode.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0; 
        while (i < str.length()) {
            int hashIndex = str.indexOf('#', i);
            int length = Integer.parseInt(str.substring(i, hashIndex));
            int wordStart = hashIndex + 1;
            int wordEnd = wordStart + length;
            result.add(str.substring(wordStart, wordEnd));
            i = wordEnd;
        }
        return result;
    }
}
