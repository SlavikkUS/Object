package task_3.com.project.model.sweet;

public class Sweet {
    private String name;
    private int weight;
    private int countSugar;


    public Sweet(int countSugar, String name, int weight) {
        this.countSugar = countSugar;
        this.name = name;
        this.weight = weight;
    }

    public int countSugar() {
        return countSugar;
    }

    public String name() {
        return name;
    }

    public int weight() {
        return weight;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Sweet{");
        sb.append("countSugar=").append(countSugar);
        sb.append(", name='").append(name).append('\'');
        sb.append(", weight=").append(weight);
        sb.append('}');
        return sb.toString();
    }
}
