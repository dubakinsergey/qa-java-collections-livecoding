package livecoding.tasks;

import java.util.Arrays;

public class AlgorithmTasks {

    public static void main(String[] args) {
        reverseCharArray();
        checkPalindrome();
        checkSymmetricArray();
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
}