import java.util.*;
class Bogie {String n; int c; Bogie(String n,int c){this.n=n;this.c=c;}}
public class UseCase7 {
    public static void main(String[] args) {
        List<Bogie> b = Arrays.asList(new Bogie("Sleeper",72),new Bogie("AC",64));
        b.sort(Comparator.comparingInt(x->x.c));
        b.forEach(x-> System.out.println(x.n+" "+x.c));
    }
}
