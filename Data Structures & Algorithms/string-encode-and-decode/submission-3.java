class Solution {

    public String encode(List<String> strs) {
        StringBuilder builder = new StringBuilder();
        for (String current: strs) {
            builder.append(current.length());
            builder.append('#');
            builder.append(current);
        }
        return builder.toString();
    }

    public List<String> decode(String str) {
        StringBuilder builder = new StringBuilder();
        List<String> result = new ArrayList<>();
        int index = 0;
        while (index < str.length()) {
            int length = 0;
            while (Character.isDigit(str.charAt(index))) {
                length = (length * 10) + str.charAt(index++) - '0';
            }
            index++;
            result.add(str.substring(index, index + length));
            index += length;
        }
        return result;
    }
}
