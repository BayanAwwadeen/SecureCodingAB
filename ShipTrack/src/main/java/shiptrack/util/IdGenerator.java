package shiptrack.util;

import java.util.Random;

public class IdGenerator {

    public static String generateUserId() {
        return "USR" + (1000 + new Random().nextInt(9000));
    }

    public static String generateShipmentId() {
        return "SHP" + (1000 + new Random().nextInt(9000));
    }
}
