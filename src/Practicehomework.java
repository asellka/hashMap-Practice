import java.util.*;

public class Practicehomework {
    public static void main(String[] args) {

        System.out.println("===== 1–11 Student Map Practice =====");

        // 1. Create & Put
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Aida", 85);
        students.put("Azat", 92);
        students.put("Dana", 77);
        System.out.println("Initial map: " + students);

        // 2. Get & containsKey
        System.out.println("Aida score: " + students.get("Aida"));
        System.out.println("Mira exists? " + students.containsKey("Mira"));

        // 3. Update value
        Integer oldValue = students.put("Dana", 80);
        System.out.println("Old Dana score: " + oldValue);
        System.out.println("Updated map: " + students);

        // 4. Remove by key
        students.remove("Azat");
        System.out.println("After removing Azat: " + students);

        // 5. isEmpty & clear
        System.out.println("Is empty? " + students.isEmpty());

        // 6. getOrDefault
        int miraScore = students.getOrDefault("Mira", -1);
        System.out.println("Mira score: " + miraScore);

        // 7. putIfAbsent
        students.putIfAbsent("Aida", 90);
        students.putIfAbsent("Mira", 88);
        System.out.println("After putIfAbsent: " + students);

        // 8. replace
        students.replace("Aida", 85, 86);
        students.replace("Mira", 91);
        System.out.println("After replace: " + students);

        // 9. Iterate
        for (String key : students.keySet())
            System.out.println("Key: " + key);

        for (Integer value : students.values())
            System.out.println("Value: " + value);

        for (Map.Entry<String, Integer> entry : students.entrySet())
            System.out.println(entry.getKey() + " -> " + entry.getValue());

        // 10. Count >= 80
        int count = 0;
        for (int score : students.values())
            if (score >= 80) count++;
        System.out.println("Students with score >= 80: " + count);

        // 11. Find max
        int max = Integer.MIN_VALUE;
        String topStudent = "";
        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                topStudent = entry.getKey();
            }
        }
        System.out.println("Top student: " + topStudent + " with score " + max);


        System.out.println("\n===== 12 Word Frequency =====");

        String text = "Java is fun and Java is powerful and fun";
        String[] words = text.toLowerCase().split(" ");
        HashMap<String, Integer> wordMap = new HashMap<>();
        for (String word : words)
            wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
        System.out.println(wordMap);


        System.out.println("\n===== 13 Character Frequency =====");

        String str = "Mississippi";
        HashMap<Character, Integer> charMap = new HashMap<>();
        for (char c : str.toCharArray())
            charMap.put(c, charMap.getOrDefault(c, 0) + 1);
        System.out.println(charMap);


        System.out.println("\n===== 14 Group Words by Length =====");

        String[] arr = {"hi", "book", "java", "sun", "loop", "map"};
        HashMap<Integer, ArrayList<String>> lengthMap = new HashMap<>();
        for (String word : arr)
            lengthMap.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word);
        System.out.println(lengthMap);


        System.out.println("\n===== 15 First Non-Repeating Character =====");

        String s = "swiss";
        HashMap<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray())
            freq.put(c, freq.getOrDefault(c, 0) + 1);

        for (char c : s.toCharArray()) {
            if (freq.get(c) == 1) {
                System.out.println("First non-repeating: " + c);
                break;
            }
        }


        System.out.println("\n===== 16 Two Sum =====");

        int[] nums = {2, 7, 11, 15};
        int target = 9;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement))
                System.out.println("Indexes: " + map.get(complement) + ", " + i);
            map.put(nums[i], i);
        }


        System.out.println("\n===== 17 Detect Duplicates =====");

        String[] fruits = {"apple", "banana", "apple", "orange", "banana", "kiwi"};
        HashMap<String, Integer> fruitMap = new HashMap<>();
        for (String fruit : fruits)
            fruitMap.put(fruit, fruitMap.getOrDefault(fruit, 0) + 1);

        for (Map.Entry<String, Integer> entry : fruitMap.entrySet())
            if (entry.getValue() > 1)
                System.out.println("Duplicate: " + entry.getKey());


        System.out.println("\n===== 18 Equals & Order =====");

        HashMap<String, Integer> map1 = new HashMap<>();
        map1.put("Aida", 85);
        map1.put("Dana", 80);

        HashMap<String, Integer> map2 = new HashMap<>();
        map2.put("Dana", 80);
        map2.put("Aida", 85);

        System.out.println("Maps equal? " + map1.equals(map2));


        System.out.println("\n===== 19 Remove Conditionally =====");

        HashMap<String, Integer> removeMap = new HashMap<>();
        removeMap.put("Aida", 85);
        removeMap.put("Dana", 50);
        removeMap.put("Azat", 40);

        Iterator<Map.Entry<String, Integer>> iterator = removeMap.entrySet().iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getValue() < 60)
                iterator.remove();
        }
        System.out.println(removeMap);


        System.out.println("\n===== 20 Merge Scores =====");

        HashMap<String, Integer> scores1 = new HashMap<>();
        scores1.put("Aida", 40);
        scores1.put("Azat", 35);

        HashMap<String, Integer> scores2 = new HashMap<>();
        scores2.put("Azat", 50);
        scores2.put("Dana", 45);

        for (Map.Entry<String, Integer> entry : scores2.entrySet())
            scores1.merge(entry.getKey(), entry.getValue(), Integer::sum);

        System.out.println(scores1);


        System.out.println("\n===== 21 Invert Map =====");

        HashMap<String, Integer> students2 = new HashMap<>();
        students2.put("Aida", 90);
        students2.put("Dana", 90);
        students2.put("Azat", 80);

        HashMap<Integer, List<String>> inverted = new HashMap<>();
        for (Map.Entry<String, Integer> entry : students2.entrySet())
            inverted.computeIfAbsent(entry.getValue(), k -> new ArrayList<>())
                    .add(entry.getKey());

        System.out.println(inverted);


        System.out.println("\n===== 22 Top-K Frequent Words =====");

        String text2 = "java is fun and java is powerful and fun java";
        String[] words2 = text2.split(" ");
        HashMap<String, Integer> freqMap = new HashMap<>();

        for (String word : words2)
            freqMap.put(word, freqMap.getOrDefault(word, 0) + 1);

        List<Map.Entry<String, Integer>> list = new ArrayList<>(freqMap.entrySet());
        list.sort((a, b) -> b.getValue() - a.getValue());

        for (int i = 0; i < 2 && i < list.size(); i++)
            System.out.println(list.get(i).getKey() + " -> " + list.get(i).getValue());
    }
}
