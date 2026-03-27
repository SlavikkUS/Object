package task1.try_again;

public class Sender implements Messagenger {

    @Override
    public void sent(Message message) {
        System.out.println("From " + message.getSender() + " \nWhat you will do friend?" + " to " + message.getAddress());
    }
}
