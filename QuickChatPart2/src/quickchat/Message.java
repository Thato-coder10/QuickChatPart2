package quickchat;

/**
 * Author: Thato
 * Course: PROG5121
 * Description: Represents a chat message with recipient and length validation.
 */
public class Message {
    private String recipient;
    private String text;

    public Message(String recipient, String text) {
        // Validate recipient format: must be +27 followed by 9 digits
        if (!recipient.matches("\\+27\\d{9}")) {
            throw new IllegalArgumentException("Cell phone number is incorrectly formatted. Please use +27 followed by 9 digits.");
        }
        // Validate message length: must not exceed 250 characters
        if (text.length() > 250) {
            throw new IllegalArgumentException("Message exceeds 250 characters.");
        }
        this.recipient = recipient;
        this.text = text;
    }

    public String getMessage() {
        // Return the message text
        return text;
    }

    @Override
    public String toString() {
        // Return formatted string with recipient and message
        return "To: " + recipient + " | Message: " + text;
    }
}
