import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

public class GmailSMTPTest {

    public static void main(String[] args) {
        // 1️⃣ Gmail credentials
        final String username = "taxbridge3.0@gmail.com"; // your Gmail address
        final String appPassword = "ocgapnrvvjfbapny"; // app password (no spaces)

        // 2️⃣ Recipient
        final String toEmail = "ahmad.n.rauf@gmail.com"; // test recipient

        // 3️⃣ SMTP properties
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // 4️⃣ Create session
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, appPassword);
            }
        });

        try {
            // 5️⃣ Create message
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject("SMTP Test from TaxBridge (Jakarta Mail)");
            message.setText("This is a test email sent using Jakarta Mail and Gmail App Password.");

            // 6️⃣ Send email
            Transport.send(message);

            System.out.println("✅ Test email sent successfully!");

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}