package task1;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(22324324);
        arrayList.add(22);
        arrayList.add(33333);
        Collections.sort(arrayList);
        System.out.println(arrayList);
        Integer[] arr = {1, 2, 3, 45, 6};
        List<Integer> arrrrr = Arrays.asList(arr);
        ArrayList<Integer> arrayList1 = new ArrayList<>();
        for (Integer eleme : arrrrr) {
            arrayList1.add(eleme);
        }
        System.out.println(arrayList1);
        Collections.sort(arrayList1);
        Collections.reverse(arrayList1);
        System.out.println(arrayList1);

        AtomicInteger atomicInteger = new AtomicInteger(Integer.MAX_VALUE);
        Thread thread = new Thread(() -> {
            for (Integer numver : arrrrr) {
                if (numver < atomicInteger.get()) {
                    atomicInteger.set(numver);
                }
            }
            System.out.println(atomicInteger);
        });
        thread.start();
        thread.join();
    }

    public static void test(){
        System.out.printf("Test");
    }
}