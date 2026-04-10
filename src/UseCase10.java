import java.util.*; 
public class UseCase10 {
    public static void main(String[] args) {
        System.out.println(Arrays.asList(72,64,18).stream().mapToInt(i->i).sum());
    }
}
