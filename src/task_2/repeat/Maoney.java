package task_2.repeat;

public class Maoney {
    private int rubles;
    private int coin;

    public Maoney(int rubles, int coin) {
        this.rubles = rubles;
        this.coin = coin;
        if (coin > 99) {
            this.rubles += coin / 100;
            this.coin = coin % 100;
        }
    }

    public Maoney sum(Maoney maoney) {
        rubles += maoney.getRubles();
        coin += maoney.getCoin();
        if (coin > 99) {
            rubles += coin % 100;
            coin = coin % 100;
        }
        return this;
    }

    // 3,10 - 1,20

    public Maoney minus(Maoney maoney) {
        rubles -= maoney.getRubles();
        coin -= maoney.getCoin();
        if (coin < 0) {
            rubles -= rubles / 10;
            coin = rubles * 100 + coin;
        }
        return this;
    }

    public int getCoin() {
        return coin;
    }

    public int getRubles() {
        return rubles;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Maoney{");
        sb.append("rubles=").append(rubles);
        sb.append(", coin=").append(coin);
        sb.append('}');
        return sb.toString();
    }
}
