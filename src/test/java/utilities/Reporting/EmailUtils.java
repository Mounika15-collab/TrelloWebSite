package utilities.Reporting;

import java.io.File;
import java.io.IOException;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class EmailUtils
{
    public static void sendEmailWithAttachment(String host, String port,
                                               final String userName, final String password,
                                               String toAddresses,
                                               String subject, String messageBody, String attachFiles)
            throws MessagingException, IOException {

        // SMTP properties
        Properties properties = new Properties();
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", port);
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true"); // TLS

        // Authenticator
        Authenticator auth = new Authenticator() {
            public PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(userName, password);
            }
        };

        // Create session
        Session session = Session.getInstance(properties, auth);

        // Create message
        Message msg = new MimeMessage(session);
        msg.setFrom(new InternetAddress(userName));

        // Add TO recipients (can be multiple, comma-separated)
        if (toAddresses != null && !toAddresses.isEmpty()) {
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toAddresses));
        }

        msg.setSubject(subject);

        // Body part
        MimeBodyPart bodyPart = new MimeBodyPart();
        bodyPart.setContent(messageBody, "text/html");

        // Attachment
        MimeBodyPart attachmentPart = new MimeBodyPart();
        File file = new File(attachFiles);
        if (!file.exists()) {
            throw new IOException("Attachment file not found: " + attachFiles);
        }
        attachmentPart.attachFile(file);

        // Combine body and attachment
        Multipart multipart = new MimeMultipart();
        multipart.addBodyPart(bodyPart);
        multipart.addBodyPart(attachmentPart);

        msg.setContent(multipart);

        // Send email
        Transport.send(msg);
        System.out.println("Email sent successfully to TO: " + toAddresses);
    }
}

