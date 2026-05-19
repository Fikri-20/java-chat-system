import java.util.ArrayList;

public class AdminUser extends User {

    public AdminUser(String name) {
        super(name);
    }

    public void broadcast(String content, ArrayList<User> allUsers, ArrayList<Message> messages) {
        for (User user : allUsers) {
            if (!user.equals(this)) {
                messages.add(new Message(this, user, content));
            }
        }
        System.out.println("[" + getName() + " broadcasted to " + allUsers.size() + " users]");
    }
}
