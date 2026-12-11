import java.util.*;

public class Problem1 {

    public static void groupAnagrams(String[] words) {

        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for (String word : words) {

            char[] letters = word.toCharArray();

            Arrays.sort(letters);

            String key = new String(letters);

            map.putIfAbsent(key, new ArrayList<>());

            map.get(key).add(word);
        }

        for (ArrayList<String> group : map.values()) {
            System.out.println(group);
        }
    }

    public static void main(String[] args) {

        String[] words = {
                "ladder", "stairs", "elbow", "rooster",
                "house", "below"
        };

        groupAnagrams(words);
    }
}
