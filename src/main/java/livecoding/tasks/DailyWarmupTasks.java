package livecoding.tasks;

import java.util.*;

public class DailyWarmupTasks {

    public static void main(String[] args) {
        runDay1();
        runDay2();
        runDay3();
    }

    // region Runners

    private static void runDay1() {
        System.out.println("=== Valid Brackets ===");
        System.out.println(isValidBrackets("{[()()]}")); // true
        System.out.println(isValidBrackets("({[}])"));   // false
        System.out.println(isValidBrackets("(([]{})"));  // false
        System.out.println(isValidBrackets("}]"));       // false
        System.out.println(isValidBrackets(""));         // true

        System.out.println("=== Are Anagrams ===");
        System.out.println(areAnagrams("selenide", "edilesen")); // true
        System.out.println(areAnagrams("testng", "tsetgn"));     // true
        System.out.println(areAnagrams("docker", "docked"));     // false
        System.out.println(areAnagrams("assertj", "assert"));    // false
        System.out.println(areAnagrams("qa", "qa"));             // true

        System.out.println("=== First Unique Char ===");
        System.out.println(findFirstUniqueChar("restassured")); // t
        System.out.println(findFirstUniqueChar("selenide"));    // l
        System.out.println(findFirstUniqueChar("aabbcc"));      // null
        System.out.println(findFirstUniqueChar("testng"));      // e
        System.out.println(findFirstUniqueChar(""));            // null
    }

    private static void runDay2() {
        System.out.println("=== Two Sum ===");
        System.out.println(Arrays.toString(twoSum(new int[]{4, 11, 7, 15, 2}, 9)));  // [2, 4]
        System.out.println(Arrays.toString(twoSum(new int[]{5, 5, 12}, 10)));        // [0, 1]
        System.out.println(Arrays.toString(twoSum(new int[]{-3, 8, 1, 6}, 5)));      // [0, 1]
        System.out.println(Arrays.toString(twoSum(new int[]{2, 4, 6}, 99)));         // []
        System.out.println(Arrays.toString(twoSum(null, 5)));                  // []

        System.out.println("=== Top Two Frequent ===");
        System.out.println(findTopTwoFrequent(List.of("api", "ui", "api", "db", "ui", "api", "mock"))); // [api, ui]
        System.out.println(findTopTwoFrequent(List.of("smoke", "regress", "smoke", "smoke")));          // [smoke, regress]
        System.out.println(findTopTwoFrequent(List.of("only")));                                    // [only]
        System.out.println(findTopTwoFrequent(List.of()));                                              // []
        System.out.println(findTopTwoFrequent(null));                                             // []

        System.out.println("=== Second Max ===");
        System.out.println(findSecondMax(new int[]{10, 10, 5}));    // 5
        System.out.println(findSecondMax(new int[]{-12, -3, -25})); // -12
        System.out.println(findSecondMax(new int[]{7, 7, 7}));      // null
        System.out.println(findSecondMax(new int[]{42}));           // null
        System.out.println(findSecondMax(null));              // null
    }

