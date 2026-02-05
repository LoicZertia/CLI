package services;

import classes.User;
import storage.Csv;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class UserCsvStore {

    private Map<Integer, User> userMap = new HashMap<>();

    public void loadAll() {
        Path p = Paths.get("data/users.csv");
        List<String[]> rows = Csv.readRows(p, true);

        for (String[] row : rows) {
            int id = Integer.parseInt(row[0]);
            User user = new User(id, row[1], row[2], row[3]);
            userMap.put(id, user);
        }
    }

    public void saveUsers() {
        Path p = Paths.get("data/users.csv");

        String[] header = {"id", "firstName", "lastName", "email"};
        List<String[]> rows = new ArrayList<>();

        for (User u : userMap.values()) {
            String[] row = new String[] {
                String.valueOf(u.getId()),
                u.getFirstName(),
                u.getLastName(),
                u.getEmail(),
            };
            rows.add(row);
        }

        Csv.writeRows(p, header, rows);
    }

    public Map<Integer, User> getAll() {
        return userMap;
    }

    public Collection<User> getAllUsers() {
        return userMap.values();
    }
}
