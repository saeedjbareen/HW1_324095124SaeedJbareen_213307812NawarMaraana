package HW1_324095124SaeedJbareen_213307812NawarMaraana;

import java.time.LocalDate;
import java.util.ArrayList;

public abstract class Message {
    private String sender;
    private String content;
    private LocalDate sendDate;
    private boolean isRead;

    public Message(String sender, String content) {
        setSender(sender);
        setContent(content);
        this.sendDate = LocalDate.now();
        this.isRead = false;
    }

    public Message(String sender, String content, LocalDate sendDate) {
        this(sender, content);
        this.sendDate = sendDate;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        if (sender == null || sender.isEmpty()) {
            throw new IllegalArgumentException("Sender cannot be empty.");
        }
        this.sender = sender;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        if (content == null || content.isEmpty()) {
            throw new IllegalArgumentException("Content cannot be empty.");
        }
        this.content = content;
    }

    public LocalDate getSendDate() {
        return sendDate;
    }

    public void setSendDate(LocalDate sendDate) {
        this.sendDate = sendDate;
    }

    public boolean isRead() {
        return isRead;
    }

    public void markAsRead() {
        this.isRead = true;
    }

    public boolean find(ArrayList<String> keywords) {
        for (String keyword : keywords) {
            if (content.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    public abstract String generatePreview();

    public abstract String getMessageType();

    public void archive() {
        this.isRead = true;
    }

    @Override
    public String toString() {
        return "Sender: " + sender + ", Content: " + content + ", Date: " + sendDate + ", Read: " + isRead;
    }
}
