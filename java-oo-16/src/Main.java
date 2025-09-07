
public class Main {
    public static void main(String[] args) {
        UserServiceImpl userService = new UserServiceImpl();
        userService.add("zhang san");
        userService.delete("zhang san");
    }
}