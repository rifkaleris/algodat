package algodat.demo;

import algodat.graph.CycleDetection;
import algodat.graph.Dijkstra;
import algodat.graph.Edge;
import algodat.graph.Graph;
import algodat.graph.MST;
import algodat.linkedlist.CircularDoublyLinkedList;
import algodat.linkedlist.CircularSinglyLinkedList;
import algodat.linkedlist.DoubleNode;
import algodat.linkedlist.DoublyLinkedList;
import algodat.linkedlist.LinkedList;
import algodat.linkedlist.SinglyLinkedList;
import algodat.queue.CircularArrayQueue;
import algodat.queue.DoublyLinkedQueue;
import algodat.queue.LinkedQueue;
import algodat.queue.PriorityQueue;
import algodat.queue.Queue;
import algodat.sorting.BubbleSort;
import algodat.sorting.InsertionSort;
import algodat.sorting.MergeSort;
import algodat.sorting.QuickSort;
import algodat.sorting.SelectionSort;
import algodat.stack.InfixToPostfix;
import algodat.stack.LinkedStack;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Self-contained automated checks (no test framework needed): {@code java -cp out algodat.demo.SelfTest}.
 * Exits with status 1 if any check fails.
 */
public final class SelfTest {
    private static int passed;
    private static int failed;
    private static String module = "";
    private static final List<String> SUMMARY = new ArrayList<>();
    private static int moduleStartPassed;
    private static int moduleStartFailed;

    private SelfTest() {
    }

    public static void main(String[] args) {
        System.out.println("=== ALGODAT SELF TEST ===");
        begin("linkedlist");
        testLinkedLists();
        end();
        begin("sorting");
        testSorting();
        end();
        begin("stack");
        testStack();
        end();
        begin("queue");
        testQueues();
        end();
        begin("tree");
        testTrees();
        end();
        begin("graph");
        testGraphs();
        end();

        System.out.println("\nModule      Passed  Failed");
        SUMMARY.forEach(System.out::println);
        System.out.printf("%-10s %7d %7d%n", "TOTAL", passed, failed);
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void begin(String name) {
        module = name;
        moduleStartPassed = passed;
        moduleStartFailed = failed;
    }

    private static void end() {
        SUMMARY.add(String.format("%-10s %7d %7d", module, passed - moduleStartPassed, failed - moduleStartFailed));
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
        } else {
            failed++;
            System.out.println("  FAIL [" + module + "] " + name);
        }
    }

    private static boolean throwsException(Class<? extends Throwable> type, Runnable action) {
        try {
            action.run();
            return false;
        } catch (Throwable t) {
            return type.isInstance(t);
        }
    }

    // ---------------------------------------------------------------- linked lists
    private static boolean invariantsHold(LinkedList<?> list) {
        int n = list.getLength();
        if (n == 0) {
            return list.getHead() == null && list.getTail() == null;
        }
        boolean circularNext = list.getTail().next == list.getHead();
        boolean nullNext = list.getTail().next == null;
        boolean doubly = list.getHead() instanceof DoubleNode;
        boolean prevOk = true;
        if (doubly) {
            DoubleNode<?> head = (DoubleNode<?>) list.getHead();
            boolean circularPrev = head.prev == list.getTail();
            boolean nullPrev = head.prev == null;
            if (list instanceof CircularDoublyLinkedList) {
                prevOk = circularPrev && circularNext;
            } else {
                prevOk = nullPrev && nullNext;
            }
            // walk backwards from the tail and verify every prev link
            DoubleNode<?> cursor = (DoubleNode<?>) list.getTail();
            for (int i = 0; i < n - 1; i++) {
                cursor = cursor.prev;
                if (cursor == null || cursor.next == null) {
                    return false;
                }
            }
            prevOk = prevOk && cursor == list.getHead();
        } else if (list instanceof CircularSinglyLinkedList) {
            prevOk = circularNext;
        } else {
            prevOk = nullNext;
        }
        int count = 0;
        for (Object ignored : list) {
            count++;
        }
        return prevOk && count == n;
    }

