package livecoding.tasks;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMapTasks {

    public static void main(String[] args) {
        printDuplicateStatusCodes();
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
}