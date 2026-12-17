package livecoding.tasks;

import java.util.*;

public class DailyWarmupTasks {

    public static void main(String[] args) {
        runDay1();
    }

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
}