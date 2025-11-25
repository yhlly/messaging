package messaging;

/**
 * Represents the response from a message sending operation.
 * Single Responsibility: Only responsible for holding response data.
 */
public class Response {
    private final ResponseCode code;
    private final String message;
    private final double cost;

    public Response(ResponseCode code, String message, double cost) {
        this.code = code;
        this.message = message;
        this.cost = cost;
    }

    public ResponseCode getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public double getCost() {
        return cost;
    }

    @Override
    public String toString() {
        return "Response{" +
                "code=" + code +
                ", message='" + message + '\'' +
                ", cost=" + cost +
                '}';
    }
}