    private static void runDay3() {
        System.out.println("=== Bubble Sort (int[]) ===");
        System.out.println(Arrays.toString(bubbleSort(new int[]{42, 7, 19, 3, 25})));  // [3, 7, 19, 25, 42]
        System.out.println(Arrays.toString(bubbleSort(new int[]{1, 2, 3, 4})));        // [1, 2, 3, 4]
        System.out.println(Arrays.toString(bubbleSort(new int[]{-5, 0, -12, 8})));     // [-12, -5, 0, 8]
        System.out.println(Arrays.toString(bubbleSort(new int[]{9})));                 // [9]
        System.out.println(Arrays.toString(bubbleSort(null)));                   // []

        System.out.println("=== Bubble Sort (char[]) ===");
        System.out.println(Arrays.toString(bubbleSortChars(new char[]{'t', 'e', 's', 't', 'n', 'g'}))); // [e, g, n, s, t, t]
        System.out.println(Arrays.toString(bubbleSortChars(new char[]{'a', 'b', 'c'})));                // [a, b, c]
        System.out.println(Arrays.toString(bubbleSortChars(new char[]{'z', 'a', 'm'})));                // [a, m, z]
        System.out.println(Arrays.toString(bubbleSortChars(new char[]{})));                             // []
        System.out.println(Arrays.toString(bubbleSortChars(null)));                                     // []

        System.out.println("=== Bubble Sort (String[]) ===");
        System.out.println(Arrays.toString(bubbleSortStrings(new String[]{"testng", "assertj", "selenide", "docker"})));  // [assertj, docker, selenide, testng]
        System.out.println(Arrays.toString(bubbleSortStrings(new String[]{"api", "db", "ui"})));                          // [api, db, ui]
        System.out.println(Arrays.toString(bubbleSortStrings(new String[]{"smoke", "allure", "smoke"})));                 // [allure, smoke, smoke]
        System.out.println(Arrays.toString(bubbleSortStrings(new String[]{})));                                           // []
        System.out.println(Arrays.toString(bubbleSortStrings(null)));                                               // []

        System.out.println("=== Bubble Sort (List<Integer>) ===");
        System.out.println(bubbleSortList(new ArrayList<>(List.of(34, 8, 21, 5, 13))));  // [5, 8, 13, 21, 34]
        System.out.println(bubbleSortList(new ArrayList<>(List.of(1, 2, 3))));           // [1, 2, 3]
        System.out.println(bubbleSortList(new ArrayList<>(List.of(-4, 0, -9, 2))));      // [-9, -4, 0, 2]
        System.out.println(bubbleSortList(new ArrayList<>()));                           // []
        System.out.println(bubbleSortList(null));                                  // []
    }
    // endregion

    // region Day 1

    /**
     * Проверяет корректность вложенности и закрытия скобок '()', '{}' и '[]'.
     * Используй Deque<Character> stack = new ArrayDeque<>().
     * <p>
     * Тестовые сценарии и ожидаемый вывод:
     * "{[()()]}"  -> true
     * "({[}])"    -> false
     * "(([]{})"   -> false
     * "}]"        -> false
     * ""          -> true
     */
    public static boolean isValidBrackets(String input) {
        if (input == null) {
            return false;
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < input.length(); i++) {
            char br = input.charAt(i);

            if (br == '{' || br == '[' || br == '(') {
                stack.push(br);
            } else if (br == '}' || br == ']' || br == ')') {
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if ((br == '}' && top != '{') || (br == ']' && top != '[') || (br == ')' && top != '(')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    /**
     * Проверяет, являются ли две строки анаграммами, используя ровно один
     * Map<Character, Integer> counts (сравнение длин, +1 по first, -1 по second
     * с ранним выходом при count == 0).
     * <p>
     * Тестовые сценарии и ожидаемый вывод:
     * first = "selenide", second = "edilesen" -> true
     * first = "testng",   second = "tsetgn"   -> true
     * first = "docker",   second = "docked"   -> false
     * first = "assertj",  second = "assert"   -> false
     * first = "qa",       second = "qa"       -> true
     */
    public static boolean areAnagrams(String first, String second) {
        if (first == null || second == null) {
            return false;
        }

        if (first.length() != second.length()) {
            return false;
        }

        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < first.length(); i++) {
            char ch = first.charAt(i);
            int count = counts.getOrDefault(ch, 0);

            counts.put(ch, count + 1);
        }

        for (int i = 0; i < second.length(); i++) {
            char ch = second.charAt(i);
            int count = counts.getOrDefault(ch, 0);

            if (count == 0) {
                return false;
            }

            counts.put(ch, count - 1);
        }
        return true;
    }

    /**
     * Находит первый неповторяющийся символ в строке за O(n).
     * Посчитай частоты в Map<Character, Integer> counts = new LinkedHashMap<>()
     * (или в HashMap со вторым проходом именно по исходной строке) и верни
     * первый символ с частотой 1 (либо null, если таких нет).
     * <p>
     * Тестовые сценарии и ожидаемый вывод:
     * "restassured" -> 't'
     * "selenide"    -> 'l'
     * "aabbcc"      -> null
     * "testng"      -> 'e'
     * ""            -> null
     */
    public static Character findFirstUniqueChar(String input) {
        if (input == null) {
            return null;
        }

        Map<Character, Integer> counts = new LinkedHashMap<>();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            int count = counts.getOrDefault(ch, 0);

            counts.put(ch, count + 1);
        }

        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }

        return null;
    }

    // endregion

    // region Day 2

    /**
     * Находит индексы двух чисел, сумма которых равна target, за O(n).
     * Используй Map<Integer, Integer> seen (число -> индекс,
     * вставка seen.put строго после проверки if). Если пары нет — верни пустой массив.
     * <p>
     * Тестовые сценарии и ожидаемый вывод:
     * nums = {4, 11, 7, 15, 2}, target = 9  -> [2, 4]
     * nums = {5, 5, 12},        target = 10 -> [0, 1]
     * nums = {-3, 8, 1, 6},     target = 5  -> [0, 1]
     * nums = {2, 4, 6},         target = 99 -> []
     * nums = null,              target = 5  -> []
     */
    public static int[] twoSum(int[] nums, int target) {
        if (nums == null) {
            return new int[0];
        }

        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int needed = target - num;

            if (seen.containsKey(needed)) {
                return new int[]{seen.get(needed), i};
            }

            seen.put(num, i);
        }
        return new int[0];
    }

