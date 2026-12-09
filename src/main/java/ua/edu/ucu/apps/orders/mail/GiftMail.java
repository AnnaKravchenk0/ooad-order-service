package ua.edu.ucu.apps.orders.mail;

/** Gift letter strategy. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < 18 ? "chocolates" : "wine";
        String body = MailTemplate.greeting(client) + "\nWe prepared a special gift for you: " + gift + ".";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
