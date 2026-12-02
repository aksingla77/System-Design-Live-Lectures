package slide22_dry_kiss_yagni.dry;

// The "@" rule is written twice
class UserServiceBefore {
    void register(String email) {
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Bad email: " + email);
        }
        System.out.println("Registered " + email);
    }

    void updateEmail(String email) {
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Bad email: " + email);
        }
        System.out.println("Updated to " + email);
    }
}
