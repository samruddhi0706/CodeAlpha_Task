package com.example.chatbot;

public class Main 
{
    public static void main(String[] args) 
    {
        IntentClassifier classifier = new IntentClassifier();
        KnowledgeBase kb = new KnowledgeBase();
        ChatBot bot = new ChatBot(classifier, kb);


        // If user passed "nogui" argument, run console mode; otherwise open GUI.

        if (args.length > 0 && args[0].equalsIgnoreCase("nogui")) 
        {
            // simple console loop

            System.out.println("Console Chatbot (type 'exit' to quit)");

            java.util.Scanner sc = new java.util.Scanner(System.in);

            while (true) 
            {
                System.out.print("You: ");
                String line = sc.nextLine();

                if (line == null) break;

                line = line.trim();

                if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("quit")) break;

                String resp = bot.respond(line);
                System.out.println("Bot: " + resp);
            }

            System.out.println("Bye!");

            sc.close();
        } 
        else 
        {
            // start GUI
            javax.swing.SwingUtilities.invokeLater(() -> new ChatGUI(bot).show());
        }
    }
}
