package HW1_324095124SaeedJbareen_213307812NawarMaraana;

import java.util.ArrayList;

class AttachmentException extends Exception {
    private static final long serialVersionUID = 1L;
    public AttachmentException(String message) {
        super(message);
    }
}

public class EmailMessage extends Message implements IDigital {
    private String subject;
    private ArrayList<File> attachments;

    public EmailMessage(String sender, String content, String subject, ArrayList<File> attachments) {
        super(sender, content);
        setSubject(subject);
        this.attachments = attachments != null ? attachments : new ArrayList<>();
    }

    public EmailMessage(String sender, String content, String subject) {
        this(sender, content, subject, new ArrayList<>());
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        if (subject == null || subject.isEmpty()) {
            throw new IllegalArgumentException("Subject cannot be empty.");
        }
        this.subject = subject;
    }

    public ArrayList<File> getAttachments() {
        return attachments;
    }

    public void setAttachments(ArrayList<File> attachments) {
        this.attachments = attachments != null ? attachments : new ArrayList<>();
    }

    public void addAttachment(File file) {
        attachments.add(file);
    }

    public void removeAttachment(File file) throws AttachmentException {
        if (!attachments.remove(file)) {
            throw new AttachmentException("Attachment not found.");
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", Subject: " + subject + ", Attachments: " + attachments;
    }

    @Override
    public String printCommunicationMethod() {
        return "Sent via Email Server";
    }

    @Override
    public String getMessageType() {
        return "EmailMessage";
    }

    @Override
    public String generatePreview() {
        return "[Email] Subject: " + subject + " | From: " + getSender();
    }
}
