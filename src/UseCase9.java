import java.util.*; import java.util.stream.*;
public class UseCase9 {
    public static void main(String[] args) {
        List<String> b = Arrays.asList("Sleeper","Goods","AC");
        System.out.println(b.stream().collect(Collectors.groupingBy(x->x.equals("Goods")?"Goods":"Passenger")));
    }
}