    private static List<Supplier<LinkedList<Integer>>> listFactories() {
        List<Supplier<LinkedList<Integer>>> f = new ArrayList<>();
        f.add(SinglyLinkedList::new);
        f.add(CircularSinglyLinkedList::new);
        f.add(DoublyLinkedList::new);
        f.add(CircularDoublyLinkedList::new);
        return f;
    }

    private static void testLinkedLists() {
        String[] names = {"Singly", "CircularSingly", "Doubly", "CircularDoubly"};
        List<Supplier<LinkedList<Integer>>> factories = listFactories();
        for (int k = 0; k < factories.size(); k++) {
            String n = names[k];
            LinkedList<Integer> list = factories.get(k).get();
            check(n + " new list empty", list.isEmpty() && list.getLength() == 0 && invariantsHold(list));
            check(n + " removeFirst on empty throws", throwsException(java.util.NoSuchElementException.class, list::removeFirst));
            check(n + " removeLast on empty throws", throwsException(java.util.NoSuchElementException.class, list::removeLast));
            check(n + " get on empty throws", throwsException(IndexOutOfBoundsException.class, () -> list.get(0)));

            list.addLast(2);
            list.addFirst(1);
            list.addLast(4);
            list.insert(2, 3);
            list.insert(0, 0);
            list.insert(5, 5);
            check(n + " build order", list.toString().equals("[0, 1, 2, 3, 4, 5]") && invariantsHold(list));
            check(n + " get each index", list.get(0) == 0 && list.get(2) == 2 && list.get(5) == 5);
            list.set(3, 33);
            check(n + " set", list.get(3) == 33 && list.contains(33));
            check(n + " remove middle", list.remove(3) == 33 && list.toString().equals("[0, 1, 2, 4, 5]") && invariantsHold(list));
            check(n + " remove first idx", list.remove(0) == 0 && invariantsHold(list));
            check(n + " remove last idx", list.remove(list.getLength() - 1) == 5 && invariantsHold(list));
            check(n + " removeFirst/Last", list.removeFirst() == 1 && list.removeLast() == 4 && list.toString().equals("[2]") && invariantsHold(list));
            check(n + " single node invariants", list.getHead() == list.getTail());
            check(n + " insert bad index throws", throwsException(IndexOutOfBoundsException.class, () -> list.insert(5, 1)));
            check(n + " remove bad index throws", throwsException(IndexOutOfBoundsException.class, () -> list.remove(1)));
            list.removeLast();
            check(n + " back to empty", list.isEmpty() && invariantsHold(list));

            // randomized comparison against java.util.ArrayList
            Random rnd = new Random(42 + k);
            LinkedList<Integer> subject = factories.get(k).get();
            List<Integer> model = new ArrayList<>();
            boolean same = true;
            for (int step = 0; step < 2000 && same; step++) {
                int op = rnd.nextInt(7);
                int value = rnd.nextInt(1000);
                switch (op) {
                    case 0:
                        subject.addFirst(value);
                        model.add(0, value);
                        break;
                    case 1:
                        subject.addLast(value);
                        model.add(value);
                        break;
                    case 2: {
                        int idx = rnd.nextInt(model.size() + 1);
                        subject.insert(idx, value);
                        model.add(idx, value);
                        break;
                    }
                    case 3:
                        if (!model.isEmpty()) {
                            same = subject.removeFirst().equals(model.remove(0));
                        }
                        break;
                    case 4:
                        if (!model.isEmpty()) {
                            same = subject.removeLast().equals(model.remove(model.size() - 1));
                        }
                        break;
                    case 5:
                        if (!model.isEmpty()) {
                            int idx = rnd.nextInt(model.size());
                            same = subject.remove(idx).equals(model.remove(idx));
                        }
                        break;
                    default:
                        if (!model.isEmpty()) {
                            int idx = rnd.nextInt(model.size());
                            subject.set(idx, value);
                            model.set(idx, value);
                            same = subject.get(idx).equals(value);
                        }
                        break;
                }
                same = same && subject.getLength() == model.size() && invariantsHold(subject);
            }
            check(n + " 2000 random ops match ArrayList + invariants", same && subject.toString().equals(model.toString()));
        }
    }

