package slide22_dry_kiss_yagni.dry;

// One rule, one place. "Must also have a dot" is now a one-line change.
class UserServiceAfter {
    void register(String email) {
        validateEmail(email);
        System.out.println("Registered " + email);
    }

    void updateEmail(String email) {
        validateEmail(email);
        System.out.println("Updated to " + email);
    }

    private void validateEmail(String email) {
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Bad email: " + email);
        }
    }
}
