package messaging;

import java.util.regex.Pattern;

/**
 * Represents a user with multiple contact details.
 * Single Responsibility: Manages user contact information and validates it.
 */
public class User {
    private String name;
    private String email;
    private String phoneNumber;
    private String postalAddress;
    private String postcode;

    // Regex patterns for validation
    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    private static final Pattern PHONE_PATTERN =
        Pattern.compile("^\\+?[0-9]{10,15}$");
    private static final Pattern POSTCODE_PATTERN =
        Pattern.compile("^[A-Z0-9]{2,4}\\s?[A-Z0-9]{2,3}$", Pattern.CASE_INSENSITIVE);

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws IllegalArgumentException {
        if (email != null && !validateEmail(email)) {
            throw new IllegalArgumentException("Invalid email address: " + email);
        }
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) throws IllegalArgumentException {
        if (phoneNumber != null && !validatePhoneNumber(phoneNumber)) {
            throw new IllegalArgumentException("Invalid phone number: " + phoneNumber);
        }
        this.phoneNumber = phoneNumber;
    }

    public String getPostalAddress() {
        return postalAddress;
    }

    public void setPostalAddress(String postalAddress) {
        this.postalAddress = postalAddress;
    }

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(String postcode) throws IllegalArgumentException {
        if (postcode != null && !validatePostcode(postcode)) {
            throw new IllegalArgumentException("Invalid postcode: " + postcode);
        }
        this.postcode = postcode;
    }

    public static boolean validateEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean validatePhoneNumber(String phoneNumber) {
        return phoneNumber != null && PHONE_PATTERN.matcher(phoneNumber).matches();
    }

    public static boolean validatePostcode(String postcode) {
        return postcode != null && POSTCODE_PATTERN.matcher(postcode).matches();
    }

    public boolean hasEmail() {
        return email != null && !email.isEmpty();
    }

    public boolean hasPhoneNumber() {
        return phoneNumber != null && !phoneNumber.isEmpty();
    }

    public boolean hasPostalAddress() {
        return postalAddress != null && !postalAddress.isEmpty() &&
               postcode != null && !postcode.isEmpty();
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", postalAddress='" + postalAddress + '\'' +
                ", postcode='" + postcode + '\'' +
                '}';
    }
}
