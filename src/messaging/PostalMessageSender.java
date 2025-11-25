package messaging;

/**
 * Concrete implementation for sending Postal messages.
 * Open/Closed Principle: Extends AbstractMessageSender without modification.
 * Single Responsibility: Only handles Postal message sending.
 */
public class PostalMessageSender extends AbstractMessageSender {

    public PostalMessageSender(String name, double cost) {
        super(name, cost);
    }

    @Override
    protected boolean canHandle(Message message) {
        return message.getType() == MessageType.POSTAL &&
               message.getRecipient().hasPostalAddress();
    }

    @Override
    protected Response doSend(Message message) {
        User recipient = message.getRecipient();
        String address = recipient.getPostalAddress();
        String postcode = recipient.getPostcode();
        String content = message.getContent();

        // Stub implementation - prints to console
        System.out.println("[POSTAL] Sending postal message to " +
                recipient.getName() + " at " + address + ", " + postcode +
                " with content: \"" + content + "\" via " + name);

        return new Response(
            ResponseCode.OK,
            "Postal message sent successfully to " + postcode,
            cost
        );
    }

    @Override
    public String toString() {
        return "PostalMessageSender{" +
                "name='" + name + '\'' +
                ", cost=" + cost +
                '}';
    }
}
