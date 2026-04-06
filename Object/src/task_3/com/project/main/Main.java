package task_3.com.project.main;

import task_3.com.project.model.present.Present;
import task_3.com.project.model.sweet.Sneaker;
import task_3.com.project.model.sweet.Sweet;
import task_3.com.project.service.AverageWeight;

public class Main {
    public static void main(String[] args) {
        getPresents();
        findAverage();
    }

    public static Present getPresents() {
        Present present = new Present();
        present.addProduct(new Sneaker(1, "SN", 90,"BLACK"));
        present.addProduct(new Sweet(10, "M&D", 100));
        present.addProduct(new Sweet(15, "CP", 110));
        return present;
    }

    public static void findAverage() {
        AverageWeight averageWeight = new AverageWeight();

        averageWeight.findDiapos(getPresents(), 10);

        averageWeight.findSum(getPresents());
    }
}
