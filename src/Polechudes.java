import java.util.*;

public class Polechudes {
    private static final String[] PHRASES = {
           // "ПОЛЕ ЧУДЕС",
           // "ПРОГРАММИРОВАНИЕ",
          //  "КОМАНДНАЯ РАБОТА",
           // "ИСКУССТВЕННЫЙ ИНТЕЛЛЕКТ",
           // "СТУДЕНЧЕСКАЯ ЖИЗНЬ",
            "МОРЕ И СОЛНЦЕ"
    };

    // Варианты барабана: положительные суммы, Банкрот, Пропуск
    private static final String[] WHEEL = {
            "100", "150", "200", "250", "300", "350", "400", "450", "500",
            "БАНКРОТ", "ПРОПУСК"
    };

    private String phrase;             // загаданная фраза
    private char[] revealed;           // текущая маска (буквы/пробел/знаки)
    private Set<Character> guessed;    // уже отгаданные буквы
    private int balance = 0;           // заработанные деньги игроком
    private Scanner scanner;

    public Polechudes() {
        scanner = new Scanner(System.in, "UTF-8");
        phrase = pickRandomPhrase();
        revealed = new char[phrase.length()];
        for (int i = 0; i < phrase.length(); i++) {
            char c = phrase.charAt(i);
            if (Character.isLetter(c)) revealed[i] = '_';
            else revealed[i] = c; // пробелы и знаки остаются видимыми
        }
        guessed = new HashSet<>();
    }

    private String pickRandomPhrase() {
        Random rnd = new Random();
        return PHRASES[rnd.nextInt(PHRASES.length)];
    }

    private void printState() {
        System.out.println("\nТекущая фраза:");
        for (char c : revealed) System.out.print(c + " ");
        System.out.println("\nЗаработано: " + balance + " руб.");
        System.out.print("Угаданные буквы: ");
        List<Character> list = new ArrayList<>(guessed);
        Collections.sort(list);
        for (char c : list) System.out.print(c + " ");
        System.out.println();
    }

    private String spinWheel() {
        Random rnd = new Random();
        return WHEEL[rnd.nextInt(WHEEL.length)];
    }

    private int countAndReveal(char ch) {
        ch = Character.toUpperCase(ch);
        int count = 0;
        for (int i = 0; i < phrase.length(); i++) {
            if (Character.toUpperCase(phrase.charAt(i)) == ch && revealed[i] == '_') {
                revealed[i] = phrase.charAt(i); // сохраняем оригинальную букву (с большой/маленькой)
                count++;
            }
        }
        return count;
    }

    private boolean isVowel(char ch) {
        ch = Character.toUpperCase(ch);
        return "АЕЁИОУЫЭЮЯ".indexOf(ch) >= 0;
    }

    private boolean isSolved() {
        for (char c : revealed) if (c == '_') return false;
        return true;
    }

    public void play() {
        System.out.println("Добро пожаловать в консольное \"Поле чудес\"!");
        boolean gameOver = false;

        while (!gameOver) {
            printState();

            System.out.println("\nВыберите действие:");
            System.out.println("1) Крутить барабан");
            System.out.println("2) Купить гласную (250)");
            System.out.println("3) Назвать фразу (решение)");
            System.out.println("0) Выйти");
            System.out.print("Ввод: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": // крутить барабан
                    String result = spinWheel();
                    System.out.println("Барабан: " + result);
                    if (result.equals("БАНКРОТ")) {
                        balance = 0;
                        System.out.println("Банкрот! Вы потеряли все деньги.");
                    } else if (result.equals("ПРОПУСК")) {
                        System.out.println("Пропуск хода. Ничего не происходит.");
                    } else {
                        int value = Integer.parseInt(result);
                        System.out.print("Введите букву для открытия: ");
                        String line = scanner.nextLine().trim().toUpperCase();
                        if (line.isEmpty()) {
                            System.out.println("Буква не введена.");
                            break;
                        }
                        char ch = line.charAt(0);
                        if (!Character.isLetter(ch)) {
                            System.out.println("Нужно ввести букву.");
                            break;
                        }
                        if (isVowel(ch)) {
                            System.out.println("Это гласная. Сначала её нужно купить (опция 2).");
                            break;
                        }
                        if (guessed.contains(ch)) {
                            System.out.println("Эта буква уже была.");
                            break;
                        }
                        guessed.add(ch);
                        int cnt = countAndReveal(ch);
                        if (cnt > 0) {
                            int earned = cnt * value;
                            balance += earned;
                            System.out.printf("Ура! Буква %c встречается %d раз(а). Вы заработали %d руб.\n", ch, cnt, earned);
                        } else {
                            System.out.printf("Буква %c не найдена.\n", ch);
                        }
                    }
                    break;

                case "2": // купить гласную
                    final int VOWEL_COST = 250;
                    if (balance < VOWEL_COST) {
                        System.out.println("Недостаточно денег, чтобы купить гласную.");
                        break;
                    }
                    System.out.print("Введите гласную букву: ");
                    String line = scanner.nextLine().trim().toUpperCase();
                    if (line.isEmpty()) {
                        System.out.println("Буква не введена.");
                        break;
                    }
                    char vowel = line.charAt(0);
                    if (!Character.isLetter(vowel) || !isVowel(vowel)) {
                        System.out.println("Нужно ввести гласную (АЕЁИОУЫЭЮЯ).");
                        break;
                    }
                    if (guessed.contains(vowel)) {
                        System.out.println("Эта буква уже была.");
                        break;
                    }
                    guessed.add(vowel);
                    balance -= VOWEL_COST;
                    int cnt = countAndReveal(vowel);
                    if (cnt > 0) {
                        System.out.printf("Гласная %c найдена %d раз(а).\n", vowel, cnt);
                    } else {
                        System.out.println("Гласная не найдена.");
                    }
                    break;

                case "3": // назвать фразу
                    System.out.print("Введите свою версию фразы: ");
                    String attempt = scanner.nextLine().trim().toUpperCase();
                    if (attempt.equals(phrase.toUpperCase())) {
                        System.out.println("Правильно! Вы выиграли игру!");
                        System.out.println("Фраза: " + phrase);
                        System.out.println("Итоговый баланс: " + balance + " руб.");
                        gameOver = true;
                    } else {
                        System.out.println("Неправильно. Игра продолжается.");
                        // Можно добавить штраф за неверное решение, если хочется
                    }
                    break;

                case "0":
                    System.out.println("Выход. Загаданная фраза была: " + phrase);
                    gameOver = true;
                    break;

                default:
                    System.out.println("Неверный ввод. Попробуйте снова.");
            }

            if (!gameOver && isSolved()) {
                System.out.println("\nПоздравляем — вы отгадали все буквы!");
                System.out.println("Фраза: " + phrase);
                System.out.println("Итоговый баланс: " + balance + " руб.");
                gameOver = true;
            }
        }

        System.out.println("Спасибо за игру!");
    }

    public static void main(String[] args) {
        new Polechudes().play();
    }
}
