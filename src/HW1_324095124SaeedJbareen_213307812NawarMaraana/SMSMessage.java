package HW1_324095124SaeedJbareen_213307812NawarMaraana;

class SMSException extends Exception {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public SMSException(String message) {
        super(message);
    }
}

public class SMSMessage extends Message implements IDigital {
    private String recipientNumber;

    public SMSMessage(String sender, String content, String recipientNumber) {
        super(sender, content);
        setRecipientNumber(recipientNumber);
    }

    public String getRecipientNumber() {
        return recipientNumber;
    }

    public void setRecipientNumber(String recipientNumber) {
        if (recipientNumber == null || recipientNumber.isEmpty()) {
            throw new IllegalArgumentException("Recipient number cannot be empty.");
        }
        this.recipientNumber = recipientNumber;
    }

    @Override
    public String toString() {
        return super.toString() + ", Recipient: " + recipientNumber;
    }

    @Override
    public String printCommunicationMethod() {
        return "Sent via SMS Network";
    }

    @Override
    public String generatePreview() {
        String previewContent = getContent();
        if (previewContent.length() > 15) {
            previewContent = previewContent.substring(0, 15) + "...";
        }
        return "[SMS] " + getSender() + ": " + previewContent;
    }

	@Override
	public String getMessageType() {
		// TODO Auto-generated method stub
		return null;
	}
}
