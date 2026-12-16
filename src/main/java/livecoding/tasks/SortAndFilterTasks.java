package livecoding.tasks;

import livecoding.model.BankAccount;

import java.util.*;
import java.util.stream.Collectors;

public class SortAndFilterTasks {

    public static void main(String[] args) {
        sortStringAlphabetically();
        sortStringManuallyBubble();
        checkDirtyPalindrome();
        sortIntArrayDescending();
        filterErrorCodesArray();
        safeSortAndFilterImmutableList();
        sortBankAccountsByHolder();
        filterValidHeadersArray();
        sortServicesByLength();
        filterAndSortLatenciesDesc();
        filterAndSortLatenciesDescByFor();
        filterAndSortRubAccounts();
        uniqueSortedTags();
        uniqueSortedTagsWithNull();
        filterErrorCodesToSortedList();
        drillBubbleSortStrings();
        groupAnagrams();
        findTopTwoEndpoints();
    }

    /**
     * (Сортировка строки по алфавиту через Arrays.sort, O(n log n)).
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
     * (Сортировка строки по алфавиту ВРУЧНУЮ без Arrays.sort, O(n^2)).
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
     * (Фильтрация «грязной» строки + проверка палиндрома, O(n)).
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

    /**
     * (Сортировка массива примитивов int[] по УБЫВАНИЮ, O(n log n)).
     * Дан массив времени ответа (мс): responseTimes = {120, 45, 890, 310, 50}.
     * Отсортируй его по убыванию (подсказка: Arrays.sort(responseTimes) по возрастанию +
     * твой родной Two Pointers для разворота на месте!)
     * (ожидаемый вывод: [890, 310, 120, 50, 45]).
     */
    public static void sortIntArrayDescending() {
        int[] responseTimes = {120, 45, 890, 310, 50};

        Arrays.sort(responseTimes);
        System.out.println(Arrays.toString(responseTimes));

        int left = 0;
        int right = responseTimes.length - 1;

        while (left < right) {
            int temp = responseTimes[left];
            responseTimes[left] = responseTimes[right];
            responseTimes[right] = temp;

            left++;
            right--;
        }
        System.out.println(Arrays.toString(responseTimes));
    }

    /**
     * (Фильтрация массива int[] в новый массив точной длины, O(n)).
     * Дан массив HTTP-статусов: statusCodes = {200, 404, 201, 500, 302, 502, 204}.
     * Отфильтруй только коды ошибок (>= 400) и выведи новый массив int[] без лишних нулей в конце
     * (ожидаемый вывод: [404, 500, 502]).
     */
    public static void filterErrorCodesArray() {
        int[] statusCodes = {200, 404, 201, 500, 302, 502, 204};
        int count = 0;

        for (int i = 0; i < statusCodes.length; i++) {
            int code = statusCodes[i];

            if (code >= 400) {
                count++;
            }
        }

        int[] errors = new int[count];
        int idx = 0;

        for (int i = 0; i < statusCodes.length; i++) {
            if (statusCodes[i] >= 400) {
                errors[idx] = statusCodes[i];
                idx = idx + 1;
            }
        }
        System.out.println(Arrays.toString(errors));
    }

    /**
     * (Безопасная сортировка и фильтрация неизменяемого List.of, O(n log n)).
     * Дан неизменяемый список тегов: rawTags = List.of("smoke", "flaky", "regression", "broken", "api").
     * 1) Скопируй в изменяемый ArrayList (иначе словишь UnsupportedOperationException!);
     * 2) Удали теги "flaky" и "broken" безопасным методом removeIf(...);
     * 3) Отсортируй оставшиеся теги по алфавиту (Collections.sort или list.sort) и выведи
     * (ожидаемый вывод: [api, regression, smoke]).
     */
    public static void safeSortAndFilterImmutableList() {
        List<String> rawTags = List.of("smoke", "flaky", "regression", "broken", "api");

        List<String> copyRawTags = new ArrayList<>(rawTags);
        copyRawTags.removeIf(tag -> tag.equals("flaky") || tag.equals("broken"));
        Collections.sort(copyRawTags);
        System.out.println(copyRawTags);
    }

    /**
     * (Сортировка объектов List<BankAccount> по полю holder, O(n log n)).
     * Дан неизменяемый список счетов с владельцами "Oleg", "Anna", "Ivan".
     * Отсортируй счета по алфавиту имени владельца (Comparator.comparing(BankAccount::getHolder))
     * и выведи имена владельцев в отсортированном порядке
     * (ожидаемый вывод: [Anna, Ivan, Oleg]).
     */
    public static void sortBankAccountsByHolder() {
        List<BankAccount> accounts = List.of(
                new BankAccount("Oleg", "EUR", List.of("TX_404")),
                new BankAccount("Anna", "USD", List.of("TX_202")),
                new BankAccount("Ivan", "RUB", List.of("TX_101"))
        );

        List<String> result = accounts.stream()
                .sorted(Comparator.comparing(BankAccount::getHolder))
                .map(BankAccount::getHolder)
                .collect(Collectors.toList());

        System.out.println(result);
    }

