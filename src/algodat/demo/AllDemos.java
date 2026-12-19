package algodat.demo;

/** Runs every demo sequentially: {@code java -cp out algodat.demo.AllDemos}. */
public final class AllDemos {
    private AllDemos() {
    }

    public static void main(String[] args) {
        String line = "=".repeat(60);
        System.out.println(line + "\n  ALGODAT - Algorithms & Data Structures Library\n" + line);
        LinkedListDemo.main(args);
        System.out.println();
        SortingDemo.main(args);
        System.out.println();
        StackDemo.main(args);
        System.out.println();
        QueueDemo.main(args);
        System.out.println();
        TreeDemo.main(args);
        System.out.println();
        GraphDemo.main(args);
        System.out.println();
        OopDemo.main(args);
        System.out.println("\n" + line + "\n  All demos finished.\n" + line);
    }
}
