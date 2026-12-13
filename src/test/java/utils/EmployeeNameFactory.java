
package utils;

import java.util.UUID;

public class EmployeeNameFactory {

    public static String generateFirstName() {
        return "First" + UUID.randomUUID()
                .toString()
                .substring(0, 6);
    }

    public static String generateLastName() {
        return "Last" + UUID.randomUUID()
                .toString()
                .substring(0, 6);
    }

    public static String generateEmployeeId() {
        return UUID.randomUUID()
                .toString()
                .substring(0, 8);
    }
}

