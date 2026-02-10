package com.example.chatbot;

import java.util.*;

public class KnowledgeBase 
{
    private final Map<String, String> answers = new HashMap<>();
    private final Map<String, List<String>> synonyms = new HashMap<>();

    public KnowledgeBase() 
    {
        // Populate with some FAQ-like Q->A
        answers.put("greeting", "Hello! I am Chatty — a simple Java chatbot. How can I help you today?");
        answers.put("goodbye", "Goodbye! Have a great day.");
        answers.put("thanks", "You're welcome! If you have more questions, ask away.");
        answers.put("hours", "We're open Monday to Friday, 9:00 AM to 6:00 PM.");
        answers.put("services", "I can answer FAQs, record notes, and demonstrate a basic NLP pipeline.");

        // synonyms / alternative phrasing that map to intents (optional)

        synonyms.put("working_hours", Arrays.asList("what time","when are you open","opening hours"));
    }


    public String answerForIntent(String intent, String userInput) 
    {
        // If exact answer known
        if (answers.containsKey(intent)) return answers.get(intent);

        // Small "slot" extraction example: if user asks about a topic present in the KB
        // e.g. "do you support X?"

        if (intent.equals("fallback")) 
        {
            // try to detect "do you" or "can you" + word to give dynamic reply

            if (userInput.toLowerCase().matches(".*\\b(can you|do you|could you)\\b.*")) 
            {
                return "I might. Tell me exactly what you want me to do (e.g., 'can you save a note?').";
            }

            return "Sorry, I didn't understand. Try rephrasing or ask about 'services' or 'hours'.";
        }

        return "I don't know the answer to that yet.";
        
    }


    // allow adding question->answer pairs at runtime (train)
    public void train(String intentOrKey, String answer) 
    {
        answers.put(intentOrKey, answer);
    }
}
