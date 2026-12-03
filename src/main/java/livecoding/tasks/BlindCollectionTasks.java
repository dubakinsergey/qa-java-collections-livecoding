package livecoding.tasks;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class BlindCollectionTasks {

    public static void main(String[] args) {
        findLostTests();
        findDuplicateErrorCodes();
        findMostFrequentEndpoint();
        groupUsersByRole();
        findCommonUserIds();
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

    /**
     * Поиск самого нагруженного эндпоинта API.
     * Дан лог входящих HTTP-запросов за минуту: endpoints.
     * Найди и выведи название эндпоинта, который вызывали ЧАЩЕ ВСЕХ,
     * а также количество его вызовов (ожидаемый вывод: /api/orders -> 4).
     */
    public static void findMostFrequentEndpoint() {
        List<String> endpoints = List.of(
                "/api/users",
                "/api/orders",
                "/api/auth",
                "/api/orders",
                "/api/users",
                "/api/orders",
                "/api/cart",
                "/api/orders"
        );

        long max = Long.MIN_VALUE;
        String bestEndpoint = null;

        Map<String, Long> freqEndpoints = endpoints.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        for (Map.Entry<String, Long> entry : freqEndpoints.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                bestEndpoint = entry.getKey();
            }
        }
        System.out.println(bestEndpoint + " -> " + max);
    }

    /**
     * Распределение пользователей по ролям.
     * Дан список записей формата "Имя:Роль": userRecords.
     * Сгруппируй имена пользователей по их ролям и выведи результат
     * (ожидаемый вывод: {ADMIN=[Hasl, Max], QA=[Ivan, Olga], DEV=[Alex]}).
     */
    public static void groupUsersByRole() {
        List<String> userRecords = List.of(
                "Hasl:ADMIN",
                "Ivan:QA",
                "Olga:QA",
                "Max:ADMIN",
                "Alex:DEV"
        );

        Map<String, List<String>> result = new HashMap<>();

        for (int i = 0; i < userRecords.size(); i++) {
            String[] part = userRecords.get(i).split(":");
            String name = part[0];
            String role = part[1];

            if (!result.containsKey(role)) {
                result.put(role, new ArrayList<>());
            }
            result.get(role).add(name);
        }
        System.out.println(result);
    }

    /**
     * Поиск пересечения двух списков ID.
     * Даны два списка ID пользователей: activeUsers (оплатили подписку) и betaUsers (участвуют в бета-тесте).
     * Выведи ID всех пользователей, которые есть В ОБОИХ списках одновременно,
     * так, чтобы код работал за линейное время O(n) без вложенных циклов
     * (ожидаемый вывод: 102 и 105).
     */
    public static void findCommonUserIds() {
        List<Integer> activeUsers = List.of(101, 102, 103, 104, 105);
        List<Integer> betaUsers = List.of(102, 105, 108, 110);
        Set<Integer> betaUsersSet = new HashSet<>(betaUsers);

        for (int i = 0; i < activeUsers.size(); i++) {
            if (betaUsersSet.contains(activeUsers.get(i))) {
                System.out.println(activeUsers.get(i));
            }
        }
    }
}