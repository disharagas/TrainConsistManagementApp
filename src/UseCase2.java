import java.util.*;
public class UseCase2 {
    public static void main(String[] args) {
        List<String> bogies = new ArrayList<>(Arrays.asList("Sleeper","AC Chair","First Class"));
        bogies.remove("AC Chair");
        System.out.println(bogies + " | Contains Sleeper: " + bogies.contains("Sleeper"));
    }
}