    // ---------------------------------------------------------------- sorting
    private static void testSorting() {
        String[] listNames = {"Singly", "CircularSingly", "Doubly", "CircularDoubly"};
        String[] sortNames = {"Bubble", "Selection", "Insertion", "Merge", "Quick"};
        List<Consumer<LinkedList<Integer>>> sorts = List.of(
                BubbleSort::sort, SelectionSort::sort, InsertionSort::sort, MergeSort::sort, QuickSort::sort);
        List<Supplier<LinkedList<Integer>>> factories = listFactories();
        Random rnd = new Random(7);
        for (int s = 0; s < sorts.size(); s++) {
            for (int f = 0; f < factories.size(); f++) {
                boolean ok = true;
                for (int trial = 0; trial < 60 && ok; trial++) {
                    int size = trial < 6 ? trial : rnd.nextInt(80);
                    Integer[] values = new Integer[size];
                    for (int i = 0; i < size; i++) {
                        values[i] = rnd.nextInt(trial % 3 == 0 ? 5 : 200) - 20;   // many duplicates on some trials
                    }
                    LinkedList<Integer> list = factories.get(f).get();
                    for (Integer v : values) {
                        list.addLast(v);
                    }
                    sorts.get(s).accept(list);
                    Integer[] expected = values.clone();
                    Arrays.sort(expected);
                    ok = list.toString().equals(Arrays.toString(expected)) && invariantsHold(list);
                }
                check(sortNames[s] + "Sort on " + listNames[f] + " (60 random trials incl. empty/dups)", ok);
            }
        }
        // stability check using pairs encoded as strings compared by first char only
        LinkedList<Stable> stable = new SinglyLinkedList<>();
        stable.addLast(new Stable('b', 1));
        stable.addLast(new Stable('a', 2));
        stable.addLast(new Stable('b', 3));
        stable.addLast(new Stable('a', 4));
        MergeSort.sort(stable);
        check("MergeSort stable", stable.toString().equals("[a2, a4, b1, b3]"));
        LinkedList<Stable> stable2 = new SinglyLinkedList<>();
        stable2.addLast(new Stable('b', 1));
        stable2.addLast(new Stable('a', 2));
        stable2.addLast(new Stable('b', 3));
        stable2.addLast(new Stable('a', 4));
        InsertionSort.sort(stable2);
        check("InsertionSort stable", stable2.toString().equals("[a2, a4, b1, b3]"));
    }

    private static final class Stable implements Comparable<Stable> {
        private final char key;
        private final int tag;

        Stable(char key, int tag) {
            this.key = key;
            this.tag = tag;
        }

        @Override
        public int compareTo(Stable o) {
            return Character.compare(key, o.key);
        }

        @Override
        public String toString() {
            return "" + key + tag;
        }
    }

    // ---------------------------------------------------------------- stack
    private static void testStack() {
        LinkedStack<Integer> stack = new LinkedStack<>();
        check("stack starts empty", stack.isEmpty() && stack.size() == 0);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        check("stack LIFO", stack.peek() == 3 && stack.pop() == 3 && stack.pop() == 2 && stack.size() == 1);
        stack.pop();
        check("pop on empty throws", throwsException(java.util.EmptyStackException.class, stack::pop));
        check("peek on empty throws", throwsException(java.util.EmptyStackException.class, stack::peek));

        String[][] cases = {
            {"A+B*C", "ABC*+"}, {"(A+B)*C", "AB+C*"}, {"A*(B+C)/D", "ABC+*D/"}, {"A^B^C", "ABC^^"},
            {"A-B-C", "AB-C-"}, {"a + b * ( c - d )", "abcd-*+"}, {"A", "A"}, {"((A))", "A"}, {"", ""}
        };
        for (String[] c : cases) {
            check("infix " + c[0], InfixToPostfix.convert(c[0]).equals(c[1]));
        }
        check("mismatched ( throws", throwsException(IllegalArgumentException.class, () -> InfixToPostfix.convert("(A+B")));
        check("mismatched ) throws", throwsException(IllegalArgumentException.class, () -> InfixToPostfix.convert("A+B)")));
        check("illegal char throws", throwsException(IllegalArgumentException.class, () -> InfixToPostfix.convert("A$B")));
        check("evaluate (2+3)*4-5 = 15", InfixToPostfix.evaluate(InfixToPostfix.convert("(2+3)*4-5")) == 15);
        check("evaluate 2^3^2 = 512", InfixToPostfix.evaluate(InfixToPostfix.convert("2^3^2")) == 512);
        check("evaluate 9-3-2 = 4", InfixToPostfix.evaluate(InfixToPostfix.convert("9-3-2")) == 4);
        check("evaluate malformed throws", throwsException(IllegalArgumentException.class, () -> InfixToPostfix.evaluate("2+")));
    }