    /**
     * (Фильтрация массива String[] от null и пустых строк в новый массив точной длины, O(n)).
     * Дан массив заголовков из ответа API: rawHeaders = {"Bearer token", null, "  ", "application/json", "", "gzip"}.
     * Оставь только непустые строки (header != null && !header.isBlank()) и выведи новый String[] без null в хвосте
     * (ожидаемый вывод: [Bearer token, application/json, gzip]).
     */
    public static void filterValidHeadersArray() {
        String[] rawHeaders = {"Bearer token", null, "  ", "application/json", "", "gzip"};
        int count = 0;

        for (int i = 0; i < rawHeaders.length; i++) {
            String header = rawHeaders[i];
            if (header != null && !header.isBlank()) {
                count++;
            }
        }

        String[] result = new String[count];
        int ind = 0;

        for (int i = 0; i < rawHeaders.length; i++) {
            String header = rawHeaders[i];
            if (header != null && !header.isBlank()) {
                result[ind] = header;
                ind++;
            }
        }
        System.out.println(Arrays.toString(result));
    }

    /**
     * (Сортировка массива String[] по длине строки, O(n log n)).
     * Дан массив сервисов: services = {"notification", "api", "gateway", "db", "billing"}.
     * Отсортируй его от самой короткой строки к самой длинной (Comparator.comparingInt(String::length))
     * (ожидаемый вывод: [db, api, gateway, billing, notification]).
     */
    public static void sortServicesByLength() {
        String[] services = {"notification", "api", "gateway", "db", "billing"};

        List<String> result = Arrays.stream(services)
                .sorted(Comparator.comparingInt(String::length))
                .collect(Collectors.toList());

        System.out.println("Через стримы: " + result);

        Arrays.sort(services, Comparator.comparingInt(String::length));
        System.out.println("Быстрый вариант решения: " + Arrays.toString(services));
    }

    /**
     * (Фильтрация и сортировка List<Integer> по убыванию, O(n log n)).
     * Дан неизменяемый список задержек (мс): latencies = List.of(45, 320, 12, 890, 150, 500, 95).
     * Оставь только задержки >= 100 и отсортируй их от большей к меньшей
     * (ожидаемый вывод: [890, 500, 320, 150]).
     */
    public static void filterAndSortLatenciesDesc() {
        List<Integer> latencies = List.of(45, 320, 12, 890, 150, 500, 95);

        List<Integer> result = latencies.stream()
                .filter(el -> el >= 100)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(result);
    }

    public static void filterAndSortLatenciesDescByFor() {
        List<Integer> latencies = List.of(45, 320, 12, 890, 150, 500, 95);
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < latencies.size(); i++) {
            int time = latencies.get(i);

            if (time >= 100) {
                result.add(time);
            }
        }

