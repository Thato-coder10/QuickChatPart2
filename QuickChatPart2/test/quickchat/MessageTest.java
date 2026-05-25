package quickchat;

import org.junit.Test;
import static org.junit.Assert.*;

public class MessageTest {

    @Test
    public void testValidMessage() {
        Message msg = new Message("+27835698712", "Hello Thato!");
        assertTrue(msg.toString().contains("Hello Thato!"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMessageTooLong() {
        String longText = new String(new char[251]).replace("\0", "a");
        new Message("+27835698712", longText);
    }

    @Test
    public void testValidRecipient() {
        Message msg = new Message("+27835698712", "Test");
        assertTrue(msg.toString().contains("+27835698712"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidRecipient() {
        new Message("08356987", "Test");
    }
}
