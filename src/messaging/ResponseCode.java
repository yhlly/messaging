package messaging;

/**
 * Enum representing the response codes for message sending operations.
 * Single Responsibility: Only defines the possible response codes.
 */
public enum ResponseCode {
    OK("Message sent successfully"),
    FAILED("Message failed to send"),
    INVALID_RECIPIENT("Invalid recipient information"),
    INVALID_MESSAGE("Invalid message content"),
    NO_AVAILABLE_SENDER("No available message sender for this message type");

    private final String description;

    ResponseCode(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