    // ---------------------------------------------------------------- queue
    private static void testQueues() {
        List<Queue<Integer>> queues = new ArrayList<>();
        queues.add(new LinkedQueue<>());
        queues.add(new DoublyLinkedQueue<>());
        queues.add(new CircularArrayQueue<>(64));
        String[] names = {"LinkedQueue", "DoublyLinkedQueue", "CircularArrayQueue"};
        for (int i = 0; i < queues.size(); i++) {
            Queue<Integer> q = queues.get(i);
            check(names[i] + " empty dequeue throws", throwsException(java.util.NoSuchElementException.class, q::dequeue));
            check(names[i] + " empty peek throws", throwsException(java.util.NoSuchElementException.class, q::peek));
            Random rnd = new Random(5);
            java.util.ArrayDeque<Integer> model = new java.util.ArrayDeque<>();
            boolean ok = true;
            for (int step = 0; step < 3000 && ok; step++) {
                if (rnd.nextBoolean() && model.size() < 60) {
                    int v = rnd.nextInt(100);
                    q.enqueue(v);
                    model.addLast(v);
                } else if (!model.isEmpty()) {
                    ok = q.peek().equals(model.peekFirst()) && q.dequeue().equals(model.pollFirst());
                }
                ok = ok && q.size() == model.size() && q.isEmpty() == model.isEmpty();
            }
            check(names[i] + " 3000 random ops match ArrayDeque (FIFO)", ok);
        }
        CircularArrayQueue<Integer> small = new CircularArrayQueue<>(2);
        small.enqueue(1);
        small.enqueue(2);
        check("CircularArrayQueue full throws", small.isFull() && throwsException(IllegalStateException.class, () -> small.enqueue(3)));
        small.dequeue();
        small.enqueue(3);
        check("CircularArrayQueue wrap-around", small.toString().equals("[2, 3]"));
        check("CircularArrayQueue bad capacity", throwsException(IllegalArgumentException.class, () -> new CircularArrayQueue<Integer>(0)));

        PriorityQueue<String> pq = new PriorityQueue<>();
        pq.enqueue("c1", 3);
        pq.enqueue("a", 1);
        pq.enqueue("c2", 3);
        pq.enqueue("b", 2);
        check("PriorityQueue peek", pq.peek().equals("a") && pq.size() == 4);
        check("PriorityQueue order + FIFO among ties",
                pq.dequeue().equals("a") && pq.dequeue().equals("b") && pq.dequeue().equals("c1") && pq.dequeue().equals("c2") && pq.isEmpty());
        check("PriorityQueue empty throws", throwsException(java.util.NoSuchElementException.class, pq::dequeue));
        check("palindrome yes", QueueDemo.isPalindrome("A man, a plan, a canal: Panama"));
        check("palindrome no", !QueueDemo.isPalindrome("palindrome"));
    }

