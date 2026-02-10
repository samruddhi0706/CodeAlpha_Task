package com.example.chatbot;

import java.util.*;

public class IntentClassifier 
{
    private final Map<String, List<String>> intentKeywords = new HashMap<>();

    public IntentClassifier() 
    {
        // keywords for each intent (simple rule-based)
        intentKeywords.put("greeting", Arrays.asList("hello","hi","hey","good morning","good evening"));
        intentKeywords.put("goodbye", Arrays.asList("bye","goodbye","see you","see ya","take care"));
        intentKeywords.put("thanks", Arrays.asList("thanks","thank you","thx"));
        intentKeywords.put("hours", Arrays.asList("opening hours","when open","hours","open"));
        intentKeywords.put("services", Arrays.asList("services","offer","what do you do","capabilities"));
        intentKeywords.put("fallback", Arrays.asList()); // default fallback
    }

    /*
     * Very small NLP: lower-case, check presence of keywords and return most specific intent.
    */

    public String classify(String text) 
    {
        if (text == null || text.trim().isEmpty()) return "fallback";
        String t = text.toLowerCase();

        // exact/phrase match first (longer keywords given priority)
        List<Map.Entry<String,String>> matches = new ArrayList<>();

        for (Map.Entry<String, List<String>> e : intentKeywords.entrySet()) 
        {
            for (String kw : e.getValue()) 
            {
                if (t.contains(kw))
                {
                    matches.add(Map.entry(e.getKey(), kw));
                }
            }
        }

        if (!matches.isEmpty()) 
        {
            // prefer the longest matching keyword (more specific)

            matches.sort((a,b) -> Integer.compare(b.getValue().length(), a.getValue().length()));
            return matches.get(0).getKey();
        }

        // try simple token presence: split words and match any keywords tokens
        String[] tokens = t.split("\\W+");

        for (Map.Entry<String, List<String>> e : intentKeywords.entrySet()) 
        {
            for (String kw : e.getValue()) 
            {
                String[] kTokens = kw.split("\\W+");
                boolean allFound = true;
                for (String kt : kTokens) 
                {
                    if (!Arrays.asList(tokens).contains(kt)) 
                    {
                        allFound = false;
                        break;
                    }
                }
                
                if (allFound) return e.getKey();
            }
        }

        return "fallback";
    }
}
