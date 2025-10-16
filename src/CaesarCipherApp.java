import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.*;

public class CaesarCipherApp {
    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz .,!?";

    public static void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Caesar Cipher Application ===");

        while (true) {
            System.out.println("\nВыберите режим работы:");
            System.out.println("1 - Шифрование файла");
            System.out.println("2 - Расшифровка файла по ключу");
            System.out.println("3 - Расшифровка методом brute force");
            System.out.println("4 - Расшифровка методом brute force со статистическим анализом");
            System.out.println("0 - Выход");

            System.out.print("Ваш выбор: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    encryptMode(scanner);
                    break;
                case "2":
                    decryptMode(scanner);
                    break;
                case "3":
                    bruteForceMode(scanner);
                    break;
                case "4":
                    statisticalAnalysisMode(scanner);
                    break;
                case "0":
                    System.out.println("Выход из программы.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Некорректный выбор. Попробуйте снова.");
            }
        }
    }

    private static void encryptMode(Scanner scanner) {
        System.out.println("\n=== Шифрование файла ===");
        File inputFile = getInputFile(scanner);
        if (inputFile == null) return;

        int key = getKey(scanner);
        if (key == -1) return;

        File outputFile = getOutputFile(scanner);

        try {
            processFile(inputFile, outputFile, key, true);
            System.out.println("Файл успешно зашифрован и сохранён в: " + outputFile.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Ошибка при обработке файлов: " + e.getMessage());
        }
    }

    private static void decryptMode(Scanner scanner) {
        System.out.println("\n=== Расшифровка файла по ключу ===");
        File inputFile = getInputFile(scanner);
        if (inputFile == null) return;

        int key = getKey(scanner);
        if (key == -1) return;

        File outputFile = getOutputFile(scanner);

        try {
            processFile(inputFile, outputFile, key, false);
            System.out.println("Файл успешно расшифрован и сохранён в: " + outputFile.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Ошибка при обработке файлов: " + e.getMessage());
        }
    }

    private static void bruteForceMode(Scanner scanner) {
        System.out.println("\n=== Расшифровка методом brute force ===");
        File inputFile = getInputFile(scanner);
        if (inputFile == null) return;

        try {
            // Читаем весь файл в память (можно оптимизировать для очень больших файлов)
            String content = Files.readString(inputFile.toPath(), StandardCharsets.UTF_8);

            System.out.println("Пример расшифровки для всех ключей:");

            for (int key = 1; key < ALPHABET.length(); key++) {
                String decoded = caesarCipher(content, key, false);
                System.out.println("\nКлюч: " + key);
                System.out.println("-----");
                // Выводим первые 300 символов для примера
                System.out.println(decoded.length() > 300 ? decoded.substring(0, 300) + "..." : decoded);
            }

            System.out.println("\nВведите ключ для сохранения расшифрованного файла (0 для отмены):");
            int chosenKey;
            do {
                System.out.print("Ключ: ");
                String input = scanner.nextLine();
                try {
                    chosenKey = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Введите корректное число.");
                    chosenKey = -1;
                }
            } while (chosenKey < 0 || chosenKey >= ALPHABET.length());

            if (chosenKey == 0) {
                System.out.println("Операция отменена.");
                return;
            }

            File outputFile = getOutputFile(scanner);
            try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(
                    new FileOutputStream(outputFile),
                    StandardCharsets.UTF_8))) {
                writer.write(caesarCipher(content, chosenKey, false));
                System.out.println("Файл успешно расшифрован и сохранён: " + outputFile.getAbsolutePath());
            }
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }

    private static File getInputFile(Scanner scanner) {
        System.out.print("Введите путь к исходному файлу: ");
        String path = scanner.nextLine();
        File file = new File(path);
        if (!file.exists() || !file.isFile()) {
            System.out.println("Файл не существует или не является файлом!");
            return null;
        }
        return file;
    }

    private static File getOutputFile(Scanner scanner) {
        System.out.print("Введите путь для сохранения результата: ");
        String path = scanner.nextLine();
        File file = new File(path);
        if (!file.exists() || !file.isFile()) {
            System.out.println("Файл не существует или не является файлом!");
            return null;
        }
        return file;
    }

    private static int getKey(Scanner scanner) {
        int maxKey = ALPHABET.length() - 1;
        int key = -1;
        do {
            System.out.print("Введите ключ (целое число от 1 до " + maxKey + "): ");
            String input = scanner.nextLine();
            try {
                key = Integer.parseInt(input);
                if (key < 1 || key > maxKey) {
                    System.out.println("Ключ вне допустимого диапазона.");
                    key = -1;
                }
            } catch (NumberFormatException e) {
                System.out.println("Введите корректное число.");
            }
        } while (key == -1);
        return key;
    }

    private static void processFile(File inputFile, File outputFile, int key, boolean encrypt) throws IOException {
        // Буфер для чтения
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(inputFile), StandardCharsets.UTF_8));
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outputFile), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String transformed = caesarCipher(line, key, encrypt);
                writer.write(transformed);
                writer.newLine();
            }
        }
    }

    /**
     * Функция шифрования или расшифровки строки с помощью шифра Цезаря.
     *
     * @param text    Входной текст
     * @param key     Ключ сдвига
     * @param encrypt true - шифрование, false - расшифровка
     * @return преобразованный текст
     */
    private static String caesarCipher(String text, int key, boolean encrypt) {
        StringBuilder result = new StringBuilder();
        int n = ALPHABET.length();
        int shift = encrypt ? key : n - key;

        for (char ch : text.toCharArray()) {
            int idx = ALPHABET.indexOf(ch);
            if (idx == -1) {
                // Если символ не найден в алфавите, оставляем его без изменений
                result.append(ch);
            } else {
                int newIndex = (idx + shift) % n;
                result.append(ALPHABET.charAt(newIndex));
            }
        }
        return result.toString();
    }

    private static void statisticalAnalysisMode(Scanner scanner) {
        System.out.println("\n=== Автоматическая расшифровка методом статистического анализа ===");
        File inputFile = getInputFile(scanner);
        if (inputFile == null) return;

        try {
            String content = Files.readString(inputFile.toPath(), StandardCharsets.UTF_8);
            List<Integer> candidates = statisticalAttack(content);

            System.out.println("Найденные вероятные ключи: " + candidates);
            System.out.println("Первые варианты расшифровки:");

            for (int key : candidates) {
                System.out.println("\nКлюч: " + key);
                System.out.println("------------------");
                String decoded = caesarCipher(content, key, false);
                System.out.println(decoded.length() > 300 ? decoded.substring(0, 300) + "..." : decoded);
            }

            System.out.print("Введите ключ для сохранения результата или 0 для отмены: ");
            int chosenKey = -1;
            while (true) {
                String input = scanner.nextLine();
                try {
                    chosenKey = Integer.parseInt(input);
                    if (chosenKey == 0) {
                        System.out.println("Операция отменена.");
                        return;
                    }
                    if (!candidates.contains(chosenKey)) {
                        System.out.println("Введите ключ из предложенного списка или 0:");
                    } else {
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Введите корректное число.");
                }
            }

            File outputFile = getOutputFile(scanner);
            try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outputFile), StandardCharsets.UTF_8))) {
                writer.write(caesarCipher(content, chosenKey, false));
                System.out.println("Файл успешно сохранён: " + outputFile.getAbsolutePath());
            }

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }

    private static final Map<Character, Double> ENGLISH_FREQ = createEnglishFreqMap();

    private static Map<Character, Double> createEnglishFreqMap() {
        Map<Character, Double> freq = new HashMap<>();
        freq.put('E', 12.7);
        freq.put('T', 9.1);
        freq.put('A', 8.2);
        freq.put('O', 7.5);
        freq.put('I', 7.0);
        freq.put('N', 6.7);
        freq.put('S', 6.3);
        freq.put('H', 6.1);
        freq.put('R', 6.0);
        freq.put('D', 4.3);
        freq.put('L', 4.0);
        freq.put('C', 2.8);
        freq.put('U', 2.8);
        freq.put('M', 2.4);
        freq.put('W', 2.4);
        freq.put('F', 2.2);
        freq.put('G', 2.0);
        freq.put('Y', 2.0);
        freq.put('P', 1.9);
        freq.put('B', 1.5);
        freq.put('V', 1.0);
        freq.put('K', 0.8);
        freq.put('J', 0.15);
        freq.put('X', 0.15);
        freq.put('Q', 0.1);
        freq.put('Z', 0.07);
        return freq;
    }

    /**
     * Метод анализа частот букв текста.
     * Подсчитывает процентное соотношение букв A-Z.
     */
    private static Map<Character, Double> calculateFrequency(String text) {
        Map<Character, Integer> counts = new HashMap<>();
        int total = 0;
        for (char c = 'A'; c <= 'Z'; c++) counts.put(c, 0);

        for (char ch : text.toUpperCase().toCharArray()) {
            if (counts.containsKey(ch)) {
                counts.put(ch, counts.get(ch) + 1);
                total++;
            }
        }

        Map<Character, Double> freq = new HashMap<>();
        if (total == 0) {
            for (char c = 'A'; c <= 'Z'; c++) freq.put(c, 0.0);
            return freq;
        }
        for (char c = 'A'; c <= 'Z'; c++) {
            freq.put(c, counts.get(c) * 100.0 / total);
        }
        return freq;
    }

    /**
     * Расчёт суммы квадратов разностей частот эталонных и текста.
     */
    private static double frequencyScore(Map<Character, Double> freqText, Map<Character, Double> freqEnglish) {
        double score = 0.0;
        for (char c = 'A'; c <= 'Z'; c++) {
            double diff = freqText.getOrDefault(c, 0.0) - freqEnglish.getOrDefault(c, 0.0);
            score += diff * diff;
        }
        return score;
    }

    /**
     * Автоматическая расшифровка методом статистического анализа без ключа.
     * Возвращает список наиболее вероятных ключей.
     */
    private static List<Integer> statisticalAttack(String ciphertext) {
        int n = ALPHABET.length();
        double bestScore = Double.MAX_VALUE;
        List<Integer> bestKeys = new ArrayList<>();

        for (int key = 1; key < n; key++) {
            String decoded = caesarCipher(ciphertext, key, false);
            Map<Character, Double> freq = calculateFrequency(decoded);
            double score = frequencyScore(freq, ENGLISH_FREQ);

            if (score < bestScore) {
                bestScore = score;
                bestKeys.clear();
                bestKeys.add(key);
            } else if (Math.abs(score - bestScore) < 1e-6) {
                bestKeys.add(key);
            }
        }
        return bestKeys;
    }
}

