import java.util.*;
public class UseCase6 {
    public static void main(String[] args) {
        Map<String,Integer> map = new HashMap<>();
        map.put("Sleeper",72); map.put("AC Chair",64);
        map.forEach((k,v)-> System.out.println(k+" -> "+v));
    }
}
