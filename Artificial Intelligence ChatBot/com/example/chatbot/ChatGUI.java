package com.example.chatbot;

import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;

/*
 * Minimal Swing GUI so you can chat in real-time.
*/

public class ChatGUI 
{
    private final ChatBot bot;

    public ChatGUI(ChatBot bot) 
    {
        this.bot = bot;
    }

    public void show() 
    {
        JFrame frame = new JFrame("Simple Java Chatbot");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);

        JTextArea chatArea = new JTextArea();
        chatArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(chatArea);

        JTextField inputField = new JTextField();
        JButton sendBtn = new JButton("Send");

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(inputField, BorderLayout.CENTER);
        bottom.add(sendBtn, BorderLayout.EAST);

        frame.getContentPane().add(scroll, BorderLayout.CENTER);
        frame.getContentPane().add(bottom, BorderLayout.SOUTH);

        // on send
        ActionListener doSend = e -> {
            String user = inputField.getText().trim();
            if (user.isEmpty()) return;
            chatArea.append("You: " + user + "\n");
            String resp = bot.respond(user);
            chatArea.append("Bot: " + resp + "\n\n");
            inputField.setText("");
            chatArea.setCaretPosition(chatArea.getDocument().getLength());
        };

        sendBtn.addActionListener(doSend);
        inputField.addActionListener(doSend);

        frame.setVisible(true);
    }
}
