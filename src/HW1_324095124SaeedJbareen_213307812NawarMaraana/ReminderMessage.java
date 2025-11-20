package HW1_324095124SaeedJbareen_213307812NawarMaraana;

import java.time.LocalDateTime;

public class ReminderMessage extends Message implements IDigital {
    private LocalDateTime reminderTime; 

    public ReminderMessage(String sender, String content, LocalDateTime reminderTime) {
        super(sender, content);
        if (reminderTime.isBefore(LocalDateTime.now())) {
            throw new InvalidReminderException("Reminder time cannot be in the past.");
        }
        this.reminderTime = reminderTime;
    }

    public LocalDateTime getReminderTime() {
        return reminderTime;
    }

    public void setReminderTime(LocalDateTime reminderTime) {
        if (reminderTime.isBefore(LocalDateTime.now())) {
            throw new InvalidReminderException("Reminder time cannot be in the past.");
        }
        this.reminderTime = reminderTime;
    }

    @Override
    public void printCommunicationMethod() {
        System.out.println("Communication method: Reminder Notification");
    }

    @Override
    public String getMessageType() {
        return "ReminderMessage";
    }

    @Override
    public String toString() {
        return super.toString() + ", Reminder Time: " + reminderTime;
    }
}

class InvalidReminderException extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidReminderException(String message) {
        super(message);
    }
}
