package com.lapzone.lapzone.service;

import com.lapzone.lapzone.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import jakarta.mail.internet.MimeMessage;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender mailSender;

    @Value("${app.frontend-url:http://localhost:5173}")
    private String frontendUrl;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendVerificationEmail(User user, String token) {
        String verificationUrl = frontendUrl + "/app/verify-email?token=" + token;
        
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(user.getEmail());
        message.setSubject("Xác thực email - LapZone");
        message.setText("Xin chào " + user.getName() + ",\n\n" +
                "Vui lòng click vào link sau để xác thực email của bạn:\n" +
                verificationUrl + "\n\n" +
                "Link này sẽ hết hạn sau 24 giờ.\n\n" +
                "Trân trọng,\n" +
                "Đội ngũ LapZone");
        
        mailSender.send(message);
    }

    public void sendPasswordResetEmail(User user, String token) {
        String resetUrl = frontendUrl + "/app/reset-password?token=" + token;
        
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(user.getEmail());
        message.setSubject("Đặt lại mật khẩu - LapZone");
        message.setText("Xin chào " + user.getName() + ",\n\n" +
                "Bạn đã yêu cầu đặt lại mật khẩu. Vui lòng click vào link sau:\n" +
                resetUrl + "\n\n" +
                "Link này sẽ hết hạn sau 1 giờ.\n\n" +
                "Nếu bạn không yêu cầu đặt lại mật khẩu, vui lòng bỏ qua email này.\n\n" +
                "Trân trọng,\n" +
                "Đội ngũ LapZone");
        
        mailSender.send(message);
    }

    public void sendOrderConfirmationEmail(User user, String orderNumber) {
        try {
            String orderUrl = frontendUrl + "/app/profile?tab=orders";
            
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            
            helper.setFrom(fromEmail);
            helper.setTo(user.getEmail());
            helper.setSubject("✅ Xác nhận đơn hàng #" + orderNumber + " - LapZone");
            
            String htmlContent = buildOrderConfirmationEmail(user.getName(), orderNumber, orderUrl);
            helper.setText(htmlContent, true); // true = HTML content
            
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Error sending order confirmation email: " + e.getMessage());
            // Fallback to simple text email
            sendSimpleOrderConfirmationEmail(user, orderNumber);
        }
    }

    public void sendOrderStatusUpdateEmail(User user, String orderNumber, String statusText) {
        try {
            String orderUrl = frontendUrl + "/app/profile?tab=orders";
            
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            
            helper.setFrom(fromEmail);
            helper.setTo(user.getEmail());
            helper.setSubject("📦 Cập nhật đơn hàng #" + orderNumber + " - LapZone");
            
            String htmlContent = buildOrderStatusUpdateEmail(user.getName(), orderNumber, statusText, orderUrl);
            helper.setText(htmlContent, true); // true = HTML content
            
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Error sending order status update email: " + e.getMessage());
            // Fallback to simple text email
            sendSimpleOrderStatusUpdateEmail(user, orderNumber, statusText);
        }
    }

    private void sendSimpleOrderConfirmationEmail(User user, String orderNumber) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(user.getEmail());
        message.setSubject("Xác nhận đơn hàng #" + orderNumber + " - LapZone");
        message.setText("Xin chào " + user.getName() + ",\n\n" +
                "Cảm ơn bạn đã đặt hàng tại LapZone!\n\n" +
                "Mã đơn hàng: " + orderNumber + "\n\n" +
                "Chúng tôi sẽ xử lý đơn hàng của bạn trong thời gian sớm nhất.\n\n" +
                "Trân trọng,\nĐội ngũ LapZone");
        mailSender.send(message);
    }

    private void sendSimpleOrderStatusUpdateEmail(User user, String orderNumber, String statusText) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(user.getEmail());
        message.setSubject("Cập nhật đơn hàng #" + orderNumber + " - LapZone");
        message.setText("Xin chào " + user.getName() + ",\n\n" +
                "Đơn hàng #" + orderNumber + " của bạn đã được cập nhật trạng thái: " + statusText + "\n\n" +
                "Trân trọng,\nĐội ngũ LapZone");
        mailSender.send(message);
    }

    private String buildOrderConfirmationEmail(String userName, String orderNumber, String orderUrl) {
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <style>\n" +
                "        body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }\n" +
                "        .container { max-width: 600px; margin: 0 auto; padding: 20px; }\n" +
                "        .header { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0; }\n" +
                "        .content { background: #f9f9f9; padding: 30px; border-radius: 0 0 10px 10px; }\n" +
                "        .order-box { background: white; padding: 20px; border-radius: 8px; margin: 20px 0; border-left: 4px solid #667eea; }\n" +
                "        .button { display: inline-block; padding: 12px 30px; background: #667eea; color: white; text-decoration: none; border-radius: 5px; margin: 20px 0; }\n" +
                "        .footer { text-align: center; margin-top: 30px; color: #666; font-size: 12px; }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"container\">\n" +
                "        <div class=\"header\">\n" +
                "            <h1>🎉 Đặt hàng thành công!</h1>\n" +
                "        </div>\n" +
                "        <div class=\"content\">\n" +
                "            <p>Xin chào <strong>" + userName + "</strong>,</p>\n" +
                "            <p>Cảm ơn bạn đã đặt hàng tại <strong>LapZone</strong>!</p>\n" +
                "            <div class=\"order-box\">\n" +
                "                <h3>Thông tin đơn hàng</h3>\n" +
                "                <p><strong>Mã đơn hàng:</strong> " + orderNumber + "</p>\n" +
                "                <p>Chúng tôi sẽ xử lý đơn hàng của bạn trong thời gian sớm nhất.</p>\n" +
                "            </div>\n" +
                "            <a href=\"" + orderUrl + "\" class=\"button\">Xem chi tiết đơn hàng</a>\n" +
                "            <p>Nếu bạn có bất kỳ câu hỏi nào, vui lòng liên hệ với chúng tôi.</p>\n" +
                "        </div>\n" +
                "        <div class=\"footer\">\n" +
                "            <p>Trân trọng,<br>Đội ngũ LapZone</p>\n" +
                "        </div>\n" +
                "    </div>\n" +
                "</body>\n" +
                "</html>";
    }

    private String buildOrderStatusUpdateEmail(String userName, String orderNumber, String statusText, String orderUrl) {
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <style>\n" +
                "        body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }\n" +
                "        .container { max-width: 600px; margin: 0 auto; padding: 20px; }\n" +
                "        .header { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0; }\n" +
                "        .content { background: #f9f9f9; padding: 30px; border-radius: 0 0 10px 10px; }\n" +
                "        .status-box { background: white; padding: 20px; border-radius: 8px; margin: 20px 0; border-left: 4px solid #667eea; }\n" +
                "        .button { display: inline-block; padding: 12px 30px; background: #667eea; color: white; text-decoration: none; border-radius: 5px; margin: 20px 0; }\n" +
                "        .footer { text-align: center; margin-top: 30px; color: #666; font-size: 12px; }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"container\">\n" +
                "        <div class=\"header\">\n" +
                "            <h1>📦 Cập nhật đơn hàng</h1>\n" +
                "        </div>\n" +
                "        <div class=\"content\">\n" +
                "            <p>Xin chào <strong>" + userName + "</strong>,</p>\n" +
                "            <p>Đơn hàng của bạn đã được cập nhật trạng thái:</p>\n" +
                "            <div class=\"status-box\">\n" +
                "                <h3>Đơn hàng #" + orderNumber + "</h3>\n" +
                "                <p><strong>Trạng thái mới:</strong> " + statusText + "</p>\n" +
                "            </div>\n" +
                "            <a href=\"" + orderUrl + "\" class=\"button\">Xem chi tiết đơn hàng</a>\n" +
                "        </div>\n" +
                "        <div class=\"footer\">\n" +
                "            <p>Trân trọng,<br>Đội ngũ LapZone</p>\n" +
                "        </div>\n" +
                "    </div>\n" +
                "</body>\n" +
                "</html>";
    }

    public String generateToken() {
        return UUID.randomUUID().toString();
    }

    public void sendContactEmail(String name, String email, String phone, String subject, String message) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo("support@lapzone.vn"); // Admin email
            helper.setSubject("Liên hệ từ khách hàng: " + (subject != null && !subject.isEmpty() ? subject : "Thông tin chung"));
            helper.setReplyTo(email);

            String htmlContent = buildContactEmail(name, email, phone, subject, message);
            helper.setText(htmlContent, true);

            mailSender.send(mimeMessage);
        } catch (Exception e) {
            System.err.println("Error sending contact email: " + e.getMessage());
            // Fallback to simple text email
            sendSimpleContactEmail(name, email, phone, subject, message);
        }
    }

    public void sendSupportEmail(String name, String email, String type, String subject, String message) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo("support@lapzone.vn"); // Admin email
            helper.setSubject("Yêu cầu hỗ trợ [" + type + "]: " + subject);
            helper.setReplyTo(email);

            String htmlContent = buildSupportEmail(name, email, type, subject, message);
            helper.setText(htmlContent, true);

            mailSender.send(mimeMessage);
        } catch (Exception e) {
            System.err.println("Error sending support email: " + e.getMessage());
            // Fallback to simple text email
            sendSimpleSupportEmail(name, email, type, subject, message);
        }
    }

    private void sendSimpleContactEmail(String name, String email, String phone, String subject, String message) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom(fromEmail);
        mailMessage.setTo("support@lapzone.vn");
        mailMessage.setSubject("Liên hệ từ khách hàng: " + (subject != null && !subject.isEmpty() ? subject : "Thông tin chung"));
        mailMessage.setReplyTo(email);
        mailMessage.setText("Tên: " + name + "\n" +
                "Email: " + email + "\n" +
                "Số điện thoại: " + (phone != null ? phone : "Không có") + "\n" +
                "Chủ đề: " + (subject != null && !subject.isEmpty() ? subject : "Thông tin chung") + "\n\n" +
                "Tin nhắn:\n" + message);
        mailSender.send(mailMessage);
    }

    private void sendSimpleSupportEmail(String name, String email, String type, String subject, String message) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom(fromEmail);
        mailMessage.setTo("support@lapzone.vn");
        mailMessage.setSubject("Yêu cầu hỗ trợ [" + type + "]: " + subject);
        mailMessage.setReplyTo(email);
        mailMessage.setText("Tên: " + name + "\n" +
                "Email: " + email + "\n" +
                "Loại hỗ trợ: " + type + "\n" +
                "Tiêu đề: " + subject + "\n\n" +
                "Nội dung:\n" + message);
        mailSender.send(mailMessage);
    }

    private String buildContactEmail(String name, String email, String phone, String subject, String message) {
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <style>\n" +
                "        body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }\n" +
                "        .container { max-width: 600px; margin: 0 auto; padding: 20px; }\n" +
                "        .header { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0; }\n" +
                "        .content { background: #f9f9f9; padding: 30px; border-radius: 0 0 10px 10px; }\n" +
                "        .info-box { background: white; padding: 20px; border-radius: 8px; margin: 20px 0; border-left: 4px solid #667eea; }\n" +
                "        .message-box { background: white; padding: 20px; border-radius: 8px; margin: 20px 0; border-left: 4px solid #28a745; }\n" +
                "        .footer { text-align: center; margin-top: 30px; color: #666; font-size: 12px; }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"container\">\n" +
                "        <div class=\"header\">\n" +
                "            <h1>📧 Liên hệ từ khách hàng</h1>\n" +
                "        </div>\n" +
                "        <div class=\"content\">\n" +
                "            <div class=\"info-box\">\n" +
                "                <h3>Thông tin khách hàng</h3>\n" +
                "                <p><strong>Tên:</strong> " + name + "</p>\n" +
                "                <p><strong>Email:</strong> <a href=\"mailto:" + email + "\">" + email + "</a></p>\n" +
                (phone != null && !phone.isEmpty() ? "<p><strong>Số điện thoại:</strong> " + phone + "</p>\n" : "") +
                "                <p><strong>Chủ đề:</strong> " + (subject != null && !subject.isEmpty() ? subject : "Thông tin chung") + "</p>\n" +
                "            </div>\n" +
                "            <div class=\"message-box\">\n" +
                "                <h3>Tin nhắn</h3>\n" +
                "                <p>" + message.replace("\n", "<br>") + "</p>\n" +
                "            </div>\n" +
                "        </div>\n" +
                "        <div class=\"footer\">\n" +
                "            <p>Trân trọng,<br>Hệ thống LapZone</p>\n" +
                "        </div>\n" +
                "    </div>\n" +
                "</body>\n" +
                "</html>";
    }

    private String buildSupportEmail(String name, String email, String type, String subject, String message) {
        String typeText = switch (type) {
            case "technical" -> "Hỗ trợ kỹ thuật";
            case "warranty" -> "Bảo hành";
            case "shipping" -> "Giao hàng";
            case "payment" -> "Thanh toán";
            case "other" -> "Khác";
            default -> type;
        };

        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <style>\n" +
                "        body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }\n" +
                "        .container { max-width: 600px; margin: 0 auto; padding: 20px; }\n" +
                "        .header { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0; }\n" +
                "        .content { background: #f9f9f9; padding: 30px; border-radius: 0 0 10px 10px; }\n" +
                "        .info-box { background: white; padding: 20px; border-radius: 8px; margin: 20px 0; border-left: 4px solid #667eea; }\n" +
                "        .message-box { background: white; padding: 20px; border-radius: 8px; margin: 20px 0; border-left: 4px solid #ff6b6b; }\n" +
                "        .footer { text-align: center; margin-top: 30px; color: #666; font-size: 12px; }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"container\">\n" +
                "        <div class=\"header\">\n" +
                "            <h1>🆘 Yêu cầu hỗ trợ</h1>\n" +
                "        </div>\n" +
                "        <div class=\"content\">\n" +
                "            <div class=\"info-box\">\n" +
                "                <h3>Thông tin khách hàng</h3>\n" +
                "                <p><strong>Tên:</strong> " + name + "</p>\n" +
                "                <p><strong>Email:</strong> <a href=\"mailto:" + email + "\">" + email + "</a></p>\n" +
                "                <p><strong>Loại hỗ trợ:</strong> " + typeText + "</p>\n" +
                "                <p><strong>Tiêu đề:</strong> " + subject + "</p>\n" +
                "            </div>\n" +
                "            <div class=\"message-box\">\n" +
                "                <h3>Nội dung yêu cầu</h3>\n" +
                "                <p>" + message.replace("\n", "<br>") + "</p>\n" +
                "            </div>\n" +
                "        </div>\n" +
                "        <div class=\"footer\">\n" +
                "            <p>Trân trọng,<br>Hệ thống LapZone</p>\n" +
                "        </div>\n" +
                "    </div>\n" +
                "</body>\n" +
                "</html>";
    }
}

