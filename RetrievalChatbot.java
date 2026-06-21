import java.util.HashMap;
import java.util.Scanner;

public class RetrievalChatbot {

    public static void main(String[] args) {

        HashMap<String, String> knowledgeBase = new HashMap<>();

        knowledgeBase.put("hello", "Hi! How can I help you?");
        knowledgeBase.put("what is java", "Java is a popular programming language.");
        knowledgeBase.put("what is ai", "Artificial Intelligence enables machines to mimic human intelligence.");
        knowledgeBase.put("what is machine learning", "Machine Learning is a subset of AI.");
        knowledgeBase.put("bye", "Goodbye! Have a nice day.");

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Retrieval Chatbot ===");
        System.out.println("Type your question (type 'bye' to exit)");

        while (true) {
            System.out.print("You: ");
            String query = sc.nextLine().toLowerCase();

            if (knowledgeBase.containsKey(query)) {
                System.out.println("Bot: " + knowledgeBase.get(query));
            } else {
                System.out.println("Bot: Sorry, I don't have information about that.");
            }

            if (query.equals("bye")) {
                break;
            }
        }

        sc.close();
    }
}