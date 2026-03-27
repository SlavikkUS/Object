package task_3.com.project.service;

import task_3.com.project.model.present.Present;
import task_3.com.project.model.sweet.Sweet;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AverageWeight {


    public void findSum(Present present) {
        int sum = 0;
        int count = 0;
        for (Sweet sweet : present.getSweetList()) {
            sum = sum + sweet.countSugar();
            count++;
        }
        int result = sum / count;
        System.out.println(result);
    }

    public void findDiapos(Present present, int pos) {
        for (Sweet sweet : present.getSweetList()) {
            if (pos == sweet.countSugar()) {
                System.out.println(sweet);
            }
        }
    }

    public void compareSugar(Present present) {
        List<Sweet> result = present.getSweetList().stream().
                sorted(Comparator.comparing(Sweet::countSugar).reversed()).collect(Collectors.toList());
        System.out.println(result);
    }
}
