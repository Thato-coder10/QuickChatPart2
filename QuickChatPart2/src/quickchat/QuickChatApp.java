package quickchat;

/**
 * Author: Thato
 * Course: PROG5121
 * Description: Main application demonstrating login and message functionality.
 */
public class QuickChatApp {

    public static void main(String[] args) {
        // Create Login object and test validation methods
        Login login = new Login();
        System.out.println("Username valid? " + login.checkUserName("user_1"));
        System.out.println("Password valid? " + login.checkPasswordComplexity("Pass@123"));
        System.out.println("Phone valid? " + login.checkCellPhoneNumber("+27835698712"));

        // Create Message object and display it
        Message msg = new Message("+27835698712", "Hello Thato!");
        System.out.println(msg);
    }
}
