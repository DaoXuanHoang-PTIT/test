import java.util.*;

public class Xulivanban {

    public static boolean isValidSentence(String s) {
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) return true;
        }
        return false;
    }

    public static String normalize(String s) {
        String[] parts = s.trim().toLowerCase().split("\\s+");
        if (parts.length == 0) return "";

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) sb.append(" ");
            sb.append(parts[i]);
        }

        sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)));
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder raw = new StringBuilder();

        while (sc.hasNextLine()) {
            raw.append(sc.nextLine()).append(" ");
        }

        String text = raw.toString();

        List<String> result = new ArrayList<>();

        StringBuilder current = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (c == '.' || c == '?' || c == '!') {

                String sentence = current.toString().trim();
                if (isValidSentence(sentence)) {
                    result.add(normalize(sentence));
                }
                current.setLength(0);
            } else {
                current.append(c);
            }
        }

        String last = current.toString().trim();
        if (isValidSentence(last)) {
            result.add(normalize(last));
        }

        for (String s : result) {
            System.out.println(s);
        }
    }
}
