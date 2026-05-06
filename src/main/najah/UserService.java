package main.najah;
public class UserService {
    public boolean isValidUser(String name) {
        return name != null && !name.isEmpty();
    }
}