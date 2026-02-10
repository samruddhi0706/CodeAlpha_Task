package com.example.chatbot;

public class ChatBot 
{
    private final IntentClassifier classifier;
    private final KnowledgeBase kb;

    public ChatBot(IntentClassifier classifier, KnowledgeBase kb) 
    {
        this.classifier = classifier;
        this.kb = kb;
    }

    public String respond(String userInput) 
    {
        String intent = classifier.classify(userInput);
        String answer = kb.answerForIntent(intent, userInput);

        // small behavior: if user greets then also offer help

        if ("greeting".equals(intent)) 
        {
            return answer + " (You can ask about 'hours' or 'services')";
        }
        
        return answer;
    }
}
