import java.util.ArrayList;

public class Task11 {
    public static void main(String[] args) {
        ArrayList<String> countries1 = new ArrayList<>();
        countries1.add("USA");
        countries1.add("France");
        countries1.add("Japan");

        ArrayList<String> countries2 = new ArrayList<>();
        countries2.add("France");
        countries2.add("Germany");
        countries2.add("Japan");

        ArrayList<String> common = new ArrayList<>();

        for (String country : countries1) {
            if (countries2.contains(country)) {
                common.add(country);
            }
        }

        System.out.println(common);
    }
}




public class Task12 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Anna");
        names.add("Mark");
        names.add("John");
        names.add("Kate");

        names.removeIf(name -> name.length() % 2 == 0);

        System.out.println(names);
    }
}





public class Task13 {
    public static void main(String[] args) {
        ArrayList<String> songs = new ArrayList<>();
        songs.add("Hello");
        songs.add("Sky");
        songs.add("Beautiful Day");

        String shortest = songs.get(0);

        for (String song : songs) {
            if (song.length() < shortest.length()) {
                shortest = song;
            }
        }

        System.out.println(shortest);
    }
}





public class Task14 {
    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<>();
        words.add("apple");
        words.add("banana");
        words.add("orange");

        for (int i = 0; i < words.size(); i++) {
            words.set(i, words.get(i).replaceAll("[AEIOUaeiou]", "*"));
        }

        System.out.println(words);
    }
}





public class Task15 {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);

        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();

        for (int n : numbers) {
            if (n % 2 == 0) {
                even.add(n);
            } else {
                odd.add(n);
            }
        }

        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }
}





public class Task16 {
    public static void main(String[] args) {
        ArrayList<String> days = new ArrayList<>();
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");

        Collections.rotate(days, 2);

        System.out.println(days);
    }
}





public class Task17 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Alex");
        students.add(null);
        students.add("Maria");
        students.add(null);

        students.removeIf(name -> name == null);

        System.out.println(students);
    }
}




public class Task18 {
    public static void main(String[] args) {
        ArrayList<String> movies = new ArrayList<>();
        movies.add("Up");
        movies.add("Avatar");
        movies.add("The Dark Knight");

        movies.sort((a, b) -> b.length() - a.length());

        System.out.println(movies.get(1));
    }
}






public class Task19 {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Kiwi");

        ArrayList<Integer> lengths = new ArrayList<>();

        for (String fruit : fruits) {
            lengths.add(fruit.length());
        }

        System.out.println(lengths);
    }
}




public class Task20 {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> departments = new ArrayList<>();

        ArrayList<String> it = new ArrayList<>();
        it.add("Alice");
        it.add("Bob");

        ArrayList<String> hr = new ArrayList<>();
        hr.add("John");
        hr.add("Emma");

        departments.add(it);
        departments.add(hr);

        for (ArrayList<String> dept : departments) {
            System.out.println(dept);
        }
    }
}





