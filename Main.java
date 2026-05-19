import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ChatSystem chatSystem = new ChatSystem();
        boolean running = true;

        while (running) {
            System.out.println("\n===== Chat System =====");
            System.out.println("1. Create User");
            System.out.println("2. Send Message");
            System.out.println("3. View Messages");
            System.out.println("4. Delete Message");
            System.out.println("5. Broadcast (Admin only)");
            System.out.println("6. List All Users");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter user name: ");
                    String name = scanner.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                        break;
                    }
                    if (chatSystem.userExists(name)) {
                        System.out.println("User already exists.");
                        break;
                    }
                    System.out.print("Is this an Admin user? (yes/no): ");
                    String isAdmin = scanner.nextLine().trim();
                    if (isAdmin.equalsIgnoreCase("yes")) {
                        chatSystem.addUser(new AdminUser(name));
                    } else {
                        chatSystem.addUser(new User(name));
                    }
                    break;

                case "2":
                    if (chatSystem.getUsers().isEmpty()) {
                        System.out.println("No users yet. Create a user first.");
                        break;
                    }
                    System.out.print("Enter sender name: ");
                    String sender = scanner.nextLine().trim();
                    System.out.print("Enter receiver name: ");
                    String receiver = scanner.nextLine().trim();
                    System.out.print("Enter message: ");
                    String content = scanner.nextLine().trim();
                    chatSystem.sendMessage(sender, receiver, content);
                    break;

                case "3":
                    System.out.print("Enter user name: ");
                    String viewUser = scanner.nextLine().trim();
                    chatSystem.viewMessages(viewUser);
                    break;

                case "4":
                    chatSystem.listMessages();
                    System.out.print("Enter message index to delete: ");
                    try {
                        int index = Integer.parseInt(scanner.nextLine().trim());
                        chatSystem.deleteMessage(index);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    }
                    break;

                case "5":
                    System.out.print("Enter admin name: ");
                    String adminName = scanner.nextLine().trim();
                    System.out.print("Enter broadcast message: ");
                    String broadcastContent = scanner.nextLine().trim();
                    chatSystem.broadcast(adminName, broadcastContent);
                    break;

                case "6":
                    if (chatSystem.getUsers().isEmpty()) {
                        System.out.println("No users yet.");
                    } else {
                        System.out.println("All users:");
                        for (User u : chatSystem.getUsers()) {
                            String type = (u instanceof AdminUser) ? " [Admin]" : "";
                            System.out.println("  - " + u.getName() + type);
                        }
                    }
                    break;

                case "7":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}
