package task1.try_again;

public class Message {
    private String sender;
    private String text;
    private String address;

    public Message(String address, String sender) {
        this.address = address;
        this.sender = sender;
        this.text = "Enter text";
    }

    public String getAddress() {
        return address;
    }

    public String getSender() {
        return sender;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Messanger{");
        sb.append("address='").append(address).append('\'');
        sb.append(", sender='").append(sender).append('\'');
        sb.append(", text='").append(text).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
