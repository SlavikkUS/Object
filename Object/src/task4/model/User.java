package task4.model;

public class User {
  private   String name;
  private   String number;

    public User(String name, String number) {
        this.number = number;
        this.name = name;
    }

    public String name() {
        return name;
    }

    public String number() {
        return number;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("User{");
        sb.append("name='").append(name).append('\'');
        sb.append(", number='").append(number).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
