import java.sql.*;

public class ChatbotService {

    public String getResponse(String userMessage) throws SQLException {

        String sql = "SELECT question, answer, keywords FROM faqs WHERE active = TRUE";

        String bestAnswer = null;
        double bestScore = 0;

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                String question = rs.getString("question");
                String answer = rs.getString("answer");
                String keywords = rs.getString("keywords");

                double score = NLPProcessor.calculateScore(
                    userMessage,
                    question,
                    keywords
                );

                if (score > bestScore) {
                    bestScore = score;
                    bestAnswer = answer;
                }
            }
        }

        if (bestAnswer != null && bestScore >= 0.35) {
            return bestAnswer;
        }

        return "Sorry, I could not understand your question. "
             + "Please try asking about Java, AI, NLP, MySQL or programming.";
    }

    // Save conversation in MySQL
    public void saveChat(String userMessage, String botResponse)
            throws SQLException {

        String sql = "INSERT INTO chat_history "
                   + "(user_message, bot_response) VALUES (?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, userMessage);
            ps.setString(2, botResponse);

            ps.executeUpdate();
        }
    }
}