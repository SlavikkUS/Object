package task1.try_again;

public class Main {
    public static void main(String[] args) {
        Message message = new Message("Nick","Slava");
        Sender sender = new Sender();
        sender.sent(message);
    }
}
