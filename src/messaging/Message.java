package messaging;

/**
 * Interface for messages to be sent through the messaging system.
 * Open/Closed Principle: Open for extension, closed for modification.
 * Single Responsibility: Defines the contract for message objects.
 */
public interface Message {
    /**
     * Get the content of the message
     */
    String getContent();

    /**
     * Get the recipient of the message
     */
    User getRecipient();

    /**
     * Get the urgency level of the message
     */
    int getUrgency();

    /**
     * Get the type of message (SMS, EMAIL, POSTAL)
     */
    MessageType getType();
}
