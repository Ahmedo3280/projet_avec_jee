package store;

import java.util.*;
import model.*;

public class DataStore {

    public static Map<String, User> users = new HashMap<>();
    public static List<Salle> salles = new ArrayList<>();
    public static List<Reservation> reservations = new ArrayList<>();

    static {
        // Admin par défaut
        users.put("admin", new User("admin", "admin", Role.ADMIN));
    }
}
