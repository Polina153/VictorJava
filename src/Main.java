import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
       /* Account account = new Account(1000, 1000);

        new Thread(new Runnable() {
            @Override
            public void run() {
                //System.out.println("First Thread is started");
                account.transferFrom1To2(300);
            }
        }).start();

        new Thread(new Runnable() {
            @Override
            public void run() {
                //System.out.println("Second Thread is started");
                account.transferFrom2To1(500);
            }
        }).start();
*/
        Counter counter = new Counter();
        int barrier = 10_000_000;
        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i = 0; i< barrier; i++){
                    counter.inc();
                }
            }
        });
        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for(int i = 0; i< barrier; i++){
                    counter.dec();
                }
            }
        });
        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(counter.getValue());
        /*List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        List<Integer> list3 = new ArrayList<>();
        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 100_000; i++) {
                    list1.add(i);
                }
            }
        });
        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 100_000; i++) {
                    list2.add(i);
                }
            }
        });
        Thread thread3 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 100_000; i++) {
                    list3.add(i);
                }
            }
        });
        thread1.start();
        thread2.start();
        thread3.start();
       *//* try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }*//*
        System.out.println(list1.size());
        System.out.println(list2.size());
        System.out.println(list3.size());*/
        /*Cat cat = new Cat();
        cat.age = 5;
        System.out.println(cat);
        Cat cat2 = cat;
        cat2.age = 10;
        System.out.println(cat2);
        Cat cat3 = new Cat();
        cat3.age = 15;
        System.out.println(cat3);
        System.out.println();
        System.out.println(cat);
        System.out.println(cat2);
        System.out.println(cat3);

        System.out.println(Animal.amountOfAnimals);
        Animal.printAboutAnimal();
        cat.age = 15;
        System.out.println();
        System.out.println(cat);
        System.out.println(cat2);
        System.out.println(cat3);*/


        //CaesarCipherApp.start();

       /* // Файлы исходный и целевой
        String src = "C:\\Java\\first.txt";
        String dest = "C:\\Java\\second.txt";

        try (
                BufferedReader reader = new BufferedReader(new FileReader(src));
                BufferedWriter writer = new BufferedWriter(new FileWriter(dest))
        ) {
            String line;

            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine(); // Перенос строки между записями
            }
        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
        }*/












/*
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите желаемую высоту ёлочки (например, 10-20): ");
        int height = scanner.nextInt();
        int width = height * 2 - 1; // ширина для центрирования
        char[][] tree = new char[height + height / 3][width]; // +ствол

        // Заполнение массива пробелами
        for (int i = 0; i < tree.length; i++)
            for (int j = 0; j < tree[i].length; j++)
                tree[i][j] = ' ';

        Random rnd = new Random();

        // Формируем ярусы ёлки
        int layers = 3 + height / 7; // количество ярусов зависит от высоты
        int layerHeight = height / layers;
        int currentTop = 0;
        for (int l = 0; l < layers; l++) {
            int startRow = currentTop;
            int endRow = (l == layers - 1) ? height : currentTop + layerHeight;
            for (int i = startRow; i < endRow; i++) {
                int stars = 1 + 2 * (i - startRow + l); // каждый ярус чуть шире
                int left = width / 2 - stars / 2;
                int right = width / 2 + stars / 2;
                for (int j = left; j <= right; j++) {
                    // Украшения: случайно ставим 'o' или '*', иначе — '^'
                    if (rnd.nextInt(8) == 0)
                        tree[i][j] = 'o';
                    else if (rnd.nextInt(12) == 0)
                        tree[i][j] = '*';
                    else
                        tree[i][j] = '^';
                }
            }
            currentTop = endRow - 2; // ярусы чуть перекрывают друг друга
        }

        // Верхушка
        tree[0][width / 2] = '*';

        // Ствол
        int trunkWidth = Math.max(3, height / 6);
        int trunkHeight = Math.max(2, height / 6);
        int trunkLeft = width / 2 - trunkWidth / 2;
        for (int i = height; i < height + trunkHeight; i++)
            for (int j = trunkLeft; j < trunkLeft + trunkWidth; j++)
                tree[i][j] = '|';

        // Вывод рисунка
        for (char[] row : tree) {
            for (char c : row)
                System.out.print(c);
            System.out.println();
        }*/
    }
}