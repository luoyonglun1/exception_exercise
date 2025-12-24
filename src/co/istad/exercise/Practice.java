package co.istad.exercise;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Practice {
    public static void main(String[] args) {
        Map<String, Object> map = new HashMap<>();
        map.put("data", "My data");
        map.put("status", true);
        map.put("message", "data is retrieved successfully");
        map.put("timestamp", true);



        if (valid(map)) {
            System.out.println(map);
        }
    }

    private static boolean valid(Map<String, Object> map) {
        if (map.size() != 4) {
            System.out.println("Data is no less than 4 and more than 4");
            return false;
        }
        if (!map.containsKey("data") || map.get("data") == null) {
            System.out.println("Please put data");
            return false;
        }
        if (!map.containsKey("status")
                || !(map.get("status") instanceof Boolean)
                || !(Boolean) map.get("status")) {
            System.out.println("Please put status");
            return false;
        }
        if (!map.containsKey("message")
                || map.get("message") == null
                || map.get("message").toString().isBlank()) {
            System.out.println("Please put message");
            return false;
        }
        if (!map.containsKey("timestamp") || map.get("timestamp") == null) {
            System.out.println("Please put timestamp");
            return false;
        }

        return true;
    }
}
