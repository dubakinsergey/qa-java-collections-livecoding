package livecoding.tasks;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BlindCollectionTasks {

    public static void main(String[] args) {
        findLostTests();
    }

    /**
     * Задача 12.1. Поиск потерянных автотестов.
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
}