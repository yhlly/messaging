package main;

import messaging.*;

/**
 * Main class demonstrating the messaging system with all OO patterns.
 * This class tests:
 * - Factory pattern for creating senders
 * - Facade pattern for simplified interface
 * - Chain of responsibility for message routing
 * - Single responsibility principle
 * - Open/closed principle
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   MESSAGING SYSTEM DEMONSTRATION");
        System.out.println("========================================\n");

        // Create the messaging facade
        MessagingFacade messagingSystem = new MessagingFacade();
        messagingSystem.displayAvailableSenders();

        // Test 1: Create users with different contact details
        System.out.println("\n========================================");
        System.out.println("TEST 1: Creating Users with Validation");
        System.out.println("========================================");

        User user1 = new User("Alice Smith");
        try {
            user1.setEmail("alice.smith@example.com");
            user1.setPhoneNumber("+441234567890");
            user1.setPostalAddress("123 Main Street");
            user1.setPostcode("SW1A 1AA");
            System.out.println("✓ User 1 created: " + user1.getName());
            System.out.println("  - Email: " + user1.getEmail());
            System.out.println("  - Phone: " + user1.getPhoneNumber());
            System.out.println("  - Address: " + user1.getPostalAddress() + ", " + user1.getPostcode());
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Error creating user 1: " + e.getMessage());
        }

        User user2 = new User("Bob Johnson");
        try {
            user2.setEmail("bob.johnson@company.org");
            user2.setPhoneNumber("+447700900123");
            System.out.println("✓ User 2 created: " + user2.getName());
            System.out.println("  - Email: " + user2.getEmail());
            System.out.println("  - Phone: " + user2.getPhoneNumber());
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Error creating user 2: " + e.getMessage());
        }

        User user3 = new User("Carol White");
        try {
            user3.setPostalAddress("456 Oak Road");
            user3.setPostcode("M1 1AE");
            System.out.println("✓ User 3 created: " + user3.getName());
            System.out.println("  - Address: " + user3.getPostalAddress() + ", " + user3.getPostcode());
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Error creating user 3: " + e.getMessage());
        }

        // Test 2: Validation tests
        System.out.println("\n========================================");
        System.out.println("TEST 2: Contact Details Validation");
        System.out.println("========================================");

        testEmailValidation("valid.email@example.com", true);
        testEmailValidation("invalid-email", false);
        testPhoneValidation("+447700123456", true);
        testPhoneValidation("123", false);
        testPostcodeValidation("SW1A 1AA", true);
        testPostcodeValidation("INVALID", false);

        // Test 3: Create and send SMS messages
        System.out.println("\n========================================");
        System.out.println("TEST 3: Sending SMS Messages");
        System.out.println("========================================");

        Message smsMessage1 = new ConcreteMessage(
                "Hello Alice, this is an urgent SMS!",
                user1,
                9,
                MessageType.SMS
        );
        Response response1 = messagingSystem.sendMessage(smsMessage1);
        System.out.println("Response: " + response1.getCode() + " - " + response1.getMessage());
        System.out.println("Cost: £" + String.format("%.2f", response1.getCost()));

        Message smsMessage2 = new ConcreteMessage(
                "Hello Bob, this is another SMS",
                user2,
                5,
                MessageType.SMS
        );
        Response response2 = messagingSystem.sendMessage(smsMessage2);
        System.out.println("Response: " + response2.getCode() + " - " + response2.getMessage());
        System.out.println("Cost: £" + String.format("%.2f", response2.getCost()));

        // Test 4: Create and send email messages
        System.out.println("\n========================================");
        System.out.println("TEST 4: Sending Email Messages");
        System.out.println("========================================");

        Message emailMessage1 = new ConcreteMessage(
                "This is an important email notification",
                user1,
                7,
                MessageType.EMAIL
        );
        Response response3 = messagingSystem.sendMessage(emailMessage1);
        System.out.println("Response: " + response3.getCode() + " - " + response3.getMessage());
        System.out.println("Cost: £" + String.format("%.2f", response3.getCost()));

        Message emailMessage2 = new ConcreteMessage(
                "Please find the attached document",
                user2,
                3,
                MessageType.EMAIL
        );
        Response response4 = messagingSystem.sendMessage(emailMessage2);
        System.out.println("Response: " + response4.getCode() + " - " + response4.getMessage());
        System.out.println("Cost: £" + String.format("%.2f", response4.getCost()));

        // Test 5: Create and send postal messages
        System.out.println("\n========================================");
        System.out.println("TEST 5: Sending Postal Messages");
        System.out.println("========================================");

        Message postalMessage = new ConcreteMessage(
                "Your official letter contains important information",
                user3,
                4,
                MessageType.POSTAL
        );
        Response response5 = messagingSystem.sendMessage(postalMessage);
        System.out.println("Response: " + response5.getCode() + " - " + response5.getMessage());
        System.out.println("Cost: £" + String.format("%.2f", response5.getCost()));

        // Test 6: Chain of Responsibility demonstration
        System.out.println("\n========================================");
        System.out.println("TEST 6: Chain of Responsibility");
        System.out.println("========================================");
        System.out.println("Demonstrating fallback mechanism when senders fail...");
        System.out.println("(Messages may fail ~30% of the time and fall through the chain)\n");

        // Send multiple messages to test the chain behavior
        for (int i = 0; i < 3; i++) {
            Message testMessage = new ConcreteMessage(
                    "Test message " + (i + 1),
                    user1,
                    8,
                    MessageType.SMS
            );
            Response response = messagingSystem.sendMessage(testMessage);
            System.out.println("Final Result: " + response.getCode());
        }

        // Test 7: Invalid input handling
        System.out.println("\n========================================");
        System.out.println("TEST 7: Error Handling");
        System.out.println("========================================");

        // Try sending to user without email
        User noEmailUser = new User("Dave");
        try {
            noEmailUser.setPhoneNumber("+441234567890");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        Message emailToNoEmail = new ConcreteMessage(
                "This should fail",
                noEmailUser,
                5,
                MessageType.EMAIL
        );
        Response response6 = messagingSystem.sendMessage(emailToNoEmail);
        System.out.println("Response: " + response6.getCode() + " - " + response6.getMessage());

        // Test invalid email
        System.out.println("\nTesting invalid email address validation:");
        try {
            User testUser = new User("Test");
            testUser.setEmail("this-is-not-an-email");
            System.out.println("✗ Invalid email was accepted (should have failed)");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Invalid email rejected: " + e.getMessage());
        }

        // Test 8: Cost tracking
        System.out.println("\n========================================");
        System.out.println("TEST 8: Message Costs");
        System.out.println("========================================");
        double totalCost = 0;
        System.out.println("Individual message costs:");
        System.out.println("- SMS Message 1: £" + String.format("%.2f", response1.getCost()));
        System.out.println("- SMS Message 2: £" + String.format("%.2f", response2.getCost()));
        System.out.println("- Email Message 1: £" + String.format("%.2f", response3.getCost()));
        System.out.println("- Email Message 2: £" + String.format("%.2f", response4.getCost()));
        System.out.println("- Postal Message: £" + String.format("%.2f", response5.getCost()));

        totalCost = response1.getCost() + response2.getCost() +
                    response3.getCost() + response4.getCost() +
                    response5.getCost();
        System.out.println("Total Cost: £" + String.format("%.2f", totalCost));

        System.out.println("\n========================================");
        System.out.println("   MESSAGING SYSTEM TEST COMPLETE");
        System.out.println("========================================\n");
    }

    /**
     * Test email validation
     */
    private static void testEmailValidation(String email, boolean shouldBeValid) {
        boolean isValid = User.validateEmail(email);
        String status = isValid == shouldBeValid ? "✓" : "✗";
        System.out.println(status + " Email '" + email + "': " +
                (isValid ? "VALID" : "INVALID"));
    }

    /**
     * Test phone number validation
     */
    private static void testPhoneValidation(String phone, boolean shouldBeValid) {
        boolean isValid = User.validatePhoneNumber(phone);
        String status = isValid == shouldBeValid ? "✓" : "✗";
        System.out.println(status + " Phone '" + phone + "': " +
                (isValid ? "VALID" : "INVALID"));
    }

    /**
     * Test postcode validation
     */
    private static void testPostcodeValidation(String postcode, boolean shouldBeValid) {
        boolean isValid = User.validatePostcode(postcode);
        String status = isValid == shouldBeValid ? "✓" : "✗";
        System.out.println(status + " Postcode '" + postcode + "': " +
                (isValid ? "VALID" : "INVALID"));
    }
}
