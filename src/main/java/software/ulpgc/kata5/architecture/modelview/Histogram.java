package software.ulpgc.kata5.architecture.modelview;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Histogram implements Iterable<Integer>{
    private final Map<Integer, Integer> map;
    private final Map<String, String> labels;

    public Histogram(Map<String, String> labels) {
        this.labels = labels;
        this.map = new HashMap<>();
    }

    public void put(Integer integer) {map.put(integer, count(integer)+1);}

    public Integer count(Integer integer) {
        return map.getOrDefault(integer, 0);
    }

    @Override
    public Iterator<Integer> iterator() {
        return map.keySet().iterator();
    }

    public int size() {
        return map.size();
    }

    public String title() {return labels.get("title");}
    public String x() {return labels.get("x");}
    public String y() {return labels.get("y");}
    public String legend() {return labels.get("legend");}
}
