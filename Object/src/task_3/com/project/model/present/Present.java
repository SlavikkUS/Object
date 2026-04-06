package task_3.com.project.model.present;

import task_3.com.project.model.sweet.Sweet;

import java.util.ArrayList;
import java.util.List;

public class Present {
    private List<Sweet> sweetList;

    public Present() {
        this.sweetList = new ArrayList<>();
    }

    public void addProduct(Sweet sweet) {
        sweetList.add(sweet);
    }



    public List<Sweet> getSweetList() {
        return sweetList;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Present{");
        sb.append("getSweetList=").append(sweetList);
        sb.append('}');
        return sb.toString();
    }
}
