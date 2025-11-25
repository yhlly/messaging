package messaging;

/**
 * Enum representing the types of messages that can be sent.
 * Single Responsibility: Only defines message types.
 */
public enum MessageType {
    SMS("SMS"),
    EMAIL("Email"),
    POSTAL("Postal");

    private final String displayName;

    MessageType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
