package livecoding.tasks;

import livecoding.model.BankAccount;

import java.util.*;
import java.util.stream.Collectors;

public class AlgorithmTasks {

    public static void main(String[] args) {
        reverseCharArray();
        checkPalindrome();
        checkSymmetricArray();
        findSecondMax();
        findSecondBestScore();
        checkAnagrams();
        checkAnagramsByMemory();
        findTwoSum();
        findTwoSumPair();
        findMatchingPayments();
        findSprintTasksPair();
        checkValidBrackets();
        checkSimpleParentheses();
        checkJsonBracketsByMemory();
        drillBubbleSort();
        drillReverseArray();
        drillReverseString();
        drillPalindrome();
        drillSecondMax();
        warmupPalindrome();
        drillAnagrams();
        drillTwoSum();
        drillValidBrackets();
        warmupBubbleSortDay2();
        warmupReverseStringDay2();
        drillAnagramsTrapCase();
        drillTwoSumRound2();
        drillValidBracketsRound2();
        warmupBubbleSortFriday();
        warmupPalindromeFriday();
        mondayConcreteTwoSum();
        mondayConcreteValidBrackets();
        tuesdayConcreteValidBrackets();
        tuesdayConcreteAnagrams();
        wednesdayTwoSum();
        findCleanHoldersSorted();
        findCleanHoldersSortedByLoop();
        coreBubbleSort();
        corePalindromes();
        coreAnagrams();
        thursdayValidBrackets();
        firstUniqueChar();
        secondMaxWithEdgeCases();
        coreReverseStringInPlace();
        coreReverseString();
        coreReverseStringByReverse();
        coreSetsAndDiff();
        coreGroupTestsByService();
    }

