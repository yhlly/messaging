package messaging;

/**
 * Concrete implementation for sending SMS messages.
 * Open/Closed Principle: Extends AbstractMessageSender without modification.
 * Single Responsibility: Only handles SMS message sending.
 */
public class SMSMessageSender extends AbstractMessageSender {
    private String provider;

    public SMSMessageSender(String name, double cost, String provider) {
        super(name, cost);
        this.provider = provider;
    }

    @Override
    protected boolean canHandle(Message message) {
        return message.getType() == MessageType.SMS &&
               message.getRecipient().hasPhoneNumber();
    }

    @Override
    protected Response doSend(Message message) {
        User recipient = message.getRecipient();
        String phoneNumber = recipient.getPhoneNumber();
        String content = message.getContent();

        // Stub implementation - prints to console
        System.out.println("[SMS via " + provider + "] Sending \"" + content +
                "\" to " + recipient.getName() + " (" + phoneNumber + ") via " + name);

        return new Response(
            ResponseCode.OK,
            "SMS sent successfully to " + phoneNumber + " via " + provider,
            cost
        );
    }

    public String getProvider() {
        return provider;
    }

    @Override
    public String toString() {
        return "SMSMessageSender{" +
                "name='" + name + '\'' +
                ", cost=" + cost +
                ", provider='" + provider + '\'' +
                '}';
    }
}
