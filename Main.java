import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Данные о товарах
        String[] products = {"Молоко", "Хлеб", "Гречневая крупа"};
        int[] prices = {50, 14, 80};

        // 2. Массив для хранения количества купленных товаров
        // Индекс 0 = Молоко, Индекс 1 = Хлеб, Индекс 2 = Гречка
        int[] counts = new int[products.length];

        // 3. Вывод списка товаров при старте
        System.out.println("Список возможных товаров для покупки:");
        for (int i = 0; i < products.length; i++) {
            System.out.println((i + 1) + ". " + products[i] + " " + prices[i] + " руб/шт");
        }
        System.out.println();

        // 4. Цикл ввода данных
        while (true) {
            System.out.println("Выберите товар и количество или введите end");
            String input = scanner.nextLine();

            if ("end".equals(input)) {
                break;
            }

            // Разбиваю строку на части
            String[] parts = input.split(" ");

            // Получаю номер товара
            int productNumber = Integer.parseInt(parts[0]) - 1;
            int productCount = Integer.parseInt(parts[1]);

            // Добавляю количество к уже выбранному (накопление)
            counts[productNumber] += productCount;
        }

        // 5. Вывод корзины и подсчет всей суммы
        System.out.println("Ваша корзина:");
        int totalSum = 0;

        for (int i = 0; i < products.length; i++) {
            // Вывожу только те товары, которые были куплены (количество > 0)
            if (counts[i] > 0) {
                int producktSum = counts[i] * prices[i];
                totalSum += producktSum;
                System.out.println(products[i] + " " + counts[i] + " шт " +
                        prices[i] + " руб/шт " + producktSum + " руб в сумме");
            }
        }

        System.out.println("Итого " + totalSum + " руб");
    }
}