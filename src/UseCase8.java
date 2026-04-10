import java.util.*; import java.util.stream.*;
public class UseCase8 {
    public static void main(String[] args) {
        List<String> b = Arrays.asList("Sleeper","AC","Goods");
        System.out.println(b.stream().filter(x->x.contains("S")).collect(Collectors.toList()));
    }
}
