package smellyshop.user;

import java.util.*;

public class UserManager {

    private List<String> users = new ArrayList<>();
    private List<String> pass = new ArrayList<>();

    public void add(String u, String p) {
        users.add(u);
        pass.add(p);
    }

    public boolean validate(String u, String p) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).equals(u) && pass.get(i).equals(p)) {
                return true;
            }
        }
        return false;
    }
}
