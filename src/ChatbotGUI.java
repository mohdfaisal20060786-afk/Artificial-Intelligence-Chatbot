import javax.swing.*;
import java.awt.*;

public class ChatbotGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    private ChatbotService chatbotService;

    public ChatbotGUI() {

        chatbotService = new ChatbotService();

        setTitle("Artificial Intelligence Chatbot");

        setSize(650, 550);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
            "AI CHATBOT",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));

        heading.setForeground(Color.WHITE);

        heading.setOpaque(true);

        heading.setBackground(new Color(35, 45, 65));

        heading.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        add(heading, BorderLayout.NORTH);

        // Chat area
        chatArea = new JTextArea();

        chatArea.setEditable(false);

        chatArea.setLineWrap(true);

        chatArea.setWrapStyleWord(true);

        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));

        chatArea.setMargin(new Insets(12, 12, 12, 12));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));

        bottomPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        inputField = new JTextField();

        inputField.setFont(new Font("Arial", Font.PLAIN, 15));

        sendButton = new JButton("Send");

        sendButton.setFont(new Font("Arial", Font.BOLD, 14));

        sendButton.setBackground(new Color(35, 45, 65));

        sendButton.setForeground(Color.WHITE);

        bottomPanel.add(inputField, BorderLayout.CENTER);

        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        // Button action
        sendButton.addActionListener(e -> sendMessage());

        // Enter key action
        inputField.addActionListener(e -> sendMessage());

        chatArea.append(
            "AI Chatbot: Hello! Welcome to AI Chatbot.\n"
            + "Ask me about Java, AI, NLP, MySQL or programming.\n\n"
        );

        setVisible(true);
    }

    private void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        chatArea.append("You: " + message + "\n");

        inputField.setText("");

        try {

            String response = chatbotService.getResponse(message);

            chatArea.append("AI Chatbot: " + response + "\n\n");

            chatbotService.saveChat(message, response);

        } catch (Exception e) {

            chatArea.append(
                "AI Chatbot: Database error. Please check MySQL connection.\n\n"
            );

            System.out.println("Error: " + e.getMessage());
        }

        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }
}