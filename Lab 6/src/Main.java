import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, String> oblasti = new HashMap<>();

        // Початкові 10 елементів
        oblasti.put("Львівська", "Львів");
        oblasti.put("Київська", "Київ");
        oblasti.put("Харківська", "Харків");
        oblasti.put("Одеська", "Одеса");
        oblasti.put("Дніпропетровська", "Дніпро");
        oblasti.put("Полтавська", "Полтава");
        oblasti.put("Івано-Франківська", "Івано-Франківськ");
        oblasti.put("Черкаська", "Черкаси");
        oblasti.put("Закарпатска", "Ужгород");
        oblasti.put("Волинська", "Луцьк");

        int choice;
        do {
            System.out.println("\nМеню:");
            System.out.println("1. Показати всі області");
            System.out.println("2. Додати область");
            System.out.println("3. Знайти обласний центр");
            System.out.println("4. Видалити область");
            System.out.println("0. Вихід");
            System.out.print("Ваш вибір: ");
            choice = sc.nextInt();
            sc.nextLine(); // очищення буфера

            switch (choice) {
                case 1:
                    System.out.println("\nСписок областей і їх центрів:");
                    for (Map.Entry<String, String> entry : oblasti.entrySet()) {
                        System.out.println(entry.getKey() + " → " + entry.getValue());
                    }
                    break;

                case 2:
                    System.out.print("Введіть назву області: ");
                    String oblast = sc.nextLine();
                    System.out.print("Введіть назву обласного центру: ");
                    String center = sc.nextLine();
                    oblasti.put(oblast, center);
                    System.out.println("Додано!");
                    break;

                case 3:
                    System.out.print("Введіть назву області для пошуку: ");
                    String search = sc.nextLine();
                    if (oblasti.containsKey(search)) {
                        System.out.println("Обласний центр: " + oblasti.get(search));
                    } else {
                        System.out.println("Такої області немає.");
                    }
                    break;

                case 4:
                    System.out.print("Введіть назву області для видалення: ");
                    String del = sc.nextLine();
                    if (oblasti.remove(del) != null) {
                        System.out.println("Область видалено.");
                    } else {
                        System.out.println("Такої області не знайдено.");
                    }
                    break;

                case 0:
                    System.out.println("Вихід з програми...");
                    break;

                default:
                    System.out.println("Невірний вибір!");
            }
        } while (choice != 0);
    }
}
