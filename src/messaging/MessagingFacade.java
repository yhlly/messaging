package messaging;

import java.util.ArrayList;
import java.util.List;

/**
 * Facade for the messaging system.
 * Facade Pattern: Provides a simplified unified interface to the complex messaging subsystem.
 * Single Responsibility: Orchestrates message sending through the system.
 */
public class MessagingFacade {
    private MessageSender senderChain;
    private List<MessageSender> allSenders = new ArrayList<>();
    private MessageSenderFactory factory;

    public MessagingFacade() {
        this.factory = MessageSenderFactory.getInstance();
        initializeDefaultSenderChain();
    }

    /**
     * Initialize the default chain of responsibility with multiple senders
     * sorted by urgency and fallback options
     */
    private void initializeDefaultSenderChain() {
        // Create senders for different providers and types
        MessageSender smsTwilio = factory.createSMSSender("Twilio SMS", 0.10, "Twilio");
        MessageSender smsVonage = factory.createNewSMSSender("Vonage SMS", 0.08, "Vonage");
        MessageSender emailSendGrid = factory.createEmailSender("SendGrid Email", 0.02, "SendGrid");
        MessageSender emailAWS = factory.createNewEmailSender("AWS SES Email", 0.015, "AWS SES");
        MessageSender postalService = factory.createPostalSender("Royal Mail Postal", 0.50);

        allSenders.add(smsTwilio);
        allSenders.add(smsVonage);
        allSenders.add(emailSendGrid);
        allSenders.add(emailAWS);
        allSenders.add(postalService);

        // Build the chain of responsibility
        // Priority: SMS (Twilio) -> SMS (Vonage) -> Email (SendGrid) -> Email (AWS) -> Postal
        smsTwilio.setNext(smsVonage);
        smsVonage.setNext(emailSendGrid);
        emailSendGrid.setNext(emailAWS);
        emailAWS.setNext(postalService);

        // The chain starts with the first SMS sender
        this.senderChain = smsTwilio;
    }

    /**
     * Send a message through the messaging system
     * The message will pass through the chain of responsibility until it is sent successfully
     * or exhausts all available senders
     *
     * @param message The message to send
     * @return A Response indicating the result of the send attempt
     */
    public Response sendMessage(Message message) {
        if (message == null) {
            return new Response(
                ResponseCode.INVALID_MESSAGE,
                "Message cannot be null",
                0
            );
        }

        if (message.getRecipient() == null) {
            return new Response(
                ResponseCode.INVALID_RECIPIENT,
                "Recipient cannot be null",
                0
            );
        }

        System.out.println("\n--- Sending message: " + message.getContent() +
                " to " + message.getRecipient().getName() +
                " (Urgency: " + message.getUrgency() + ") ---");

        return senderChain.send(message);
    }

    /**
     * Set a custom sender chain
     */
    public void setSenderChain(MessageSender firstSender) {
        this.senderChain = firstSender;
    }

    /**
     * Get all registered senders
     */
    public List<MessageSender> getAllSenders() {
        return new ArrayList<>(allSenders);
    }

    /**
     * Add a custom sender to the system
     */
    public void addCustomSender(MessageSender sender) {
        allSenders.add(sender);
    }

    /**
     * Clear and reinitialize the sender chain
     */
    public void resetToDefaultChain() {
        allSenders.clear();
        initializeDefaultSenderChain();
    }

    /**
     * Display all available senders and their costs
     */
    public void displayAvailableSenders() {
        System.out.println("\n=== Available Message Senders ===");
        for (MessageSender sender : allSenders) {
            System.out.println("- " + sender.getName() + ": £" + String.format("%.2f", sender.getCost()));
        }
    }

    @Override
    public String toString() {
        return "MessagingFacade{" +
                "availableSenders=" + allSenders.size() +
                '}';
    }
}
