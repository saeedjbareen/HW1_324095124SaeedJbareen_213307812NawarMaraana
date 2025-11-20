package HW1_324095124SaeedJbareen_213307812NawarMaraana;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Message> messages = new ArrayList<>();

        // הוספת לפחות 2 אובייקטים מכל סוג
        try {
            messages.add(new EmailMessage("Noa", "Project Submission", "Homework 1"));
            messages.add(new EmailMessage("Dana", "Meeting Notes", "Team Meeting"));

            messages.add(new BoardMessage("Alice", "Important update", BoardMessage.Priority.URGENT, "Announcements"));
            messages.add(new BoardMessage("Bob", "Schedule change", BoardMessage.Priority.REGULAR, "Updates"));

            messages.add(new SMSMessage("Eve", "Call me ASAP", "0501234567"));
            messages.add(new SMSMessage("Charlie", "Lunch at 1?", "0527654321"));
        } catch (Exception e) {
            System.out.println("Error creating initial messages: " + e.getMessage());
        }

        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Message Menu ---");
            System.out.println("1. Add a message");
            System.out.println("2. Delete a message");
            System.out.println("3. Print all messages");
            System.out.println("4. Count messages containing keywords");
            System.out.println("5. Print digital messages only");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("Choose type: 1-Email, 2-Board, 3-SMS");
                    int type = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Sender: ");
                    String sender = sc.nextLine();
                    System.out.print("Content: ");
                    String content = sc.nextLine();

                    try {
                        if (type == 1) {
                            System.out.print("Subject: ");
                            String subject = sc.nextLine();
                            messages.add(new EmailMessage(sender, content, subject));
                        } else if (type == 2) {
                            System.out.print("Board category: ");
                            String category = sc.nextLine();
                            messages.add(new BoardMessage(sender, content, BoardMessage.Priority.REGULAR, category));
                        } else if (type == 3) {
                            System.out.print("Recipient number: ");
                            String number = sc.nextLine();
                            messages.add(new SMSMessage(sender, content, number));
                        }
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("Enter index to delete (0 to " + (messages.size() - 1) + "):");
                    int idx = sc.nextInt();
                    sc.nextLine();
                    if (idx >= 0 && idx < messages.size()) {
                        messages.remove(idx);
                        System.out.println("Message deleted.");
                    } else {
                        System.out.println("Invalid index.");
                    }
                    break;

                case 3:
                    for (int i = 0; i < messages.size(); i++) {
                        System.out.println(i + ": " + messages.get(i));
                    }
                    break;

                case 4:
                    System.out.print("Enter keywords separated by space: ");
                    String[] words = sc.nextLine().split(" ");
                    int count = 0;
                    for (Message msg : messages) {
                        ArrayList<String> keywords = new ArrayList<>();
                        for (String w : words) keywords.add(w);
                        if (msg.find(keywords)) count++;
                    }
                    System.out.println("Messages containing keywords: " + count);
                    break;

                case 5:
                    for (Message msg : messages) {
                        if (msg instanceof IDigital) {
                            System.out.println(msg);
                        }
                    }
                    break;

                case 6:
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}
