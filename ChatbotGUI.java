import javax.swing.*;
import java.awt.*;

public class ChatbotGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private ChatbotEngine engine;

    public ChatbotGUI() {

        engine = new ChatbotEngine();

        setTitle("AI Chatbot - ML Version");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        inputField = new JTextField();
        add(inputField, BorderLayout.SOUTH);

        inputField.addActionListener(e -> {

            String userText = inputField.getText();
            chatArea.append("You: " + userText + "\n");

            String botReply = engine.getReply(userText);
            chatArea.append("Bot: " + botReply + "\n\n");

            inputField.setText("");
        });

        setVisible(true);

    }

    public static void main(String[] args) {
        new ChatbotGUI();
    }
}