    // ---------------------------------------------------------------- trees
    private static void testTrees() {
        algodat.tree.BinaryTree bt = new algodat.tree.BinaryTree();
        for (int i = 1; i <= 7; i++) {
            bt.insert(i);
        }
        check("BinaryTree preorder", bt.preorder().equals(List.of(1, 2, 4, 5, 3, 6, 7)));
        check("BinaryTree inorder", bt.inorder().equals(List.of(4, 2, 5, 1, 6, 3, 7)));
        check("BinaryTree postorder", bt.postorder().equals(List.of(4, 5, 2, 6, 7, 3, 1)));
        check("BinaryTree level-order = insert order", bt.levelOrder().equals(List.of(1, 2, 3, 4, 5, 6, 7)));
        check("BinaryTree height/size", bt.height() == 2 && bt.size() == 7);
        check("empty BinaryTree", new algodat.tree.BinaryTree().height() == -1 && new algodat.tree.BinaryTree().levelOrder().isEmpty());

        Random rnd = new Random(99);
        algodat.tree.BinarySearchTree bst = new algodat.tree.BinarySearchTree();
        TreeSet<Integer> model = new TreeSet<>();
        boolean ok = true;
        for (int step = 0; step < 4000 && ok; step++) {
            int v = rnd.nextInt(300);
            int op = rnd.nextInt(3);
            if (op == 0) {
                ok = bst.insert(v) == model.add(v);
            } else if (op == 1) {
                ok = bst.delete(v) == model.remove(v);
            } else {
                ok = bst.search(v) == model.contains(v);
            }
            ok = ok && bst.size() == model.size() && bst.inorder().equals(new ArrayList<>(model));
            if (ok && !model.isEmpty()) {
                ok = bst.findMin() == model.first() && bst.findMax() == model.last();
            }
        }
        check("BST 4000 random insert/delete/search ops match TreeSet", ok);
        algodat.tree.BinarySearchTree empty = new algodat.tree.BinarySearchTree();
        check("BST empty findMin throws", throwsException(java.util.NoSuchElementException.class, empty::findMin));
        check("BST delete absent", !empty.delete(5));
        algodat.tree.BinarySearchTree d = new algodat.tree.BinarySearchTree();
        for (int v : new int[] {50, 30, 70, 20, 40, 60, 80}) {
            d.insert(v);
        }
        d.delete(20);
        check("BST delete leaf", d.inorder().equals(List.of(30, 40, 50, 60, 70, 80)));
        d.delete(30);
        check("BST delete one child", d.preorder().equals(List.of(50, 40, 70, 60, 80)));
        d.delete(50);
        check("BST delete two children (root)", d.getRoot().data == 60 && d.inorder().equals(List.of(40, 60, 70, 80)));

        for (boolean min : new boolean[] {true, false}) {
            String label = min ? "MinHeap" : "MaxHeap";
            algodat.tree.HeapTree heap = new algodat.tree.HeapTree(min);
            List<Integer> values = new ArrayList<>();
            for (int i = 0; i < 500; i++) {
                values.add(rnd.nextInt(1000));
            }
            for (int v : values) {
                heap.insert(v);
            }
            check(label + " grows past initial capacity", heap.size() == 500);
            List<Integer> sorted = new ArrayList<>(values);
            Collections.sort(sorted);
            if (!min) {
                Collections.reverse(sorted);
            }
            List<Integer> drained = new ArrayList<>();
            while (!heap.isEmpty()) {
                check(label + " peek==extract", heap.peek() == (int) sorted.get(drained.size()));
                drained.add(heap.extractRoot());
            }
            check(label + " extractRoot drains in order", drained.equals(sorted));

            algodat.tree.HeapTree built = new algodat.tree.HeapTree(min);
            int[] raw = values.stream().mapToInt(Integer::intValue).toArray();
            built.buildHeap(raw);
            boolean property = true;
            int[] arr = built.toArray();
            for (int i = 1; i < arr.length; i++) {
                int parent = arr[(i - 1) / 2];
                property = property && (min ? parent <= arr[i] : parent >= arr[i]);
            }
            check(label + " buildHeap satisfies heap property", property && built.size() == raw.length);
            List<Integer> out = new ArrayList<>();
            while (!built.isEmpty()) {
                out.add(built.extractRoot());
            }
            check(label + " buildHeap then drain sorted", out.equals(sorted));
            check(label + " extract on empty throws", throwsException(java.util.NoSuchElementException.class, built::extractRoot));
        }
        algodat.tree.HeapTree h = algodat.tree.HeapTree.minHeap();
        for (int v : new int[] {40, 10, 30, 5, 20, 15}) {
            h.insert(v);
        }
        check("Heap traversals", h.levelOrder().equals(List.of(5, 10, 15, 40, 20, 30))
                && h.preorder().equals(List.of(5, 10, 40, 20, 15, 30))
                && h.inorder().equals(List.of(40, 10, 20, 5, 30, 15))
                && h.postorder().equals(List.of(40, 20, 10, 30, 15, 5)));
    }

