import java.util.Map;

class SqueakyClean {
    // For simplicity we will only be replacing
    // `4`, `3`, `0`, `1` and `7` with
    // `a`, `e`, `o`, `l`, and `t`, respectively.
    static String clean(String identifier) {
        char[] chars = identifier.toCharArray();
        StringBuilder stringBuilder = new StringBuilder();
        boolean capitalizeNextLetter = false;

        Map<Integer, Character> changeMap = Map.of(4, 'a',
                3, 'e',
                0, 'o',
                1, 'l',
                7, 't');
        for (int i = 0; i < chars.length; i++) {
            char ch = chars[i];
            System.out.println(ch);
            if (ch == ' ') {
                stringBuilder.append('_');
            } else if (ch == '-') {
                capitalizeNextLetter = true;
            } else if (capitalizeNextLetter == true) {
                stringBuilder.append(Character.toUpperCase(ch));
                capitalizeNextLetter = false;
            } else if (Character.isDigit(ch) && changeMap.containsKey(Character.getNumericValue(ch))) {
                stringBuilder.append(changeMap.get(Character.getNumericValue(ch)));
            } else if (Character.isLetter(ch)) {
                stringBuilder.append(ch);
            }
        }
        return stringBuilder.toString();
    }
}
