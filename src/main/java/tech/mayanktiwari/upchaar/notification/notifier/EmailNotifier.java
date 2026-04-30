package tech.mayanktiwari.upchaar.notification.notifier;

import static tech.mayanktiwari.upchaar.common.constants.GeneralConstants.SEND_NOTIFICATION_EMAIL;
import static tech.mayanktiwari.upchaar.common.exception.Error.failed;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import java.io.UnsupportedEncodingException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import tech.mayanktiwari.upchaar.notification.NotificationChannel;
import tech.mayanktiwari.upchaar.notification.NotificationRequest;
import tech.mayanktiwari.upchaar.notification.template.TemplateService;

@Slf4j
@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EmailNotifier extends AbstractNotifier {

    @Value("${mail.isEnabled}")
    Boolean mailEnabled;

    @Value("${mail.fromEmail}")
    String fromEmail;

    @Value("${mail.fromName}")
    String fromName;

    JavaMailSender mailSender;
    TemplateService templateService;

    @Override
    protected String format(NotificationRequest request) {
        return templateService.renderTemplate(request.getEvent().getTemplate(), request.getData());
    }

    @Override
    protected void dispatch(NotificationRequest request, String body) {
        if (!mailEnabled) {
            log.info(
                """
                ╔══════════════════════════════════════╗
                ║           EMAIL (console mode)       ║
                ╠══════════════════════════════════════╣
                ║ to:      {}                          ║
                ║ subject: {}                          ║
                ║ body:    {}                          ║
                ╚══════════════════════════════════════╝
                """,
                request.getRecipient(),
                request.getEvent().getSubject(),
                body
            );
            return;
        }
        MimeMessage message = mailSender.createMimeMessage();
        try {
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setFrom(fromEmail, fromName);
            helper.setTo(request.getRecipient());
            helper.setSubject(request.getEvent().getSubject());
            helper.setText(body, true);

            mailSender.send(message);
        } catch (MailException | MessagingException | UnsupportedEncodingException e) {
            log.error("failed to send email notification for event ::: {}", request.getEvent(), e);
            throw failed.build(SEND_NOTIFICATION_EMAIL, e.getMessage());
        }
    }
}
