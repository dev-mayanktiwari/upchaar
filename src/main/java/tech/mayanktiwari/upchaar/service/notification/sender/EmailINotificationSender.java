package tech.mayanktiwari.upchaar.service.notification.sender;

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
import org.springframework.stereotype.Service;
import tech.mayanktiwari.upchaar.service.notification.NotificationRequest;
import tech.mayanktiwari.upchaar.service.notification.template.TemplateService;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EmailINotificationSender implements INotificationSender {

  @Value("${MAIL_ENABLED}")
  Boolean mailEnabled;

  @Value("${FROM_EMAIL}")
  String fromEmail;

  @Value("${FROM_NAME}")
  String fromName;

  JavaMailSender mailSender;
  TemplateService templateService;

  @Override
  public void sendNotification(NotificationRequest request) {
    String emailBody = templateService.renderTemplate(
      request.getEvent().getTemplate(),
      request.getData()
    );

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
        emailBody
      );
      return;
    }
    MimeMessage message = mailSender.createMimeMessage();
    try {
      MimeMessageHelper helper = new MimeMessageHelper(message, true);
      helper.setFrom(fromEmail, fromName);
      helper.setTo(request.getRecipient());
      helper.setSubject(request.getEvent().getSubject());
      helper.setText(emailBody, true);

      mailSender.send(message);
    } catch (
      MailException | MessagingException | UnsupportedEncodingException e
    ) {
      log.error(
        "failed to send email notification for event ::: {}",
        request.getEvent(),
        e
      );
      throw failed.build(SEND_NOTIFICATION_EMAIL, e.getMessage());
    }
  }
}
