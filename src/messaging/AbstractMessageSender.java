package messaging;

import java.util.Random;

/**
 * Abstract base class for message senders implementing Chain of Responsibility.
 * Single Responsibility: Manages the chain logic and failure simulation.
 * Open/Closed Principle: Subclasses extend functionality without modifying this class.
 */
public abstract class AbstractMessageSender implements MessageSender {
    protected MessageSender nextSender;
    protected String name;
    protected double cost;
    protected Random random = new Random();

    public AbstractMessageSender(String name, double cost) {
        this.name = name;
        this.cost = cost;
    }

    @Override
    public void setNext(MessageSender nextSender) {
        this.nextSender = nextSender;
    }

    @Override
    public double getCost() {
        return cost;
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Simulate a potential failure with a 30% failure rate
     */
    protected boolean shouldFail() {
        return random.nextDouble() < 0.3;  // 30% failure rate
    }

    /**
     * Send a message to the next sender in the chain if this sender fails
     */
    protected Response sendToNext(Message message) {
        if (nextSender != null) {
            return nextSender.send(message);
        }
        return new Response(
            ResponseCode.NO_AVAILABLE_SENDER,
            "No available message sender in the chain",
            0
        );
    }

    /**
     * Template method for sending - subclasses implement canHandle and doSend
     */
    @Override
    public Response send(Message message) {
        if (!canHandle(message)) {
            return sendToNext(message);
        }

        if (shouldFail()) {
            System.out.println("[" + name + "] Failed to send message to " +
                message.getRecipient().getName() + ", passing to next sender");
            return sendToNext(message);
        }

        return doSend(message);
    }

    /**
     * Check if this sender can handle this type of message
     */
    protected abstract boolean canHandle(Message message);

    /**
     * Actually perform the sending
     */
    protected abstract Response doSend(Message message);
}
