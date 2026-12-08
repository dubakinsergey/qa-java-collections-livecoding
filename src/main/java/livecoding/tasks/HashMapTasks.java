package livecoding.tasks;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMapTasks {

    public static void main(String[] args) {
//        printDuplicateStatusCodes();
//        findFirstUniqueChar();
//        sumTestDurations();
        countFailedBrowsers();
    }

    /**
     * Дан список статусов ответов от микросервиса:
     * Посчитай, сколько раз встретился каждый код, и выведи только те коды,
     * которые упали (повторились) больше 1 раза (должно вывести 200 и 502).
     */
    public static void printDuplicateStatusCodes() {
        List<Integer> codes = List.of(200, 502, 200, 404, 502, 200, 503);

        Map<Integer, Integer> countCodes = new HashMap<>();

        for (int i = 0; i < codes.size(); i++) {
            Integer code = codes.get(i);
            Integer count = countCodes.getOrDefault(code, 0);
            Integer update = count + 1;
            countCodes.put(code, update);
        }

        for (Map.Entry<Integer, Integer> entry : countCodes.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey());
            }
        }
    }

    /**
     * (HashMap + 2 прохода).
     * Дана строка: text = "automation".
     * Найди и выведи ПЕРВЫЙ неповторяющийся символ в строке за O(n)
     * (ожидаемый вывод: u).
     */
    public static void findFirstUniqueChar() {
        String text = "automation";
        Map<Character, Integer> freq = new HashMap<>();

        for (int i = 0; i < text.length(); i++) {
            char simbol = text.charAt(i);
            int currentCoutn = freq.getOrDefault(simbol, 0);
            int updateCount = currentCoutn + 1;

            freq.put(simbol, updateCount);
        }
        System.out.println(freq);

        for (int i = 0; i < text.length(); i++) {
            char simbol = text.charAt(i);
            if (freq.get(simbol) == 1) {
                System.out.println(simbol);
                break;
            }
        }
    }

    /**
     * (HashMap + .split()).
     * Дан лог времени выполнения тестов в формате "Тест:Миллисекунды": durations.
     * Посчитай и выведи суммарное время выполнения по каждому тесту
     * (ожидаемый вывод: {testLogin=450, testCart=300, testPay=800}).
     */
    public static void sumTestDurations() {
        List<String> durations = List.of(
                "testLogin:200",
                "testCart:300",
                "testLogin:250",
                "testPay:800"
        );

        Map<String, Integer> result = new HashMap<>();

        for (int i = 0; i < durations.size(); i++) {
            String[] part = durations.get(i).split(":");
            String nameTest = part[0];
            int time = Integer.parseInt(part[1]);
            int currentTime = result.getOrDefault(nameTest, 0);
            int sumTime = currentTime + time;

            result.put(nameTest, sumTime);
        }
        System.out.println(result);
    }

    /**
     * (HashMap — частотный словарь).
     * Дан список браузеров, на которых упали тесты: browsers.
     * Посчитай и выведи, сколько раз упал каждый браузер
     * (ожидаемый вывод: {Chrome=3, Firefox=1, Safari=2}).
     */
    public static void countFailedBrowsers() {
        List<String> browsers = List.of("Chrome", "Safari", "Chrome", "Firefox", "Safari", "Chrome");

        Map<String, Integer> freq = new HashMap<>();

        for (int i = 0; i < browsers.size(); i++) {
            String name = browsers.get(i);

            freq.put(name, freq.getOrDefault(name, 0) + 1);
        }
        System.out.println(freq);
    }
}