package task_2.repeat;

public class Main {
    public static void main(String[] args) {
        Maoney maoney = new Maoney(2, 5);
        Maoney maoney2 = new Maoney(1, 15);
        System.out.println(maoney);
        maoney.minus(maoney2);
        System.out.println(maoney);
    }
}
