package livecoding.tasks;

import livecoding.model.BankAccount;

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
        calculateDepartmentBudgets();
        findHighActivityHolders();
        groupHoldersByCurrencyUnique();
        findAccountsWithBannedPurchases();
        groupBuyersByCategory();
        topMostFrequentEndpoint();
        topFindUniqueDuplicates();
        topFilterCleanUsers();
        topFindMissingRoles();
        topFindCommonFailedTests();
        topRemoveDuplicatesKeepOrder();
        topGroupTestsByService();
        topFindSuspiciousAccounts();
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

    /**
     * Подсчёт общего бюджета по каждому отделу.
     * Дан список расходов по отделам в формате "Отдел-Сумма": expenses.
     * Посчитай и выведи общую сумму расходов для каждого отдела
     * (ожидаемый вывод: {QA=1800, DEV=4500, DEVOPS=2200}).
     */
    public static void calculateDepartmentBudgets() {
        List<String> expenses = List.of(
                "QA-1200",
                "DEV-3000",
                "DEVOPS-2200",
                "QA-600",
                "DEV-1500"
        );

        Map<String, Integer> result = new HashMap<>();

        for (int i = 0; i < expenses.size(); i++) {
            String[] part = expenses.get(i).split("-");
            String nameDepartment = part[0];
            int price = Integer.parseInt(part[1]);
            int current = result.getOrDefault(nameDepartment, 0);
            int update = current + price;
            result.put(nameDepartment, update);
        }
        System.out.println(result);
    }

    /**
     * Поиск активных клиентов с большим количеством покупок.
     * Дан список банковских счетов: accounts.
     * Посчитай общее количество совершённых транзакций (transactions) для КАЖДОГО клиента (holder)
     * по всем его счетам, и выведи имена только тех клиентов, у которых суммарно
     * 4 и более покупок (ожидаемый вывод: Hasl -> 6).
     */
    public static void findHighActivityHolders() {
        List<BankAccount> accounts = List.of(
                new BankAccount("Hasl", "USD", List.of("Crypto", "Auto", "Coffee")),
                new BankAccount("Ivan", "EUR", List.of("Food", "Taxi", "Coffee")),
                new BankAccount("Olga", "USD", List.of("Travel", "Hotel", "Food")),
                new BankAccount("Hasl", "EUR", List.of("Crypto", "Watches", "Taxi")),
                new BankAccount("Alex", "RUB", List.of("Rent", "Food", "Coffee")),
                new BankAccount("Max", "USD", List.of("Auto", "Travel", "Crypto"))
        );

        Map<String, Integer> freq = new HashMap<>();

        for (int i = 0; i < accounts.size(); i++) {
            BankAccount account = accounts.get(i);
            String nameHolder = account.getHolder();
            int currentCount = freq.getOrDefault(nameHolder, 0);
            int updateCount = currentCount + account.getTransactions().size();
            freq.put(nameHolder, updateCount);
        }

        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            if (entry.getValue() >= 4) {
                int countValue = entry.getValue();
                String name = entry.getKey();
                System.out.println(name + " -> " + countValue);
            }
        }
    }

    /**
     * Уникальные владельцы счетов по каждой валюте.
     * Дан список банковских счетов: accounts (у Ivan — два счёта в EUR!).
     * Собери и выведи по каждой валюте коллекцию УНИКАЛЬНЫХ имён клиентов, у которых есть счёт в этой валюте
     * (ожидаемый вывод: {USD=[Hasl, Olga, Max], EUR=[Ivan, Hasl], RUB=[Alex]} — без дубликатов Ivan в EUR!).
     */
    public static void groupHoldersByCurrencyUnique() {
        List<BankAccount> accounts = List.of(
                new BankAccount("Hasl", "USD", List.of("Crypto", "Auto", "Coffee")),
                new BankAccount("Ivan", "EUR", List.of("Food", "Taxi", "Coffee")),
                new BankAccount("Olga", "USD", List.of("Travel", "Hotel", "Food")),
                new BankAccount("Hasl", "EUR", List.of("Crypto", "Watches", "Taxi")),
                new BankAccount("Alex", "RUB", List.of("Rent", "Food", "Coffee")),
                new BankAccount("Ivan", "EUR", List.of("Flight", "Hotel")),
                new BankAccount("Max", "USD", List.of("Auto", "Travel", "Crypto"))
        );

        Map<String, Set<String>> holdersByCurrency = new HashMap<>();

        for (int i = 0; i < accounts.size(); i++) {
            BankAccount acc = accounts.get(i);
            String holder = acc.getHolder();
            String currency = acc.getCurrency();

            if (!holdersByCurrency.containsKey(currency)) {
                holdersByCurrency.put(currency, new LinkedHashSet<>());
            }

            holdersByCurrency.get(currency).add(holder);
        }
        System.out.println(holdersByCurrency);
    }

    /**
     * Антифрод-проверка счетов на запрещённые категории.
     * Дан список банковских счетов: accounts, а также чёрный список категорий покупок: bannedCategories.
     * Выведи имена владельцев и валюту ТОЛЬКО тех счетов, на которых была совершена
     * хотя бы одна покупка из чёрного списка, так, чтобы проверка покупки работала за O(1)
     * (ожидаемый вывод: Hasl (USD), Hasl (EUR), Alex (RUB), Max (USD)).
     */
    public static void findAccountsWithBannedPurchases() {
        List<BankAccount> accounts = List.of(
                new BankAccount("Hasl", "USD", List.of("Crypto", "Auto", "Coffee")),
                new BankAccount("Ivan", "EUR", List.of("Food", "Taxi", "Coffee")),
                new BankAccount("Olga", "USD", List.of("Travel", "Hotel", "Food")),
                new BankAccount("Hasl", "EUR", List.of("Crypto", "Watches", "Taxi")),
                new BankAccount("Alex", "RUB", List.of("Rent", "Gambling", "Coffee")),
                new BankAccount("Max", "USD", List.of("Auto", "Travel", "Crypto"))
        );
        List<String> bannedCategories = List.of("Crypto", "Gambling", "Weapons");
        Set<String> bannedCategoriesSet = new HashSet<>(bannedCategories);

        for (int i = 0; i < accounts.size(); i++) {
            BankAccount acc = accounts.get(i);

            for (int j = 0; j < acc.getTransactions().size(); j++) {
                if (bannedCategoriesSet.contains(acc.getTransactions().get(j))) {
                    System.out.println(acc.getHolder() + " (" + acc.getCurrency() + ")");
                    break;
                }
            }
        }
    }

    /**
     * Построение индекса покупателей по категориям.
     * Дан список банковских счетов: accounts.
     * Собери и выведи словарь, где ключом выступает КАТЕГОРИЯ ПОКУПКИ (например, "Coffee", "Crypto"),
     * а значением — коллекция УНИКАЛЬНЫХ имён клиентов, которые покупали эту категорию хотя бы раз
     * (например, для "Coffee" выведет [Hasl, Ivan, Alex]).
     */
    public static void groupBuyersByCategory() {
        List<BankAccount> accounts = List.of(
                new BankAccount("Hasl", "USD", List.of("Crypto", "Auto", "Coffee")),
                new BankAccount("Ivan", "EUR", List.of("Food", "Taxi", "Coffee")),
                new BankAccount("Olga", "USD", List.of("Travel", "Hotel", "Food")),
                new BankAccount("Hasl", "EUR", List.of("Crypto", "Watches", "Taxi")),
                new BankAccount("Alex", "RUB", List.of("Rent", "Food", "Coffee")),
                new BankAccount("Max", "USD", List.of("Auto", "Travel", "Crypto"))
        );

        Map<String, Set<String>> result = new HashMap<>();

        for (int i = 0; i < accounts.size(); i++) {
            BankAccount acc = accounts.get(i);
            String nameHolder = acc.getHolder();
            List<String> transaction = accounts.get(i).getTransactions();

            for (int j = 0; j < transaction.size(); j++) {
                String nameCategory = transaction.get(j);

                if (!result.containsKey(nameCategory)) {
                    result.put(nameCategory, new LinkedHashSet<>());
                }

                result.get(nameCategory).add(nameHolder);
            }
        }
        System.out.println(result);
    }

    /**
     * Топ-7 / Задача 1 (Частотный словарь + самый частый элемент, O(n)).
     * Дан список упавших эндпоинтов: endpoints = {"/login", "/cart", "/login", "/pay", "/cart", "/login"}.
     * Посчитай, сколько раз упал каждый эндпоинт, и выведи самый проблемный эндпоинт и число падений
     * (ожидаемый вывод: /login -> 3).
     */
    public static void topMostFrequentEndpoint() {
        List<String> endpoints = List.of("/login", "/cart", "/login", "/pay", "/cart", "/login");

        Map<String, Integer> freq = new HashMap<>();
        int countMost = Integer.MIN_VALUE;
        String nameEndpointMost = null;

        for (int i = 0; i < endpoints.size(); i++) {
            String endpoint = endpoints.get(i);
            int current = freq.getOrDefault(endpoint, 0);
            int update = current + 1;

            freq.put(endpoint, update);
        }

        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            if (entry.getValue() > countMost) {
                countMost = entry.getValue();
                nameEndpointMost = entry.getKey();
            }
        }
        System.out.println(nameEndpointMost + "-> " + countMost);
    }

    /**
     * Топ-7 / Задача 2 (Сбор уникальных дубликатов за O(n)).
     * Дан список ID транзакций: txIds = {"TX1", "TX2", "TX1", "TX3", "TX2", "TX1", "TX4"}.
     * Собери и выведи ТОЛЬКО те ID, которые встретились 2 и более раз (без повторов в ответе!)
     * (ожидаемый вывод: [TX1, TX2]).
     */
    public static void topFindUniqueDuplicates() {
        long start = System.nanoTime();

        List<String> txIds = List.of("TX1", "TX2", "TX1", "TX3", "TX2", "TX1", "TX4");
        Set<String> seen = new HashSet<>();
        Set<String> result = new HashSet<>();

        for (int i = 0; i < txIds.size(); i++) {
            String tx = txIds.get(i);

            if (!seen.add(tx)) {
                result.add(tx);
            }
        }

        System.out.println(result);

        long end = System.nanoTime();
        double finish = (end - start) / 1_000_000.0;

        System.out.println("Время выполнения " + finish);
    }

    /**
     * Топ-7 / Задача 3 (Сверка двух списков за O(n) без вложенных циклов).
     * Дан список всех активных пользователей: activeUsers = {"ivan", "anna", "oleg", "maria", "petr"}
     * и список заблокированных: bannedUsers = {"oleg", "petr", "ghost"}.
     * Выведи только тех пользователей из activeUsers, которые НЕ находятся в чёрном списке
     * (ожидаемый вывод: [ivan, anna, maria]).
     */
    public static void topFilterCleanUsers() {
        List<String> activeUsers = List.of("ivan", "anna", "oleg", "maria", "petr");
        List<String> bannedUsers = List.of("oleg", "petr", "ghost");

        Set<String> bannedUsersSet = new HashSet<>(bannedUsers);
        List<String> result = new ArrayList<>();

        for (int i = 0; i < activeUsers.size(); i++) {
            String active = activeUsers.get(i);

            if (!bannedUsersSet.contains(active)) {
                System.out.println(active);
                result.add(active);
            }
        }
        System.out.println(result);
    }

    /**
     * Топ-7 / Задача 3-bis (Поиск недостающих прав доступа за O(n)).
     * Дан список обязательных ролей: requiredRoles = {"ADMIN", "READ", "WRITE", "AUDIT", "EXPORT"}
     * и список ролей, которые реально выданы пользователю: actualRoles = {"READ", "EXPORT", "GUEST"}.
     * Найди и выведи, каких обязательных ролей НЕ ХВАТАЕТ пользователю
     * (ожидаемый вывод: [ADMIN, WRITE, AUDIT]).
     */
    public static void topFindMissingRoles() {
        List<String> requiredRoles = List.of("ADMIN", "READ", "WRITE", "AUDIT", "EXPORT");
        List<String> actualRoles = List.of("READ", "EXPORT", "GUEST");
        Set<String> actualRolesSet = new HashSet<>(actualRoles);
        List<String> result = new ArrayList<>();

        for (int i = 0; i < requiredRoles.size(); i++) {
            String required = requiredRoles.get(i);

            if (!actualRolesSet.contains(required)) {
                System.out.println(required);
                result.add(required);
            }
        }
        System.out.println(result);
    }

    /**
     * Топ-7 / Задача 3-ter (Поиск общих упавших тестов в двух прогонах за O(n)).
     * Дан список упавших тестов на стенде QA: qaFailed = {"testLogin", "testPay", "testCart", "testProfile"}
     * и список упавших тестов на стенде Stage: stageFailed = {"testSearch", "testPay", "testProfile", "testLogout"}.
     * Найди и выведи тесты, которые упали на ОБОИХ стендах (общие элементы)
     * (ожидаемый вывод: [testPay, testProfile]).
     */
    public static void topFindCommonFailedTests() {
        List<String> qaFailed = List.of("testLogin", "testPay", "testCart", "testProfile");
        List<String> stageFailed = List.of("testSearch", "testPay", "testProfile", "testLogout");
        Set<String> qaFailedSet = new HashSet<>(qaFailed);
        List<String> result = new ArrayList<>();

        for (int i = 0; i < stageFailed.size(); i++) {
            String stage = stageFailed.get(i);
            if (qaFailedSet.contains(stage)) {
                System.out.println(stage);
                result.add(stage);
            }
        }
        System.out.println(result);
    }

    /**
     * Топ-7 / Задача 4 (Удаление дубликатов с сохранением исходного порядка за O(n)).
     * Дан список пройденных шагов теста: steps = {"open", "login", "open", "search", "login", "pay", "search"}.
     * Очисти список от дубликатов, сохранив порядок первого появления шагов
     * (ожидаемый вывод: [open, login, search, pay]).
     */
    public static void topRemoveDuplicatesKeepOrder() {
        List<String> steps = List.of("open", "login", "open", "search", "login", "pay", "search");

        List<String> cleanShort = new ArrayList<>(new LinkedHashSet<>(steps)); // в одну строку

        Set<String> result = new LinkedHashSet<>();

        for (int i = 0; i < steps.size(); i++) {
            String step = steps.get(i);
            result.add(step);
        }

        System.out.println(result);
        System.out.println("В одну строку " + cleanShort);
    }

    /**
     * Топ-7 / Задача 5 (Группировка в списки Map<K, List<V>>, O(n)).
     * Дан список упавших тестов в формате "Сервис:НазваниеТеста":
     * failedTests = {"Auth:loginTest", "Pay:cardPayTest", "Auth:logoutTest", "Cart:addItemTest", "Pay:refundTest"}.
     * Сгруппируй названия тестов по имени сервиса в Map<String, List<String>> и выведи результат
     * (ожидаемый вывод: {Auth=[loginTest, logoutTest], Pay=[cardPayTest, refundTest], Cart=[addItemTest]}).
     */
    public static void topGroupTestsByService() {
        List<String> failedTests = List.of(
                "Auth:loginTest", "Pay:cardPayTest", "Auth:logoutTest", "Cart:addItemTest", "Pay:refundTest"
        );

        Map<String, List<String>> result = new HashMap<>();

        for (int i = 0; i < failedTests.size(); i++) {
            String[] part = failedTests.get(i).split(":");
            String name = part[0];
            String test = part[1];

            if (!result.containsKey(name)) {
                result.put(name, new ArrayList<>());
            }

            result.get(name).add(test);
        }

        System.out.println(result);
    }

    /**
     * Топ-7 / Задача 6 (Объекты BankAccount + вложенные списки + чёрный список за O(n)).
     * Даны счета клиентов (у каждого есть holder и список транзакций getTransactions())
     * и чёрный список подозрительных транзакций: suspiciousTx = {"TX_DARK", "TX_OFFSHORE", "TX_FRAUD"}.
     * Найди и выведи имена всех владельцев счетов (holder), у которых в истории есть ХОТЯ БЫ ОДНА
     * транзакция из чёрного списка (без повторов имён в ответе, ожидаемый вывод: [Ivan, Oleg]).
     */
    public static void topFindSuspiciousAccounts() {
        long start = System.nanoTime();

        List<BankAccount> accounts = List.of(
                new BankAccount("Ivan", "RUB", List.of("TX_101", "TX_OFFSHORE", "TX_FRAUD")),
                new BankAccount("Anna", "USD", List.of("TX_202", "TX_303")),
                new BankAccount("Oleg", "EUR", List.of("TX_404", "TX_DARK"))
        );
        List<String> suspiciousTx = List.of("TX_DARK", "TX_OFFSHORE", "TX_FRAUD");
        Set<String> suspiciousSet = new HashSet<>(suspiciousTx);
        Set<String> result = new LinkedHashSet<>();

        for (int i = 0; i < accounts.size(); i++) {
            BankAccount acc = accounts.get(i);
            List<String> transactionsList = acc.getTransactions();

            for (int j = 0; j < transactionsList.size(); j++) {

                if (suspiciousSet.contains(transactionsList.get(j))) {
                    result.add(acc.getHolder());
                    break;
                }
            }
        }

        System.out.println(result);
        long end = System.nanoTime();
        double finishTime = (end - start) / 1_000_000.0;
        System.out.println("Время в мс " + finishTime);
    }
}