import java.util.ArrayList;
import java.util.HashSet;

public class Task1 {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("Book A");
        list1.add("Book B");

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("Book B");
        list2.add("Book C");

        HashSet<String> set = new HashSet<>();
        set.addAll(list1);
        set.addAll(list2);

        ArrayList<String> result = new ArrayList<>(set);
        System.out.println(result);
    }
}




Task2
    public static void main(String[] args) {
        ArrayList<String> movies = new ArrayList<>();
        movies.add("Titanic");
        movies.add("The Lord of the Rings");
        movies.add("Avatar");

        String longest = movies.get(0);

        for (String movie : movies) {
            if (movie.length() > longest.length()) {
                longest = movie;
            }
        }

        System.out.println("Longest title: " + longest);
    }




Task3
    public static void main(String[] args) {
        ArrayList<String> foods = new ArrayList<>();
        foods.add("Pizza");
        foods.add("Burger");
        foods.add("Pizza");
        foods.add("Pizza");

        int count = 0;

        for (String food : foods) {
            if (food.equals("Pizza")) {
                count++;
            }
        }

        System.out.println("Pizza count: " + count);
    }





Task4
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add("Banana");

        fruits.removeIf(fruit -> fruit.equals("Banana"));

        System.out.println(fruits);
    }



Task5
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");

        for (int i = 0; i < colors.size(); i++) {
            colors.set(i, "Black");
        }

        System.out.println(colors);
    }
}



