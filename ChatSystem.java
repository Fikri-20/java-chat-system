import java.util.ArrayList;

public class ChatSystem {
    private ArrayList<User> users;
    private ArrayList<Message> messages;

    public ChatSystem() {
        this.users = new ArrayList<>();
        this.messages = new ArrayList<>();
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("User \"" + user.getName() + "\" created.");
    }

    public User findUser(String name) {
        for (User user : users) {
            if (user.getName().equalsIgnoreCase(name)) {
                return user;
            }
        }
        return null;
    }

    public boolean userExists(String name) {
        return findUser(name) != null;
    }

    public void sendMessage(String senderName, String receiverName, String content) {
        User sender = findUser(senderName);
        User receiver = findUser(receiverName);

        if (sender == null) {
            System.out.println("Sender \"" + senderName + "\" not found.");
            return;
        }
        if (receiver == null) {
            System.out.println("Receiver \"" + receiverName + "\" not found.");
            return;
        }

        messages.add(new Message(sender, receiver, content));
        System.out.println("Message sent from " + senderName + " to " + receiverName + ".");
    }

    public void viewMessages(String userName) {
        User user = findUser(userName);
        if (user == null) {
            System.out.println("User \"" + userName + "\" not found.");
            return;
        }

        System.out.println(userName + " received:");
        boolean found = false;
        for (Message msg : messages) {
            if (msg.getReceiver().equals(user)) {
                System.out.println("  " + msg);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  (no messages)");
        }
    }

    public void deleteMessage(int index) {
        if (index < 0 || index >= messages.size()) {
            System.out.println("Invalid message index.");
            return;
        }
        Message removed = messages.remove(index);
        System.out.println("Deleted message from " + removed.getSender().getName() + " to " + removed.getReceiver().getName() + ".");
    }

    public void listMessages() {
        if (messages.isEmpty()) {
            System.out.println("No messages in the system.");
            return;
        }
        System.out.println("All messages:");
        for (int i = 0; i < messages.size(); i++) {
            Message msg = messages.get(i);
            System.out.println("  [" + i + "] " + msg.getSender().getName() + " → " + msg.getReceiver().getName() + ": " + msg.getContent());
        }
    }

    public void broadcast(String senderName, String content) {
        User sender = findUser(senderName);
        if (sender == null) {
            System.out.println("User \"" + senderName + "\" not found.");
            return;
        }
        if (sender instanceof AdminUser) {
            ((AdminUser) sender).broadcast(content, users, messages);
        } else {
            System.out.println("Only Admin users can broadcast.");
        }
    }

    public ArrayList<User> getUsers() {
        return users;
    }
}