        result.sort(Comparator.reverseOrder());
        System.out.println(result);
    }

    /**
     * (Фильтрация List<BankAccount> по валюте + сортировка по числу транзакций, O(n log n)).
     * Оставь только счета в валюте "RUB", отсортируй их по возрастанию количества транзакций
     * (account.getTransactions().size()) и выведи имена владельцев
     * (ожидаемый вывод: [Petr, Ivan]).
     */
    public static void filterAndSortRubAccounts() {
        List<BankAccount> accounts = List.of(
                new BankAccount("Ivan", "RUB", List.of("TX_1", "TX_2", "TX_3")),
                new BankAccount("Anna", "USD", List.of("TX_4")),
                new BankAccount("Petr", "RUB", List.of("TX_5")),
                new BankAccount("Oleg", "EUR", List.of("TX_6", "TX_7"))
        );

        List<String> result = accounts.stream()
                .filter(account -> "RUB".equals(account.getCurrency()))
                .sorted(Comparator.comparingInt(account -> account.getTransactions().size()))
                .map(BankAccount::getHolder)
                .collect(Collectors.toList());

        System.out.println(result);
    }

    /**
     * (Удаление дубликатов из List<String> + сортировка по алфавиту, O(n log n)).
     * Дан неизменяемый список тегов: rawTags = List.of("zebra", "api", "smoke", "api", "zebra", "auth").
     * Убери дубликаты и выведи уникальные теги строго по алфавиту
     * (ожидаемый вывод: [api, auth, smoke, zebra]).
     */
    public static void uniqueSortedTags() {
        List<String> rawTags = List.of("zebra", "api", "smoke", "api", "zebra", "auth");
        Set<String> unique = new TreeSet<>(rawTags);

        System.out.println(unique);
    }

    public static void uniqueSortedTagsWithNull() {
        List<String> rawTags = Arrays.asList("zebra", "api", "smoke", "api", null, "zebra", "auth");

        List<String> unique = rawTags.stream()
                .filter(Objects::nonNull)
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(unique);
    }

    /**
     * (Смена типа: int[] -> отфильтрованный и отсортированный List<Integer>, O(n log n)).
     * Дан массив примитивов: codes = {502, 200, 404, 500, 201, 400, 302}.
     * Оставь только коды >= 400 и выведи их в виде List<Integer>, отсортированного по возрастанию
     * (ожидаемый вывод: [400, 404, 500, 502]).
     */
    public static void filterErrorCodesToSortedList() {
        int[] codes = {502, 200, 404, 500, 201, 400, 302};

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < codes.length; i++) {
            int code = codes[i];

            if (code >= 400) {
                result.add(code);
            }
        }

        result.sort(Comparator.naturalOrder());
        System.out.println(result);
    }

    /**
     * Доп. разогрев (Bubble Sort с оптимизацией swapped на массиве String[], O(n^2) / O(n)).
     * Дан массив модулей: modules = {"payments", "auth", "search", "cart", "billing"}.
     * Отсортируй его по алфавиту вручную пузырьком с ранним выходом swapped
     * (ожидаемый вывод: [auth, billing, cart, payments, search]).
     */
    public static void drillBubbleSortStrings() {
        String[] modules = {"payments", "auth", "search", "cart", "billing"};

        // Якорь: строки сравниваются не через >, а через modules[j].compareTo(modules[j + 1]) > 0

        for (int i = 0; i < modules.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < modules.length - 1 - i; j++) {

                if (modules[j].compareTo(modules[j + 1]) > 0) {
                    String temp = modules[j];
                    modules[j] = modules[j + 1];
                    modules[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        System.out.println(Arrays.toString(modules));
    }

    /**
     * Задача Middle+ (Группировка анаграмм в списки, O(n * k log k), где k — длина слова).
     * Дан массив слов: words = {"eat", "tea", "tan", "ate", "nat", "bat"}.
     * Сгруппируй слова-анаграммы в Map<String, List<String>> так, чтобы ключом выступала
     * отсортированная по алфавиту строка, и выведи результат
     * (ожидаемый вывод: {aet=[eat, tea, ate], abt=[bat], ant=[tan, nat]}).
     */
    public static void groupAnagrams() {
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};

        // Якорь: для каждого слова делаешь toCharArray() -> Arrays.sort() -> new String() (это ключ),
        // затем в Map<String, List<String>> grouped кладёшь исходное слово (не отсортированный ключ!)

        Map<String, List<String>> grouped = new HashMap<>();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            char[] simbol = word.toCharArray();
            Arrays.sort(simbol);
            String key = new String(simbol);

            if (!grouped.containsKey(key)) {
                grouped.put(key, new ArrayList<>());
            }

            grouped.get(key).add(word);
        }
        System.out.println(grouped);
    }

    /**
     * (Частотный словарь + топ-2 самых частых эндпоинта, O(n + k log k)).
     * Дан массив вызовов API:
     * endpoints = {"/login", "/orders", "/login", "/pay", "/orders", "/login", "/profile", "/orders", "/pay"}.
     * Посчитай частоту каждого эндпоинта в Map<String, Integer> и выведи топ-2 самых частых
     * по убыванию частоты (ожидаемый вывод: [/login=3, /orders=3]).
     */
    public static void findTopTwoEndpoints() {
        String[] endpoints = {
                "/login", "/orders", "/login", "/pay", "/orders", "/login", "/profile", "/orders", "/pay"
        };

        Map<String, Integer> counts = new HashMap<>();

        for (int i = 0; i < endpoints.length; i++) {
            String endpoint = endpoints[i];
            int count = counts.getOrDefault(endpoint, 0) + 1;

            counts.put(endpoint, count);
        }
        System.out.println(counts);

        // 1. Перекладываем пары из мапы в обычный список
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(counts.entrySet());

        // 2. Сортируем по убыванию значения (b раньше a -> от большего к меньшему)
        entries.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        // 3. Печатаем первые 2 элемента (с защитой, если ключей меньше двух)
        for (int i = 0; i < Math.min(2, entries.size()); i++) {
            System.out.println(entries.get(i));
        }
    }
}