package livecoding.tasks;

import java.util.Arrays;

public class SortAndFilterTasks {

    public static void main(String[] args) {
//        sortStringAlphabetically();
//        sortStringManuallyBubble();
        checkDirtyPalindrome();
    }

    /**
     * Задача 1 (Сортировка строки по алфавиту через Arrays.sort, O(n log n)).
     * Дана строка: raw = "selenium".
     * Отсортируй все буквы в слове по алфавиту и выведи итоговую строку
     * (ожидаемый вывод: eeilmnsu).
     */
    public static void sortStringAlphabetically() {
        String raw = "selenium";
        char[] chars = raw.toCharArray();
        Arrays.sort(chars); // сортировка массива
        String result = new String(chars);

        System.out.println(Arrays.toString(chars));
        System.out.println(result);
    }

    /**
     * Задача 2 (Сортировка строки по алфавиту ВРУЧНУЮ без Arrays.sort, O(n^2)).
     * Дана строка: raw = "docker".
     * Переведи в char[] и отсортируй буквы по алфавиту своим пузырьком (с флагом swapped),
     * затем собери обратно в String и выведи (ожидаемый вывод: cdekor).
     */
    public static void sortStringManuallyBubble() {
        String raw = "docker";
        char[] simbols = raw.toCharArray();

        for (int i = 0; i < simbols.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < simbols.length - 1 - i; j++) {
                if (simbols[j] > simbols[j + 1]) {
                    char temp = simbols[j];
                    simbols[j] = simbols[j + 1];
                    simbols[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }

        String result = new String(simbols);
        System.out.println(result);
    }

    /**
     * Задача 3 (Фильтрация «грязной» строки + проверка палиндрома, O(n)).
     * Дана строка с пробелами, знаками препинания и разным регистром:
     * phrase = "A man, a plan, a canal: Panama".
     * 1) Оставь только буквы и цифры в нижнем регистре (Character.isLetterOrDigit(ch) + Character.toLowerCase(ch));
     * 2) Проверь очищенную строку на палиндром через Two Pointers
     * (ожидаемый вывод: true).
     */
    public static void checkDirtyPalindrome() {
        String phrase = "A man, a plan, a canal: Panama";
        StringBuilder sbClean = new StringBuilder();

        for (int i = 0; i < phrase.length(); i++) {
            char simbol = phrase.charAt(i);
            if (Character.isLetterOrDigit(simbol)) {
                sbClean.append(Character.toLowerCase(simbol));
            }
        }

        String str = sbClean.toString();
        boolean isPalindrome = true;
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }
        System.out.println(isPalindrome);
    }
}