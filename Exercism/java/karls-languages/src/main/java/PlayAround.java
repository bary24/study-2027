import java.util.List;
import java.util.ArrayList;

public class PlayAround {

    public List<String> createList() {
        List<String> strings = new ArrayList<String>(List.of("one", "two"));
        return strings;
    }

    public static void main(String[] args) {
        PlayAround playaround = new PlayAround();
        List<String> strings = playaround.createList();
        System.out.println(strings);
    }

}
