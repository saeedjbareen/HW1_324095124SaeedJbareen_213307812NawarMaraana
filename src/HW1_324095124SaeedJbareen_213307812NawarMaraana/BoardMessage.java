package HW1_324095124SaeedJbareen_213307812NawarMaraana;

public class BoardMessage extends Message {
    public enum Priority {
        URGENT, REGULAR, HIGH
    }

    private Priority priority; 
    private String boardCategory;

    public BoardMessage(String sender, String content, Priority priority, String boardCategory) {
        super(sender, content);
        setPriority(priority);
        setBoardCategory(boardCategory);
    }

    public BoardMessage(String sender, String content) {
        super(sender, content);
        this.priority = Priority.REGULAR;
        this.boardCategory = "General";
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        if (priority == null) {
            throw new IllegalArgumentException("Priority cannot be null.");
        }
        this.priority = priority;
    }

    public String getBoardCategory() {
        return boardCategory;
    }

    public void setBoardCategory(String boardCategory) {
        if (boardCategory == null || boardCategory.isEmpty()) {
            throw new IllegalArgumentException("Board category cannot be empty.");
        }
        this.boardCategory = boardCategory;
    }

    public String displayPriorityMessage() {
        return "Priority [" + priority + "]: This board message requires your attention.";
    }

    @Override
    public String generatePreview() {
        String previewContent = getContent();
        if (previewContent.length() > 15) {
            previewContent = previewContent.substring(0, 15) + "...";
        }
        return "[Board] " + getSender() + ": " + previewContent;
    }

    @Override
    public String getMessageType() {
        return "BoardMessage";
    }

    @Override
    public String toString() {
        return super.toString() + ", Priority: " + priority + ", Category: " + boardCategory;
    }
}
