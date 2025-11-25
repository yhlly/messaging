package messaging;

/**
 * Concrete implementation for sending Email messages.
 * Open/Closed Principle: Extends AbstractMessageSender without modification.
 * Single Responsibility: Only handles Email message sending.
 */
public class EmailMessageSender extends AbstractMessageSender {
    private String provider;

    public EmailMessageSender(String name, double cost, String provider) {
        super(name, cost);
        this.provider = provider;
    }

    @Override
    protected boolean canHandle(Message message) {
        return message.getType() == MessageType.EMAIL &&
               message.getRecipient().hasEmail();
    }

    @Override
    protected Response doSend(Message message) {
        User recipient = message.getRecipient();
        String email = recipient.getEmail();
        String content = message.getContent();

        // Stub implementation - prints to console
        System.out.println("[EMAIL via " + provider + "] Sending email to " +
                recipient.getName() + " (" + email + ") with content: \"" +
                content + "\" via " + name);

        return new Response(
            ResponseCode.OK,
            "Email sent successfully to " + email + " via " + provider,
            cost
        );
    }

    public String getProvider() {
        return provider;
    }

    @Override
    public String toString() {
        return "EmailMessageSender{" +
                "name='" + name + '\'' +
                ", cost=" + cost +
                ", provider='" + provider + '\'' +
                '}';
    }
}
