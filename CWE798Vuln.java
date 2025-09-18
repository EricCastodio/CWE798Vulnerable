import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class CWE798Vuln {
    
    private static final String SMTP_SERVER = "smtp.example.com";
    private static final String USERNAME = "admin@example.com";
    private static final String PASSWORD = "P@ssword123";
    
    public static void sendEmail(String recipient, String subject, String messageText) {
        
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_SERVER);
        props.put("mail.smtp.port", "587");
        
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(USERNAME, PASSWORD);
            }
        });
        
        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(USERNAME));
            message.setRecipients(Message.RecipientTYPE.TO, InternetAddress.parse(reipient));
            message.setSubject(subject);
            message.setText(messageText);
            Transport.send(message);
            System.out.println("Email sent successfully.");
        } catch (MessagingException e) {
            e.PrintStackTrace();
        }
    }
    
    public static void main(String[] args) {
        sendEmail("user@example.com", "Test Email", "This is a test email.");
    }
}