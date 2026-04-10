import java.util.*; 
public class UseCase12 {
    static class G{boolean s,f; G(boolean s,boolean f){this.s=s;this.f=f;}}
    public static void main(String[] args) {
        List<G> l=Arrays.asList(new G(true,true),new G(false,true));
        System.out.println(l.stream().filter(x->! (x.s&&x.f)).count());
    }
}