    // ---------------------------------------------------------------- graphs
    private static void testGraphs() {
        check("weighted rejects addEdge(u,v)", throwsException(IllegalStateException.class, () -> new Graph(2, false, true).addEdge(0, 1)));
        check("unweighted rejects addEdge(u,v,w)", throwsException(IllegalStateException.class, () -> new Graph(2, true, false).addEdge(0, 1, 3)));
        check("bad vertex rejected", throwsException(IllegalArgumentException.class, () -> new Graph(2, true, false).addEdge(0, 2)));
        Graph u = new Graph(3, false, false);
        u.addEdge(0, 1);
        u.addEdge(1, 2);
        check("undirected: unique edge list + both adjacencies",
                u.getEdgeCount() == 2 && u.getAdjacent(1).size() == 2 && u.getAdjacent(0).size() == 1);
        Graph dg = new Graph(3, true, true);
        dg.addEdge(0, 1, 5);
        check("directed: one adjacency entry, weight kept", dg.getAdjacent(0).size() == 1 && dg.getAdjacent(1).isEmpty()
                && dg.getEdges().get(0).getWeight() == 5);

        // cycle detection
        Graph dag = new Graph(4, true, false);
        dag.addEdge(0, 1);
        dag.addEdge(0, 2);
        dag.addEdge(1, 3);
        dag.addEdge(2, 3);
        check("DAG diamond has no cycle", !CycleDetection.hasCycle(dag));
        dag.addEdge(3, 0);
        check("DAG + back edge has cycle", CycleDetection.hasCycle(dag));
        Graph dloop = new Graph(2, true, false);
        dloop.addEdge(1, 1);
        check("directed self-loop is a cycle", CycleDetection.hasCycle(dloop));
        Graph ut = new Graph(5, false, false);
        ut.addEdge(0, 1);
        ut.addEdge(1, 2);
        ut.addEdge(3, 4);
        check("undirected forest has no cycle", !CycleDetection.hasCycle(ut));
        ut.addEdge(2, 0);
        check("undirected triangle has cycle", CycleDetection.hasCycle(ut));
        Graph par = new Graph(2, false, false);
        par.addEdge(0, 1);
        check("single undirected edge is not a cycle", !CycleDetection.hasCycle(par));
        par.addEdge(1, 0);
        check("undirected parallel edge is a cycle", CycleDetection.hasCycle(par));
        Graph sl = new Graph(1, false, false);
        sl.addEdge(0, 0);
        check("undirected self-loop is a cycle", CycleDetection.hasCycle(sl));
        check("empty graph has no cycle", !CycleDetection.hasCycle(new Graph(0, true, false)));

        // Kruskal == Prim on random connected graphs; MST has V-1 edges and connects everything
        Random rnd = new Random(2024);
        boolean mstOk = true;
        for (int trial = 0; trial < 200 && mstOk; trial++) {
            int n = 2 + rnd.nextInt(12);
            Graph g = new Graph(n, false, true);
            for (int v = 1; v < n; v++) {
                g.addEdge(rnd.nextInt(v), v, 1 + rnd.nextInt(20));   // guarantees connectivity
            }
            int extra = rnd.nextInt(2 * n);
            for (int e = 0; e < extra; e++) {
                g.addEdge(rnd.nextInt(n), rnd.nextInt(n), 1 + rnd.nextInt(20));   // incl. loops/parallels
            }
            List<Edge> k = MST.kruskal(g);
            List<Edge> p = MST.prim(g);
            mstOk = k.size() == n - 1 && p.size() == n - 1 && MST.totalWeight(k) == MST.totalWeight(p)
                    && MST.totalWeight(k) == bruteForceMstWeight(g);
        }
        check("Kruskal == Prim == reference on 200 random connected graphs", mstOk);
        Graph disc = new Graph(4, false, true);
        disc.addEdge(0, 1, 3);
        disc.addEdge(2, 3, 4);
        check("MST on disconnected graph yields a forest", MST.kruskal(disc).size() == 2 && MST.totalWeight(MST.prim(disc)) == 7);
        check("MST rejects directed graph", throwsException(IllegalArgumentException.class, () -> MST.kruskal(new Graph(2, true, true))));
        check("MST rejects unweighted graph", throwsException(IllegalArgumentException.class, () -> MST.prim(new Graph(2, false, false))));

        // Dijkstra vs Bellman-Ford on random graphs
        boolean dijOk = true;
        for (int trial = 0; trial < 200 && dijOk; trial++) {
            int n = 1 + rnd.nextInt(12);
            boolean directed = rnd.nextBoolean();
            Graph g = new Graph(n, directed, true);
            int m = rnd.nextInt(3 * n);
            for (int e = 0; e < m; e++) {
                g.addEdge(rnd.nextInt(n), rnd.nextInt(n), rnd.nextInt(15));   // zero weights allowed
            }
            int src = rnd.nextInt(n);
            Dijkstra.Result r = Dijkstra.shortestPaths(g, src);
            long[] ref = bellmanFord(g, src);
            for (int v = 0; v < n && dijOk; v++) {
                dijOk = r.distanceTo(v) == ref[v];
                if (dijOk && r.isReachable(v)) {
                    List<Integer> path = r.pathTo(v);
                    dijOk = path.get(0) == src && path.get(path.size() - 1) == v && pathCost(g, path) == ref[v];
                } else if (dijOk) {
                    dijOk = r.pathTo(v).isEmpty();
                }
            }
        }
        check("Dijkstra distances and paths match Bellman-Ford on 200 random graphs", dijOk);
        Graph neg = new Graph(2, true, true);
        neg.addEdge(0, 1, -1);
        check("Dijkstra rejects negative weight", throwsException(IllegalArgumentException.class, () -> Dijkstra.shortestPaths(neg, 0)));
        check("Dijkstra rejects bad source", throwsException(IllegalArgumentException.class, () -> Dijkstra.shortestPaths(new Graph(2, true, true), 5)));
    }

