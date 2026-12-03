package livecoding.tasks;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BlindCollectionTasks {

    public static void main(String[] args) {
//        findLostTests();
        findDuplicateErrorCodes();
    }

    /**
     * Поиск потерянных автотестов.
     * Вчера в регрессе прогнали полный набор тестов: yesterdayTests.
     * Сегодня в ночном прогоне запустились только тесты из todayTests.
     * Выведи названия всех тестов, которые были вчера, но потерялись сегодня (testPayment, testProfile),
     * так, чтобы проверка работала за линейное время O(n) без вложенных циклов.
     */
    public static void findLostTests() {
        List<String> yesterdayTests = List.of("testLogin", "testPayment", "testSearch", "testProfile", "testLogout");
        List<String> todayTests = List.of("testLogin", "testSearch", "testLogout");

        Set<String> todayTestsSet = new HashSet<>(todayTests);

        for (int i = 0; i < yesterdayTests.size(); i++) {
            if (!todayTestsSet.contains(yesterdayTests.get(i))) {
                System.out.println(yesterdayTests.get(i));
            }
        }
    }

    /**
     * Поиск всех уникальных дубликатов в логе ошибок.
     * Дан список кодов ошибок, пришедших с продакшена за час: errorCodes.
     * Собери и выведи список ТОЛЬКО тех кодов ошибок, которые повторились 2 и более раз,
     * причём каждый такой повторяющийся код должен попасть в итоговый список ровно ОДИН раз
     * (ожидаемый вывод: [500, 502]).
     */
    public static void findDuplicateErrorCodes() {
        List<Integer> errorCodes = List.of(500, 404, 502, 500, 503, 502, 500, 401);
        Set<Integer> result = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for (int i = 0; i < errorCodes.size(); i++) {
            if (!duplicates.add(errorCodes.get(i))) {
                result.add(errorCodes.get(i));
            }
        }
        System.out.println(result);
    }
}