    /**
     * Считает частоты строк в Map<String, Integer> counts (через getOrDefault)
     * и возвращает топ-2 самых частых элемента простым циклом по counts.keySet()
     * через firstMax / secondMax (без Comparator). Если элементов меньше 2 — верни сколько есть.
     * <p>
     * Тестовые сценарии и ожидаемый вывод:
     * ["api", "ui", "api", "db", "ui", "api", "mock"] -> ["api", "ui"]
     * ["smoke", "regress", "smoke", "smoke"]          -> ["smoke", "regress"]
     * ["only"]                                        -> ["only"]
     * []                                              -> []
     * null                                            -> []
     */
    public static List<String> findTopTwoFrequent(List<String> items) {
        if (items == null) {
            return new ArrayList<>();
        }

        String firstMax = null;
        String secondMax = null;

        Map<String, Integer> counts = new LinkedHashMap<>();

        for (int i = 0; i < items.size(); i++) {
            String name = items.get(i);
            int count = counts.getOrDefault(name, 0);
            counts.put(name, count + 1);
        }

        for (String key : counts.keySet()) {
            int count = counts.get(key);

            if (firstMax == null || count > counts.get(firstMax)) {
                secondMax = firstMax;
                firstMax = key;
            } else if (secondMax == null || count > counts.get(secondMax)) {
                secondMax = key;
            }
        }

        List<String> result = new ArrayList<>();

        if (firstMax != null) {
            result.add(firstMax);
        }

        if (secondMax != null) {
            result.add(secondMax);
        }

        return result;
    }

    /**
     * Находит второй по величине уникальный максимум
     * за O(n) по времени и O(1) по памяти.
     * Обработай null, длину < 2, отрицательные числа, дубли максимума и все равные элементы.
     * <p>
     * Тестовые сценарии и ожидаемый вывод:
     * {10, 10, 5}      -> 5
     * {-12, -3, -25}   -> -12
     * {7, 7, 7}        -> null
     * {42}             -> null
     * null             -> null
     */
    public static Integer findSecondMax(int[] nums) {

        if (nums == null || nums.length < 2) {
            return null;
        }

        Integer firstMax = null;
        Integer secondMax = null;

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];

