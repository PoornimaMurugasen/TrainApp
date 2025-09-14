import java.util.*;

public class Train {
    private String name;
    private List<String> bogies;

    public Train(String name, List<String> bogies) {
        this.name = name;
        this.bogies = bogies;
    }

    public String getName() {
        return name;
    }

    public List<String> getBogies() {
        return bogies;
    }
}
