package org.team.projectmanager.task;

import java.util.Set;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;
import org.team.projectmanager.common.vo.UserId;
import org.team.projectmanager.task.events.TaskCreatedEvent;

@Service
class TaskEmailSender {

    private final JavaMailSender mailSender;

    private static final String EMAIL = "noreply@example.com";
    private static final String SUBJECT = "A New Task Has Been Assigned to You";
    private static final String EMAIL_BODY = """
                                      Hello,
                                      
                                      A new task has been assigned to you.
                                      
                                      Task: %s
                                      
                                      Please review the task details and complete it within the expected timeline.
                                      If you have any questions or need clarification, please reach out to the appropriate team member.
                                      
                                      Thank you.
                                      """;

    TaskEmailSender(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @ApplicationModuleListener
    public void sendEmails(TaskCreatedEvent event){
        sendTaskEmail(event.taskTitle(),event.assignees());
    }

    void sendTaskEmail(String taskTitle, Set<UserId> users){
        users.forEach(user -> sendTaskEmail(taskTitle, user));
    }

    private void sendTaskEmail(String taskTitle, UserId userId){
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setFrom(EMAIL);
        simpleMailMessage.setTo(userId.value());
        simpleMailMessage.setSubject(SUBJECT);
        simpleMailMessage.setText(EMAIL_BODY.formatted(taskTitle));

        mailSender.send(simpleMailMessage);
    }
}
