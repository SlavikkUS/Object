package task1;

public class Comp implements Comparable<Integer> {

    int a;

    @Override
    public int compareTo(Integer o) {
        return Integer.compare(o,a);
    }
}