            if (firstMax == null || num > firstMax) {
                secondMax = firstMax;
                firstMax = num;
            } else if (num != firstMax && (secondMax == null || num > secondMax)) {
                secondMax = num;
            }
        }
        return secondMax;
    }
    // endregion

    // region Day 3

    /**
     * Сортирует массив целых чисел по возрастанию пузырьком
     * с флагом раннего выхода swapped и границей nums.length - 1 - i.
     * При null верни пустой массив.
     * <p>
     * Тестовые сценарии и ожидаемый вывод:
     * {42, 7, 19, 3, 25} -> [3, 7, 19, 25, 42]
     * {1, 2, 3, 4}       -> [1, 2, 3, 4]
     * {-5, 0, -12, 8}    -> [-12, -5, 0, 8]
     * {9}                -> [9]
     * null               -> []
     */
    public static int[] bubbleSort(int[] nums) {
        if (nums == null) {
            return new int[0];
        }

        for (int i = 0; i < nums.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < nums.length - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return nums;
    }

    /**
     * Закрепление 1: сортирует массив символов по возрастанию пузырьком
     * с флагом раннего выхода swapped и границей chars.length - 1 - i.
     * При null верни пустой массив char[0].
     * <p>
     * Тестовые сценарии и ожидаемый вывод:
     * {'t', 'e', 's', 't', 'n', 'g'} -> [e, g, n, s, t, t]
     * {'a', 'b', 'c'}                -> [a, b, c]
     * {'z', 'a', 'm'}                -> [a, m, z]
     * {}                             -> []
     * null                           -> []
     */
    public static char[] bubbleSortChars(char[] chars) {
        if (chars == null) {
            return new char[0];
        }

        for (int i = 0; i < chars.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < chars.length - 1 - i; j++) {
                if (chars[j] > chars[j + 1]) {
                    char temp = chars[j];
                    chars[j] = chars[j + 1];
                    chars[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return chars;
    }

    /**
     * Закрепление 2: сортирует массив строк по алфавиту пузырьком
     * через compareTo(...) > 0 с флагом раннего выхода swapped
     * и границей items.length - 1 - i. При null верни пустой массив String[0].
     * <p>
     * Тестовые сценарии и ожидаемый вывод:
     * {"testng", "assertj", "selenide", "docker"} -> [assertj, docker, selenide, testng]
     * {"api", "db", "ui"}                         -> [api, db, ui]
     * {"smoke", "allure", "smoke"}                -> [allure, smoke, smoke]
     * {}                                          -> []
     * null                                        -> []
     */
    public static String[] bubbleSortStrings(String[] items) {
        if (items == null) {
            return new String[0];
        }

        for (int i = 0; i < items.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < items.length - 1 - i; j++) {
                if ((items[j].compareTo(items[j + 1]) > 0)) {
                    String temp = items[j];
                    items[j] = items[j + 1];
                    items[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return items;
    }

    /**
     * Закрепление 3: сортирует изменяемый список целых чисел по возрастанию пузырьком
     * через get / set с флагом раннего выхода swapped и границей items.size() - 1 - i.
     * При null верни пустой ArrayList.
     * <p>
     * Тестовые сценарии и ожидаемый вывод:
     * [34, 8, 21, 5, 13] -> [5, 8, 13, 21, 34]
     * [1, 2, 3]          -> [1, 2, 3]
     * [-4, 0, -9, 2]     -> [-9, -4, 0, 2]
     * []                 -> []
     * null               -> []
     */
    public static List<Integer> bubbleSortList(List<Integer> items) {
        if (items == null) {
            return new ArrayList<>();
        }

        for (int i = 0; i < items.size() - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < items.size() - 1 - i; j++) {
                if (items.get(j) > items.get(j + 1)) {
                    int temp = items.get(j);
                    items.set(j, items.get(j + 1));
                    items.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return items;
    }
    // endregion
}