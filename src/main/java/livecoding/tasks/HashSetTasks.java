package livecoding.tasks;

import java.util.*;

public class HashSetTasks {

    public static void main(String[] args) {
        removeDuplicateEventsPreservingOrder();
    }

    /**
     * (HashSet + сохранение порядка).
     * Дан поток событий от фронтенда: events.
     * Собери и выведи список уникальных событий с СОХРАНЕНИЕМ ИСХОДНОГО ПОРЯДКА
     * (ожидаемый вывод: [CLICK, SCROLL, SUBMIT, LOGOUT]).
     */
    public static void removeDuplicateEventsPreservingOrder() {
        List<String> events = List.of("CLICK", "SCROLL", "CLICK", "SUBMIT", "SCROLL", "LOGOUT");
        List<String> uniqueEvents = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        Set<String> uniqueEventsShortVariant = new LinkedHashSet<>(events); // коротко

        for (int i = 0; i < events.size(); i++) {
            String event = events.get(i);
            if (seen.add(event)) {
                uniqueEvents.add(event);
            }
        }
        System.out.println(uniqueEvents);
        System.out.println(uniqueEventsShortVariant);
    }
}