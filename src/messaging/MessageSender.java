package messaging;

/**
 * Interface for message senders implementing the Chain of Responsibility pattern.
 * Chain of Responsibility: Each sender can handle a message or pass it to the next sender.
 * Single Responsibility: Defines the contract for message sending.
 * Open/Closed Principle: Open for extension with new sender types.
 */
public interface MessageSender {
    /**
     * Attempt to send a message. If this sender cannot send the message,
     * it will try to pass it to the next sender in the chain.
     *
     * @param message The message to send
     * @return A Response indicating success or failure
     */
    Response send(Message message);

    /**
     * Set the next sender in the chain of responsibility
     *
     * @param nextSender The next sender to use if this one fails or cannot handle the message
     */
    void setNext(MessageSender nextSender);

    /**
     * Get the cost of sending a message with this sender
     *
     * @return The cost in pounds
     */
    double getCost();

    /**
     * Get the name/type of this sender
     *
     * @return The sender name
     */
    String getName();
}
