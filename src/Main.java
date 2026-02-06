import java.util.stream.IntStream;
import java.lang.Runnable;

public class Main implements Runnable {
    private String name;

    public Main(String name) {
        this.name = name;

    }
    static void main () {
        /*
        LazyInitializedSingleton lis1 = LazyInitializedSingleton.getInstance();
        LazyInitializedSingleton lis2 = LazyInitializedSingleton.getInstance();
        System.out.println(lis1.hashCode());
        System.out.println(lis2.hashCode());

        main m1 = new main();
        main m2 = new main();
            System.out.println(m1.hashCode());
            System.out.println(m2.hashCode());
         */
        IntStream.range(0, 10).forEach((i) -> new Thread(
                new Main ("Thread" + i)
        ).start());
    }

    public String getName() {
        return this.name;
    }


    @Override
    public void run() {
        LazyInitializedSingleton ls = LazyInitializedSingleton.getInstance();
        System.out.printf("Hello World %s%n", this.getName());
        System.out.println("    " + ls.hashCode());
    }

}