package slide22_dry_kiss_yagni.dry;

public class Main {
    public static void main(String[] args) {
        new UserServiceBefore().register("asha@mail.com");
        new UserServiceAfter().register("asha@mail.com");
        new UserServiceAfter().updateEmail("asha.k@mail.com");
    }
}
