package task_2;

public class Money {
    private int rubles;
    private int coins;

    public Money(int rubles, int coins) {
        this.rubles = rubles;
        this.coins = coins;

        if (coins > 99) {
            this.rubles += coins / 100;
            this.coins = coins % 100;
        }
    }

    public Money sum(Money money) {
        rubles += money.getRubles();
       coins += money.getCoins();
        if (coins > 99) {
            rubles += coins / 100;
            coins %= 100;
        }
        return this;
    }

    public Money minus(Money money) {
        rubles -= money.getRubles();
        coins -= money.getCoins();
        if (coins<0){
            rubles-=money.rubles/100;
            coins = rubles*100+coins;
        }
        return this;
    }

    public int getCoins() {
        return coins;
    }

    public int getRubles() {
        return rubles;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Money{");
        sb.append("rubles=").append(rubles);
        sb.append(", coins=").append(coins);
        sb.append('}');
        return sb.toString();
    }
}
