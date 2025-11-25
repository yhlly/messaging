package messaging;

/**
 * Concrete implementation of the Message interface.
 * Open/Closed Principle: Can be extended without modification.
 * Single Responsibility: Holds message data.
 */
public class ConcreteMessage implements Message {
    private String content;
    private User recipient;
    private int urgency;  // 1-10, higher = more urgent
    private MessageType type;

    public ConcreteMessage(String content, User recipient, int urgency, MessageType type) {
        this.content = content;
        this.recipient = recipient;
        this.urgency = urgency;
        this.type = type;
    }

    @Override
    public String getContent() {
        return content;
    }

    @Override
    public User getRecipient() {
        return recipient;
    }

    @Override
    public int getUrgency() {
        return urgency;
    }

    @Override
    public MessageType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "ConcreteMessage{" +
                "content='" + content + '\'' +
                ", recipient=" + recipient.getName() +
                ", urgency=" + urgency +
                ", type=" + type +
                '}';
    }
}
