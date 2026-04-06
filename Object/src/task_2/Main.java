package task_2;

public class Main {
    public static void main(String[] args) {
        Money money = new Money(1,50);
//        System.out.println(money);
//        money.sum(money);
//        System.out.println(money);

        Money money2 = new Money(0,10);
        
        System.out.println(money);

        System.out.println(money.minus(money2));
    }
}
