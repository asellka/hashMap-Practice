import java.util.ArrayList;
import java.util.Arrays;

public class Task6 {
    public static void main(String[] args) {
        ArrayList<String> sports = new ArrayList<>();
        sports.add("Football");
        sports.add("Tennis");
        sports.add("Basketball");

        ArrayList<String> subList = new ArrayList<>(
                Arrays.asList("Football", "Tennis")
        );

        System.out.println(sports.containsAll(subList));
    }
}




public class Task7 {
    public static void main(String[] args) {
        ArrayList<String> flowers = new ArrayList<>();
        flowers.add("Rose");
        flowers.add("Lily");
        flowers.add("Rose");

        int first = flowers.indexOf("Rose");
        int last = flowers.lastIndexOf("Rose");

        System.out.println("First index: " + first);
        System.out.println("Last index: " + last);
    }
}




public class Task8 {
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>();
        animals.add("Cat");
        animals.add("Dog");
        animals.add("Cat");

        ArrayList<String> uniqueAnimals =
                new ArrayList<>(new HashSet<>(animals));

        System.out.println(uniqueAnimals);
    }
}





public class Task9 {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();
        cities.add("London");
        cities.add("Paris");

        String[] array = cities.toArray(new String[0]);

        for (String city : array) {
            System.out.println(city);
        }
    }
}





public class Task10 {
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4};

        ArrayList<Integer> list =
                new ArrayList<>(Arrays.asList(numbers));

        System.out.println(list);
    }
}