    private static int bruteForceMstWeight(Graph g) {
        // reference: simple Kruskal with a naive label-merging union-find
        int n = g.getVertexCount();
        int[] label = new int[n];
        for (int i = 0; i < n; i++) {
            label[i] = i;
        }
        List<Edge> edges = new ArrayList<>(g.getEdges());
        edges.sort((a, b) -> Integer.compare(a.getWeight(), b.getWeight()));
        int total = 0;
        for (Edge e : edges) {
            int a = label[e.getSource()];
            int b = label[e.getDestination()];
            if (a != b) {
                total += e.getWeight();
                for (int i = 0; i < n; i++) {
                    if (label[i] == b) {
                        label[i] = a;
                    }
                }
            }
        }
        return total;
    }

    private static long[] bellmanFord(Graph g, int src) {
        int n = g.getVertexCount();
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[src] = 0;
        for (int round = 0; round < n; round++) {
            for (Edge e : g.getEdges()) {
                relax(dist, e.getSource(), e.getDestination(), e.getWeight());
                if (!g.isDirected()) {
                    relax(dist, e.getDestination(), e.getSource(), e.getWeight());
                }
            }
        }
        return dist;
    }

    private static void relax(long[] dist, int u, int v, int w) {
        if (dist[u] != Long.MAX_VALUE && dist[u] + w < dist[v]) {
            dist[v] = dist[u] + w;
        }
    }

    private static long pathCost(Graph g, List<Integer> path) {
        long total = 0;
        for (int i = 0; i + 1 < path.size(); i++) {
            int a = path.get(i);
            int b = path.get(i + 1);
            int best = Integer.MAX_VALUE;
            for (Edge e : g.getAdjacent(a)) {
                if (e.getDestination() == b) {
                    best = Math.min(best, e.getWeight());
                }
            }
            total += best;
        }
        return total;
    }
}
