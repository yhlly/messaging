package messaging;

import java.util.HashMap;
import java.util.Map;

/**
 * Factory for creating MessageSender instances.
 * Factory Pattern: Encapsulates the creation of MessageSender objects.
 * Single Responsibility: Only responsible for creating message senders.
 * Open/Closed Principle: New sender types can be added without modifying this class.
 */
public class MessageSenderFactory {
    private static MessageSenderFactory instance;
    private Map<String, MessageSender> senderCache = new HashMap<>();

    private MessageSenderFactory() {
    }

    /**
     * Get the singleton instance of the factory
     */
    public static MessageSenderFactory getInstance() {
        if (instance == null) {
            instance = new MessageSenderFactory();
        }
        return instance;
    }

    /**
     * Create an SMS sender with the specified provider
     */
    public MessageSender createSMSSender(String name, double cost, String provider) {
        String key = "SMS_" + provider;
        if (!senderCache.containsKey(key)) {
            senderCache.put(key, new SMSMessageSender(name, cost, provider));
        }
        return senderCache.get(key);
    }

    /**
     * Create an Email sender with the specified provider
     */
    public MessageSender createEmailSender(String name, double cost, String provider) {
        String key = "EMAIL_" + provider;
        if (!senderCache.containsKey(key)) {
            senderCache.put(key, new EmailMessageSender(name, cost, provider));
        }
        return senderCache.get(key);
    }

    /**
     * Create a Postal sender
     */
    public MessageSender createPostalSender(String name, double cost) {
        String key = "POSTAL";
        if (!senderCache.containsKey(key)) {
            senderCache.put(key, new PostalMessageSender(name, cost));
        }
        return senderCache.get(key);
    }

    /**
     * Create a new SMS sender without caching
     */
    public MessageSender createNewSMSSender(String name, double cost, String provider) {
        return new SMSMessageSender(name, cost, provider);
    }

    /**
     * Create a new Email sender without caching
     */
    public MessageSender createNewEmailSender(String name, double cost, String provider) {
        return new EmailMessageSender(name, cost, provider);
    }

    /**
     * Create a new Postal sender without caching
     */
    public MessageSender createNewPostalSender(String name, double cost) {
        return new PostalMessageSender(name, cost);
    }

    /**
     * Clear the sender cache
     */
    public void clearCache() {
        senderCache.clear();
    }
}
