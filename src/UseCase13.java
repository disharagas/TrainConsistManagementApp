import java.util.*; import java.util.stream.*;
public class UseCase13 {
    public static void main(String[] args) {
        List<String> b=new ArrayList<>(); for(int i=1;i<=1000;i++) b.add("B"+i);
        long t1=System.nanoTime(); List<String> l=new ArrayList<>(); for(String x:b) if(x.contains("1")) l.add(x);
        long t2=System.nanoTime(); List<String> s=b.stream().filter(x->x.contains("1")).collect(Collectors.toList());
        long t3=System.nanoTime();
        System.out.println("Loop:"+(t2-t1)+" Stream:"+(t3-t2));
    }
}