    /**
     * Разворот массива символов на месте (Two Pointers).
     * Дан массив символов: chars = {'s', 'e', 'l', 'e', 'n', 'i', 'u', 'm'}.
     * Разверни его НА МЕСТЕ (не создавая новый массив, за O(1))
     * с помощью двух указателей left и right
     * (ожидаемый вывод: [m, u, i, n, e, l, e, s]).
     */
    public static void reverseCharArray() {
        char[] chars = {'s', 'e', 'l', 'e', 'n', 'i', 'u', 'm'};

        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }
        System.out.println(Arrays.toString(chars));
    }

    /**
     * Проверка строки на палиндром (Two Pointers).
     * Дана строка: word = "racecar".
     * Проверь с помощью двух указателей left и right (через word.charAt(...)),
     * читается ли слово одинаково слева направо и справа налево,
     * не создавая новых строк за O(1) (ожидаемый вывод: true).
     */
    public static void checkPalindrome() {
        String word = "racecar";

        int left = 0;
        int right = word.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {

            if (word.charAt(left) != word.charAt(right)) {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }
        System.out.println(isPalindrome);
    }

    /**
     * Контрольная проверка массива чисел на симметричность (Two Pointers).
     * Дан массив чисел: numbers = {10, 20, 30, 20, 10}.
     * Проверь с помощью двух указателей left и right, читается ли массив одинаково
     * слева направо и справа налево, за O(n) по времени
     * (ожидаемый вывод: true).
     */
    public static void checkSymmetricArray() {
        int[] numbers = {10, 20, 30, 20, 10};

        int left = 0;
        int right = numbers.length - 1;
        boolean isFlag = true;

        while (left < right) {
            if (numbers[left] != numbers[right]) {
                isFlag = false;
                break;
            }

            left++;
            right--;
        }
        System.out.println(isFlag);
    }

    /**
     * Поиск второго по величине числа за один проход (O(n)).
     * Дан массив чисел: nums = {12, 35, 1, 10, 34, 1, 35}.
     * Найди и выведи ВТОРОЕ по величине уникальное число БЕЗ сортировки за один проход O(n)
     * (ожидаемый вывод: 34).
     */
    public static void findSecondMax() {
        int[] nums = {12, 35, 1, 10, 34, 1, 35};

        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];

            if (num > firstMax) {
                secondMax = firstMax;
                firstMax = num;
            } else if (num < firstMax && num > secondMax) {
                secondMax = num;
            }
        }
        System.out.println(secondMax);
    }

    /**
     * Поиск второго по величине уникального балла (по памяти, O(n)).
     * Дан список баллов за прохождение тестов: scores = {85, 92, 100, 76, 100, 95, 88}.
     * Найди и выведи ВТОРОЙ по величине уникальный балл БЕЗ сортировки за один проход O(n)
     * (ожидаемый вывод: 95).
     */
    public static void findSecondBestScore() {
        List<Integer> scores = List.of(85, 92, 100, 76, 100, 95, 88);

        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < scores.size(); i++) {
            int num = scores.get(i);

            if (num > firstMax) {
                secondMax = firstMax;
                firstMax = num;
            } else if (num < firstMax && num > secondMax) {
                secondMax = num;
            }
        }
        System.out.println(secondMax);
    }

    /**
     * Проверка двух строк на анаграммы через HashMap (O(n)).
     * Даны две строки: s1 = "listen", s2 = "silent".
     * Проверь с помощью одного HashMap<Character, Integer>, являются ли строки анаграммами
     * (ожидаемый вывод: true).
     */
    public static void checkAnagrams() {
        String s1 = "listen";
        String s2 = "silent";
        boolean isAnagrams = true;

        Map<Character, Integer> freq = new HashMap<>();

        if (s1.length() != s2.length()) {
            isAnagrams = false;
            System.out.println(isAnagrams);
            return;
        }

        for (int i = 0; i < s1.length(); i++) {
            char simbol = s1.charAt(i);
            freq.put(simbol, freq.getOrDefault(simbol, 0) + 1);
        }

        for (int i = 0; i < s2.length(); i++) {
            char simbol = s2.charAt(i);
            int current = freq.getOrDefault(simbol, 0);

            if (current == 0) {
                isAnagrams = false;
                break;
            }

            freq.put(simbol, current - 1);
        }
        System.out.println(isAnagrams);
    }

    /**
     * Контрольная проверка анаграмм (по памяти, O(n)).
     * Даны две строки: first = "triangle", second = "integral".
     * Проверь через один HashMap<Character, Integer>, являются ли они анаграммами
     * (ожидаемый вывод: true).
     */
    public static void checkAnagramsByMemory() {
        String first = "triangle";
        String second = "integral";
        boolean isAnagrams = true;

        Map<Character, Integer> freq = new HashMap<>();

        if (first.length() != second.length()) {
            isAnagrams = false;
            System.out.println(isAnagrams);
            return;
        }

        for (int i = 0; i < first.length(); i++) {
            char simbol = first.charAt(i);
            int current = freq.getOrDefault(simbol, 0);
            int update = current + 1;

            freq.put(simbol, update);
        }

        for (int i = 0; i < second.length(); i++) {
            char simbol = second.charAt(i);
            int current = freq.getOrDefault(simbol, 0);

            if (current == 0) {
                isAnagrams = false;
                break;
            }

            int update = current - 1;

            freq.put(simbol, update);
        }
        System.out.println(isAnagrams);
    }

    /**
     * Two Sum — поиск индексов двух чисел, дающих в сумме target (O(n)).
     * Дан массив чисел: nums = {3, 8, 12, 5, 9}, целевая сумма: target = 17.
     * Найди и выведи ИНДЕКСЫ двух чисел, которые в сумме дают 17, за один проход O(n)
     * (ожидаемый вывод: Индексы: 1 и 4, так как 8 + 9 = 17).
     */
    public static void findTwoSum() {
        int[] nums = {3, 8, 12, 5, 9};
        int target = 17;

        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int currentNum = nums[i];
            int need = target - currentNum;

            if (seen.containsKey(need)) {
                System.out.println("Индексы: " + seen.get(need) + " и " + i);
                break;
            }
            seen.put(currentNum, i);
        }
    }

    /**
     * Two Sum — закрепление алгоритма на новых данных (O(n)).
     * Дан массив времени ответа запросов (в мс): latencies = {150, 420, 80, 310, 190},
     * целевое общее время двух последовательных запросов: target = 500.
     * Найди и выведи ИНДЕКСЫ двух чисел, которые в сумме дают 500, за один проход O(n)
     * (ожидаемый вывод: Индексы: 1 и 2, так как 420 + 80 = 500).
     */
    public static void findTwoSumPair() {
        int[] latencies = {150, 420, 80, 310, 190};
        int target = 500;

        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < latencies.length; i++) {
            int elCurrent = latencies[i];
            int need = target - elCurrent;

            if (seen.containsKey(need)) {
                System.out.println("Индексы: " + seen.get(need) + " и " + i);
                break;
            }
            seen.put(elCurrent, i);
        }
    }

    /**
     * Two Sum — поиск двух транзакций на заданную сумму (O(n)).
     * Дан массив сумм платежей (в рублях): payments = {1200, 450, 3800, 750, 2100},
     * контрольная сумма сверки: target = 4550.
     * Найди и выведи ИНДЕКСЫ двух платежей, которые в сумме дают 4550, за один проход O(n)
     * (ожидаемый вывод: Индексы: 2 и 3, так как 3800 + 750 = 4550).
     */
    public static void findMatchingPayments() {
        int[] payments = {1200, 450, 3800, 750, 2100};
        int target = 4550;

        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < payments.length; i++) {
            int pay = payments[i];
            int need = target - pay;

            if (seen.containsKey(need)) {
                System.out.println("Индексы " + seen.get(need) + " " + i);
                break;
            }

            seen.put(pay, i);
        }
    }

    /**
     * Two Sum на List<Integer> — баланс спринта (O(n)).
     * Дан список оценок задач в story points: points = {2, 5, 8, 13, 1},
     * оставшаяся ёмкость спринта: target = 10.
     * Найди и выведи ИНДЕКСЫ двух задач, которые ровно закрывают 10 story points, за один проход O(n)
     * (ожидаемый вывод: Индексы: 0 и 2, так как 2 + 8 = 10).
     */
    public static void findSprintTasksPair() {
        List<Integer> points = List.of(2, 5, 8, 13, 1);
        int target = 10;

        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < points.size(); i++) {
            int point = points.get(i);
            int need = target - point;

            if (seen.containsKey(need)) {
                System.out.println("Индексы " + seen.get(need) + " " + i);
                break;
            }

            seen.put(point, i);
        }
    }

    /**
     * Валидные скобки через стек ArrayDeque (O(n)).
     * Дана строка со скобками: brackets = "({[]})".
     * Проверь с помощью стека Deque<Character> stack = new ArrayDeque<>(),
     * правильно ли расставлены скобки (ожидаемый вывод: true).
     */
    public static void checkValidBrackets() {
        String brackets = "({[]})";
        Deque<Character> stack = new ArrayDeque<>();
        boolean isValid = true;

        for (int i = 0; i < brackets.length(); i++) {
            char ch = brackets.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }
                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    isValid = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            isValid = false;
        }
        System.out.println(isValid);
    }

    /**
     * Базовый стек ArrayDeque — только круглые скобки (O(n)).
     * Дана строка из математической формулы: formula = "((a + b) * (c - d))".
     * Проверь с помощью стека Deque<Character> stack = new ArrayDeque<>(),
     * правильно ли расставлены круглые скобки '(' и ')' (ожидаемый вывод: true).
     * Подсказка: любые другие символы ('a', '+', ' ') просто игнорируем!
     */
    public static void checkSimpleParentheses() {
        String formula = "((a + b) * (c - d))";
        Deque<Character> stack = new ArrayDeque<>();
        boolean isValid = true;

        for (int i = 0; i < formula.length(); i++) {

            char ch = formula.charAt(i);

            if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }

                stack.pop();
            }
        }

        if (!stack.isEmpty()) {
            isValid = false;
        }

        System.out.println(isValid);
    }

    /**
     * Контрольная проверка валидности скобок (по памяти, O(n)).
     * Дана строка из JSON-парсера: payload = "{[()]}(".
     * Проверь с помощью стека ArrayDeque, все ли скобки закрыты корректно
     * (ожидаемый вывод: false).
     */
    public static void checkJsonBracketsByMemory() {
        String payload = "{[()]}(";
        Deque<Character> stack = new ArrayDeque<>();
        boolean isValid = true;

        for (int i = 0; i < payload.length(); i++) {

            char ch = payload.charAt(i);

            if (ch == '{' || ch == '[' || ch == '(') {
                stack.push(ch);
            } else if (ch == '}' || ch == ']' || ch == ')') {

                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                        (ch == ']' && top != '[') ||
                        (ch == '}' && top != '{')) {
                    isValid = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            isValid = false;
        }

        System.out.println(isValid);
    }

    /**
     * (Bubble Sort с оптимизацией swapped).
     * Дан массив кодов ответа: codes = {502, 200, 404, 201, 500}.
     * Отсортируй его по возрастанию пузырьком с ранним выходом swapped
     * (ожидаемый вывод: [200, 201, 404, 500, 502]).
     */
    public static void drillBubbleSort() {
        int[] codes = {502, 200, 404, 201, 500};

        for (int i = 0; i < codes.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < codes.length - 1 - i; j++) {
                if (codes[j] > codes[j + 1]) {
                    int temp = codes[j];
                    codes[j] = codes[j + 1];
                    codes[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
        System.out.println(Arrays.toString(codes));
    }

    /**
     * (Two Pointers).
     * Дан массив символов: chars = {'d', 'o', 'c', 'k', 'e', 'r'}.
     * Разверни его НА МЕСТЕ за O(1) по памяти (ожидаемый вывод: [r, e, k, c, o, d]).
     */
    public static void drillReverseArray() {
        char[] chars = {'d', 'o', 'c', 'k', 'e', 'r'};
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }
        System.out.println(Arrays.toString(chars));
    }

    /**
     * Переворот строки.
     * Дана строка: text = "automation".
     * Разверни её двумя способами и выведи оба результата:
     * 1) Ручным способом через char[] и Two Pointers (chars = text.toCharArray() -> разворот -> new String(chars));
     * 2) В одну строчку через StringBuilder (new StringBuilder(text).reverse().toString())
     * (ожидаемый вывод: noitamotua).
     */
    public static void drillReverseString() {
        String text = "automation";
        char[] simbols = text.toCharArray();
        int left = 0;
        int right = simbols.length - 1;

        while (left < right) {
            char temp = simbols[left];
            simbols[left] = simbols[right];
            simbols[right] = temp;

            left++;
            right--;
        }

        String result = new String(simbols);
        System.out.println(result);

        String quickResult = new StringBuilder(text).reverse().toString();
        System.out.println(quickResult);
    }

    /**
     * (Проверка палиндрома через Two Pointers, O(n) по времени и O(1) по памяти).
     * Дана строка: word = "radar".
     * Проверь с помощью двух указателей left и right (через word.charAt(...)),
     * читается ли слово одинаково слева направо и справа налево
     * (ожидаемый вывод: true).
     */
    public static void drillPalindrome() {
        String word = "radar";
        boolean isPalindrome = true;

        int left = 0;
        int right = word.length() - 1;

        while (left < right) {

            if (word.charAt(left) != word.charAt(right)) {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }
        System.out.println(isPalindrome);
    }

    /**
     * (Второй максимум за один проход O(n)).
     * Дан массив времени ответа (мс): times = {45, 120, 89, 310, 310, 205}.
     * Найди и выведи ВТОРОЕ по величине уникальное время БЕЗ сортировки за один проход O(n)
     * (ожидаемый вывод: 205).
     */
    public static void drillSecondMax() {
        int[] times = {45, 120, 89, 310, 310, 205};
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < times.length; i++) {
            int num = times[i];

            if (num > firstMax) {
                secondMax = firstMax;
                firstMax = num;
            } else if (num > secondMax && num < firstMax) {
                secondMax = num;
            }
        }
        System.out.println(secondMax);
    }

    /**
     * (Two Pointers — проверка палиндрома, O(1) памяти).
     * Дана строка: text = "level".
     * Проверь с помощью двух указателей left и right, является ли она палиндромом
     * (ожидаемый вывод: true).
     */
    public static void warmupPalindrome() {
        String text = "level";
        boolean isPalindrome = true;
        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }
        System.out.println(isPalindrome);
    }

    /**
     * (Проверка анаграмм через HashMap, O(n)).
     * Даны две строки: w1 = "restful", w2 = "fluster".
     * Проверь с помощью одного HashMap<Character, Integer>, являются ли они анаграммами
     * (не забудь защиту по длине в самом начале! Ожидаемый вывод: true).
     */
    public static void drillAnagrams() {
        String w1 = "restful";
        String w2 = "fluster";
        boolean isAnagrams = true;

        Map<Character, Integer> freq = new HashMap<>();

        if (w1.length() != w2.length()) {
            isAnagrams = false;
            System.out.println(isAnagrams);
            return;
        }

        for (int i = 0; i < w1.length(); i++) {
            char simbol = w1.charAt(i);
            int current = freq.getOrDefault(simbol, 0);
            int update = current + 1;
            freq.put(simbol, update);
        }

        for (int i = 0; i < w2.length(); i++) {
            char simbol = w2.charAt(i);
            int current = freq.getOrDefault(simbol, 0);

            if (current == 0) {
                isAnagrams = false;
                break;
            }

            int update = current - 1;

            freq.put(simbol, update);
        }
        System.out.println(isAnagrams);
    }

    /**
     * (Two Sum через HashMap, O(n)).
     * Дан массив чисел: nums = {7, 2, 13, 11, 8}, целевая сумма: target = 20.
     * Найди и выведи ИНДЕКСЫ двух чисел, которые в сумме дают 20, за один проход O(n)
     * (ожидаемый вывод: Индексы: 0 и 2, так как 7 + 13 = 20).
     */
    public static void drillTwoSum() {
        int[] nums = {7, 2, 13, 11, 8};
        int target = 20;
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int needed = target - num;

            if (seen.containsKey(needed)) {
                System.out.println("Индексы " + seen.get(needed) + " " + i);
                break;
            }

            seen.put(num, i);
        }
    }

    /**
     * (Валидные скобки через стек ArrayDeque, O(n)).
     * Дана строка из конфига: config = "{[()]}".
     * Проверь с помощью стека Deque<Character> stack = new ArrayDeque<>(),
     * правильно ли расставлены все три вида скобок (), {}, []
     * (ожидаемый вывод: true).
     */
    public static void drillValidBrackets() {
        String config = "{[()]}";
        Deque<Character> stack = new ArrayDeque<>();
        boolean isValid = true;

        for (int i = 0; i < config.length(); i++) {
            char br = config.charAt(i);

            if (br == '{' || br == '[' || br == '(') {
                stack.push(br);
            } else if (br == '}' || br == ']' || br == ')') {
                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }

                char top = stack.pop();

                if (br == '}' && top != '{' || br == ']' && top != '[' || br == ')' && top != '(') {
                    isValid = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            isValid = false;
        }

        System.out.println(isValid);
    }

    /**
     * (Bubble Sort с оптимизацией swapped, O(n^2) / O(n)).
     * Дан массив приоритетов багов: priorities = {4, 1, 5, 2, 3}.
     * Отсортируй его по возрастанию пузырьком с ранним выходом swapped
     * (ожидаемый вывод: [1, 2, 3, 4, 5]).
     */
    public static void warmupBubbleSortDay2() {
        int[] priorities = {4, 1, 5, 2, 3};


        for (int i = 0; i < priorities.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < priorities.length - 1 - i; j++) {

                if (priorities[j] > priorities[j + 1]) {
                    int temp = priorities[j];
                    priorities[j] = priorities[j + 1];
                    priorities[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
        System.out.println(Arrays.toString(priorities));
    }

    /**
     * (Ручной разворот строки через Two Pointers, O(n)).
     * Дана строка: framework = "restassured".
     * Разверни её вручную через toCharArray() + Two Pointers + new String(...)
     * (ожидаемый вывод: derussatser).
     */
    public static void warmupReverseStringDay2() {
        String framework = "restassured";
        char[] simbols = framework.toCharArray();
        int left = 0;
        int right = simbols.length - 1;

        while (left < right) {
            char temp = simbols[left];
            simbols[left] = simbols[right];
            simbols[right] = temp;

            left++;
            right--;
        }

        String result = new String(simbols);
        System.out.println(result);
    }

    /**
     * (Проверка анаграмм через HashMap на коварном кейсе, O(n)).
     * Даны две строки одинаковой длины: s1 = "aabb", s2 = "abbb".
     * Проверь с помощью одного HashMap<Character, Integer>, являются ли они анаграммами
     * (ожидаемый вывод: false).
     */
    public static void drillAnagramsTrapCase() {
        String s1 = "aabb";
        String s2 = "abbb";
        boolean isAnagram = true;

        Map<Character, Integer> freq = new HashMap<>();

        if (s1.length() != s2.length()) {
            isAnagram = false;
            System.out.println(isAnagram);
            return;
        }

        for (int i = 0; i < s1.length(); i++) {
            char s1Char = s1.charAt(i);
            int current = freq.getOrDefault(s1Char, 0);
            int update = current + 1;

            freq.put(s1Char, update);
        }

        for (int i = 0; i < s2.length(); i++) {
            char s2Char = s2.charAt(i);
            int current = freq.getOrDefault(s2Char, 0);

            if (current == 0) {
                isAnagram = false;
                break;
            }

            int update = current - 1;

            freq.put(s2Char, update);
        }
        System.out.println(isAnagram);
    }

    /**
     * (Two Sum через HashMap, O(n) — круг суперавтоматизма).
     * Дан массив кодов/идентификаторов: ids = {14, 27, 9, 41, 18}, целевая сумма: target = 45.
     * Найди и выведи ИНДЕКСЫ двух чисел, которые в сумме дают 45, за один проход O(n)
     * (ожидаемый вывод: Индексы: 1 и 4, так как 27 + 18 = 45).
     */
    public static void drillTwoSumRound2() {
        int[] ids = {14, 27, 9, 41, 18};
        int target = 45;

        Map<Integer, Integer> freq = new HashMap<>();

        for (int i = 0; i < ids.length; i++) {
            int id = ids[i];
            int need = target - id;

            if (freq.containsKey(need)) {
                System.out.println("Индексы " + freq.get(need) + " " + i);
                break;
            }

            freq.put(id, i);
        }
    }

    /**
     * (Валидные скобки через стек ArrayDeque, O(n) — круг суперавтоматизма).
     * Дана строка из ответа API: response = "[{()}](".
     * Проверь с помощью стека Deque<Character> stack = new ArrayDeque<>(),
     * правильно ли расставлены все три вида скобок (), {}, []
     * (ожидаемый вывод: false).
     */
    public static void drillValidBracketsRound2() {
        String response = "[{()}](";
        Deque<Character> stack = new ArrayDeque<>();
        boolean isValid = true;

        for (int i = 0; i < response.length(); i++) {
            char br = response.charAt(i);

            if (br == '[' || br == '{' || br == '(') {
                stack.push(br);
            } else if (br == ']' || br == '}' || br == ')') {

                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }

                char top = stack.pop();

                if (br == ']' && top != '[' || br == '}' && top != '{' || br == ')' && top != '(') {
                    isValid = false;
                    break;
                }

            }
        }

        if (!stack.isEmpty()) {
            isValid = false;
        }

        System.out.println(isValid);
    }

    /**
     * (Bubble Sort с оптимизацией swapped, O(n^2) / O(n)).
     * Дан массив времени загрузки страниц (мс): loadTimes = {850, 320, 610, 190, 440}.
     * Отсортируй его по возрастанию пузырьком с ранним выходом swapped
     * (ожидаемый вывод: [190, 320, 440, 610, 850]).
     */
    public static void warmupBubbleSortFriday() {
        int[] loadTimes = {850, 320, 610, 190, 440};

        for (int i = 0; i < loadTimes.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < loadTimes.length - 1 - i; j++) {

                if (loadTimes[j] > loadTimes[j + 1]) {
                    int temp = loadTimes[j];
                    loadTimes[j] = loadTimes[j + 1];
                    loadTimes[j + 1] = temp;
                    swapped = true;
                }

            }

            if (!swapped) {
                break;
            }

        }
        System.out.println(Arrays.toString(loadTimes));
    }

    /**
     * (Two Pointers — проверка палиндрома, O(n) по времени и O(1) по памяти).
     * Дана строка: word = "refer".
     * Проверь с помощью двух указателей left и right, является ли она палиндромом
     * (ожидаемый вывод: true).
     */
    public static void warmupPalindromeFriday() {
        String word = "refer";
        boolean isPalindrome = true;
        int left = 0;
        int right = word.length() - 1;

        while (left < right) {

            if (word.charAt(left) != word.charAt(right)) {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }

        System.out.println(isPalindrome);
    }

    /**
     * (Two Sum через HashMap, O(n)).
     * Дан массив кодов/сумм: amounts = {350, 120, 890, 430, 210}, целевая сумма: target = 550.
     * Найди и выведи ИНДЕКСЫ двух чисел, которые в сумме дают 550, за один проход O(n)
     * (ожидаемый вывод: Индексы 1 3, так как 120 + 430 = 550).
     */
    public static void mondayConcreteTwoSum() {
        int[] amounts = {350, 120, 890, 430, 210};
        int target = 550;

        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < amounts.length; i++) {
            int amount = amounts[i];
            int needed = target - amount;

            if (seen.containsKey(needed)) {
                System.out.println("Индексы " + seen.get(needed) + " " + i);
                break;
            }

            seen.put(amount, i);
        }
    }

    /**
     * (Валидные скобки через стек ArrayDeque, O(n)).
     * Дана строка из ответа парсера: payload = "{[()]}[]".
     * Проверь с помощью стека Deque<Character> stack = new ArrayDeque<>(),
     * правильно ли расставлены все три вида скобок (), {}, []
     * (ожидаемый вывод: true).
     */
    public static void mondayConcreteValidBrackets() {
        String payload = "{[()]}[]";
        boolean isValid = true;
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < payload.length(); i++) {
            char bracket = payload.charAt(i);

            if (bracket == '{' || bracket == '[' || bracket == '(') {
                stack.push(bracket);
            } else if (bracket == '}' || bracket == ']' || bracket == ')') {
                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }

                char top = stack.pop();

                if (bracket == '}' && top != '{' || bracket == ']' && top != '[' || bracket == ')' && top != '(') {
                    isValid = false;
                    break;
                }
            }
        }
        if (!stack.isEmpty()) {
            isValid = false;
        }

        System.out.println(isValid);
    }

    /**
     * (Валидные скобки через стек ArrayDeque, O(n)).
     * Дана строка из конфига: config = "({[]})[".
     * Проверь с помощью Deque<Character> stack = new ArrayDeque<>(),
     * корректно ли расставлены все три вида скобок (), {}, []
     * (ожидаемый вывод: false).
     */
    public static void tuesdayConcreteValidBrackets() {
        String config = "({[]})[";
        boolean isValid = true;

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < config.length(); i++) {
            char br = config.charAt(i);

            if (br == '(' || br == '{' || br == '[') {
                stack.push(br);
            } else if (br == ')' || br == '}' || br == ']') {
                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }

                char top = stack.pop();

                if (br == ')' && top != '(' || br == '}' && top != '{' || br == ']' && top != '[') {
                    isValid = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            isValid = false;
        }

        System.out.println(isValid);
    }

    /**
     * (Проверка анаграмм через один HashMap, O(n)).
     * Даны две строки: first = "listen", second = "silents".
     * Проверь с помощью HashMap<Character, Integer>, являются ли они анаграммами
     * (ожидаемый вывод: false).
     */
    public static void tuesdayConcreteAnagrams() {
        String first = "listen";
        String second = "silents";
        boolean isAnagram = true;
        Map<Character, Integer> freq = new HashMap<>();

        if (first.length() != second.length()) {
            isAnagram = false;
            System.out.println(isAnagram);
            return;
        }

        for (int i = 0; i < first.length(); i++) {
            char simbol = first.charAt(i);
            int count = freq.getOrDefault(simbol, 0);
            int update = count + 1;

            freq.put(simbol, update);
        }

        for (int i = 0; i < second.length(); i++) {
            char simbol = second.charAt(i);
            int count = freq.getOrDefault(simbol, 0);

            if (count == 0) {
                isAnagram = false;
                break;
            }

            int update = count - 1;

            freq.put(simbol, update);
        }
        System.out.println(isAnagram);
    }

    /**
     * (Two Sum через HashMap, O(n)).
     * Дан массив сумм заказов: orderSums = {270, 640, 150, 410, 820}, целевая сумма: target = 790.
     * Найди и выведи индексы двух элементов, которые в сумме дают 790, за один проход O(n)
     * (ожидаемый вывод: Индексы 1 2, так как 640 + 150 = 790).
     */
    public static void wednesdayTwoSum() {
        int[] orderSums = {270, 640, 150, 410, 820};
        int target = 790;

        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < orderSums.length; i++) {
            int order = orderSums[i];
            int needed = target - order;

            if (seen.containsKey(needed)) {
                System.out.println("Индексы: " + seen.get(needed) + " " + i);
                break;
            }

            seen.put(order, i);
        }
    }

    /**
     * (BankAccount + чёрный список + сортировка по алфавиту, O(n + k log k)).
     * Оставь только владельцев счетов, у которых НЕТ ни одной транзакции из чёрного списка blockedTx,
     * и выведи их имена без повторов строго по алфавиту
     * (ожидаемый вывод: [Anna, Petr]).
     */
    public static void findCleanHoldersSorted() {
        long start = System.nanoTime();

        List<BankAccount> accounts = List.of(
                new BankAccount("Petr", "RUB", List.of("TX_10", "TX_20")),
                new BankAccount("Ivan", "RUB", List.of("TX_30", "TX_FRAUD")),
                new BankAccount("Anna", "USD", List.of("TX_40")),
                new BankAccount("Oleg", "EUR", List.of("TX_DARK", "TX_50")),
                new BankAccount("Anna", "EUR", List.of("TX_60"))
        );

        List<String> blockedTx = List.of("TX_FRAUD", "TX_DARK");
        Set<String> blockedTxSet = new HashSet<>(blockedTx);

        List<String> result = accounts.stream()
                .filter(acc -> acc.getTransactions().stream()
                        .noneMatch(blockedTxSet::contains))
                .map(BankAccount::getHolder)
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(result);

        long end = System.nanoTime();
        double finishTime = (end - start) / 1_000_000.0;
        System.out.println("Время в мс " + finishTime);
    }

    /**
     * (BankAccount + чёрный список + сортировка по алфавиту, O(n + k log k)).
     * Оставь только владельцев счетов, у которых НЕТ ни одной транзакции из чёрного списка blockedTx,
     * и выведи их имена без повторов строго по алфавиту
     * (ожидаемый вывод: [Anna, Petr]).
     */
    public static void findCleanHoldersSortedByLoop() {
        List<BankAccount> accounts = List.of(
                new BankAccount("Petr", "RUB", List.of("TX_10", "TX_20")),
                new BankAccount("Ivan", "RUB", List.of("TX_30", "TX_FRAUD")),
                new BankAccount("Anna", "USD", List.of("TX_40")),
                new BankAccount("Oleg", "EUR", List.of("TX_DARK", "TX_50")),
                new BankAccount("Anna", "EUR", List.of("TX_60"))
        );

        List<String> blockedTx = List.of("TX_FRAUD", "TX_DARK");
        Set<String> blockedTxSet = new HashSet<>(blockedTx);
        Set<String> result = new TreeSet<>();

        for (int i = 0; i < accounts.size(); i++) {
            boolean hasBlocked = false;
            BankAccount acc = accounts.get(i);
            List<String> transList = acc.getTransactions();

            for (int j = 0; j < transList.size(); j++) {
                if (blockedTxSet.contains(transList.get(j))) {
                    hasBlocked = true;
                    break;
                }
            }

            if (!hasBlocked) {
                result.add(acc.getHolder());
            }
        }
        System.out.println(result);
    }

    /**
     * Ядро 1 (Bubble Sort с флагом swapped на int[], O(n^2) / O(n)).
     * Дан массив таймаутов: timeouts = {640, 120, 890, 45, 310}.
     * Отсортируй его по возрастанию пузырьком с ранним выходом swapped
     * (ожидаемый вывод: [45, 120, 310, 640, 890]).
     */
    public static void coreBubbleSort() {
        long start = System.nanoTime();

        int[] timeouts = {640, 120, 890, 45, 310};
        for (int i = 0; i < timeouts.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < timeouts.length - 1 - i; j++) {
                if (timeouts[j] > timeouts[j + 1]) {
                    int temp = timeouts[j];
                    timeouts[j] = timeouts[j + 1];
                    timeouts[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        System.out.println(Arrays.toString(timeouts));

        long end = System.nanoTime();
        double finish = (end - start) / 1_000_000.0;
        System.out.println("Finish " + finish);
    }

    /**
     * Ядро 2 (Палиндром: обычный за O(1) памяти и «грязный» через StringBuilder, O(n)).
     * 1) Проверь обычное слово simple = "level" через Two Pointers и charAt() (ожидаемый вывод: true).
     * 2) Очисти строку dirty = "No 'x' in Nixon" (только буквы и цифры в нижнем регистре)
     * и проверь её на палиндром через Two Pointers (ожидаемый вывод: true).
     */
    public static void corePalindromes() {

        String simple = "level";
        String dirty = "No 'x' in Nixon";
        boolean isPalindromes = true;
        int left = 0;
        int right = simple.length() - 1;
        StringBuilder sbClean = new StringBuilder();

        while (left < right) {
            if (simple.charAt(left) != simple.charAt(right)) {
                isPalindromes = false;
                break;
            }

            left++;
            right--;
        }
        System.out.println("simple " + isPalindromes);

        for (int i = 0; i < dirty.length(); i++) {
            char ch = dirty.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                sbClean.append(ch);
            }
        }

        String cleanStringLowerCase = sbClean.toString().toLowerCase();
        System.out.println(cleanStringLowerCase);

        isPalindromes = true;
        left = 0;
        right = cleanStringLowerCase.length() - 1;

        while (left < right) {
            if (cleanStringLowerCase.charAt(left) != cleanStringLowerCase.charAt(right)) {
                isPalindromes = false;
                break;
            }

            left++;
            right--;
        }

        System.out.println("dirty " + isPalindromes);
    }

    /**
     * Ядро 3 (Проверка анаграмм на одном HashMap<Character, Integer>, O(n)).
     * Даны две строки: first = "aabbcc", second = "baccba".
     * Проверь через один словарь частот, являются ли они анаграммами
     * (ожидаемый вывод: true).
     */
    public static void coreAnagrams() {
        String first = "aabbcc";
        String second = "baccba";
        boolean isAnagram = true;

        Map<Character, Integer> freq = new HashMap<>();

        if (first.length() != second.length()) {
            isAnagram = false;
            System.out.println(isAnagram);
            return;
        }

        for (int i = 0; i < first.length(); i++) {
            char ch = first.charAt(i);
            int count = freq.getOrDefault(ch, 0);

            freq.put(ch, count + 1);
        }

        for (int i = 0; i < second.length(); i++) {
            char ch = second.charAt(i);
            int count = freq.getOrDefault(ch, 0);

            if (count == 0) {
                isAnagram = false;
                break;
            }

            freq.put(ch, count - 1);
        }
        System.out.println(isAnagram);
    }

    /**
     * (Валидные скобки через стек ArrayDeque, O(n)).
     * Дана строка из ответа парсера: expr = "{[()]}()[]".
     * Проверь с помощью Deque<Character> stack = new ArrayDeque<>(),
     * корректно ли расставлены все три вида скобок (), {}, []
     * (ожидаемый вывод: true).
     */
    public static void thursdayValidBrackets() {
        String expr = "{[()]}()[]";
        boolean isValid = true;
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < expr.length(); i++) {
            char br = expr.charAt(i);

            if (br == '{' || br == '[' || br == '(') {
                stack.push(br);
            } else if (br == '}' || br == ']' || br == ')') {
                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }

                char top = stack.pop();

                if (br == '}' && top != '{' || br == ']' && top != '[' || br == ')' && top != '(') {
                    isValid = false;
                    break;
                }
            }

        }

        if (!stack.isEmpty()) {
            isValid = false;
        }
        System.out.println(isValid);
    }

    /**
     * (Первый уникальный символ в строке, O(n)).
     * Дана строка: input = "automation_auto".
     * Найди и выведи первый символ, который встречается в строке ровно 1 раз
     * (ожидаемый вывод: m).
     */
    public static void firstUniqueChar() {
        String input = "automation_auto";

        Map<Character, Integer> freq = new LinkedHashMap<>();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            int count = freq.getOrDefault(ch, 0);

            freq.put(ch, count + 1);

        }
        System.out.println(freq);

        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey());
                break;
            }
        }
    }

    /**
     * (Второй максимум + защита от крайних случаев, O(n) / O(1)).
     * Напиши вспомогательный метод findSecondMax(int[] nums), который возвращает Integer
     * (или null, если второго уникального максимума нет):
     * - если nums == null или nums.length < 2 -> вернуть null;
     * - учесть отрицательные числа (не стартовать с 0!) и дубли максимума ({10, 10, 5} -> 5);
     * - если все элементы равны ({7, 7, 7}) -> вернуть null.
     * Прогони его на {-10, -3, -3, -25}, {10, 10, 5}, {7, 7, 7}, {} и null.
     */
    public static void secondMaxWithEdgeCases() {
        System.out.println(findSecondMax(new int[]{-10, -3, -3, -25})); // -10
        System.out.println(findSecondMax(new int[]{10, 10, 5}));        // 5
        System.out.println(findSecondMax(new int[]{7, 7, 7}));          // null
        System.out.println(findSecondMax(new int[]{}));                 // null
        System.out.println(findSecondMax(null));                  // null
    }

    private static Integer findSecondMax(int[] nums) {
        Integer firstMax = null;
        Integer secondMax = null;

        if (nums == null || nums.length < 2) {
            return null;
        }

        for (int i = 0; i < nums.length; i++) {
            Integer num = nums[i];

            if (firstMax == null || num > firstMax) {
                secondMax = firstMax;
                firstMax = num;
            } else if (num < firstMax && (secondMax == null || num > secondMax)) {
                secondMax = num;
            }
        }
        return secondMax;
    }

    /**
     * Ядро A (Разворот строки на месте через Two Pointers, O(n) / O(n) под char[]).
     * Дана строка: token = "regression".
     * Переведи её в char[], разверни на месте указателями left и right через temp
     * (без StringBuilder.reverse()) и выведи новую строку
     * (ожидаемый вывод: noisserger).
     */
    public static void coreReverseStringInPlace() {
        String token = "regression";
        char[] chars = token.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }

        String result = new String(chars);
        System.out.println(result);
    }

    public static void coreReverseString() {
        String token = "regression";
        StringBuilder sb = new StringBuilder();

        for (int i = token.length() - 1; i >= 0; i--) {
            sb.append(token.charAt(i));
        }

        String result = sb.toString();
        System.out.println(result);
    }

    public static void coreReverseStringByReverse() {
        String token = "regression";
        String result = new StringBuilder(token).reverse().toString();

        System.out.println(result);
    }

    /**
     * Ядро B (Удаление дубликатов с сохранением порядка + сверка ожидаемого и фактического списка, O(n)).
     * Даны ожидаемые и фактические ID из теста:
     * expected = List.of("ORD-1", "ORD-2", "ORD-3", "ORD-4"),
     * actual = List.of("ORD-3", "ORD-1", "ORD-3", "ORD-9").
     * 1) Убери дубликаты из actual с сохранением порядка первого появления (LinkedHashSet);
     * 2) Найди и выведи ID из expected, которых не хватает в actual (справочник в HashSet, цикл по expected)
     * (ожидаемый вывод: уникальные [ORD-3, ORD-1, ORD-9], пропавшие [ORD-2, ORD-4]).
     */
    public static void coreSetsAndDiff() {
        List<String> expected = List.of("ORD-1", "ORD-2", "ORD-3", "ORD-4");
        List<String> actual = List.of("ORD-3", "ORD-1", "ORD-3", "ORD-9");
        Set<String> actualSet = new LinkedHashSet<>(actual);
        List<String> result = new ArrayList<>();

        for (int i = 0; i < expected.size(); i++) {
            if (!actualSet.contains(expected.get(i))) {
                result.add(expected.get(i));
            }
        }

        System.out.println(actualSet);
        System.out.println(result);
    }

    /**
     * Ядро C (Группировка строк по ключу в Map<String, List<String>>, O(n)).
     * Дан массив упавших тестов:
     * failed = {"auth:loginTest", "orders:createTest", "auth:logoutTest", "payments:refundTest", "orders:cancelTest"}.
     * Разбей каждую строку по ":" и сгруппируй имена тестов по сервису
     * (ожидаемый вывод: {auth=[loginTest, logoutTest], orders=[createTest, cancelTest], payments=[refundTest]}).
     */
    public static void coreGroupTestsByService() {
        String[] failed = {
                "auth:loginTest", "orders:createTest", "auth:logoutTest",
                "payments:refundTest", "orders:cancelTest"
        };

        Map<String, List<String>> grouped = new HashMap<>();

        for (int i = 0; i < failed.length; i++) {
            String[] part = failed[i].split(":");
            String nameService = part[0];
            String test = part[1];

            if (!grouped.containsKey(nameService)) {
                grouped.put(nameService, new ArrayList<>());
            }

            grouped.get(nameService).add(test);
        }
        System.out.println(grouped);
    }
}