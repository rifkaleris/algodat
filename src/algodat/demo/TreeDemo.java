package algodat.demo;

import algodat.tree.BinarySearchTree;
import algodat.tree.BinaryTree;
import algodat.tree.HeapTree;

/** Demonstrates BinaryTree, BinarySearchTree (all delete cases) and HeapTree. */
public final class TreeDemo {
    private TreeDemo() {
    }

    public static void main(String[] args) {
        System.out.println("=== TREE DEMO ===");
        binaryTree();
        bst();
        heaps();
    }

    private static void binaryTree() {
        System.out.println("\n-- BinaryTree (level-order insert 1..7) --");
        BinaryTree tree = new BinaryTree();
        for (int i = 1; i <= 7; i++) {
            tree.insert(i);
        }
        tree.printTraversals();
        System.out.println("  size=" + tree.size() + ", height=" + tree.height());
    }

    private static void bst() {
        System.out.println("\n-- BinarySearchTree --");
        BinarySearchTree bst = new BinarySearchTree();
        for (int v : new int[] {50, 30, 70, 20, 40, 60, 80}) {
            bst.insert(v);
        }
        System.out.println("insert duplicate 40 accepted? " + bst.insert(40));
        bst.printTraversals();
        System.out.println("  search(60)=" + bst.search(60) + ", search(65)=" + bst.search(65)
                + ", min=" + bst.findMin() + ", max=" + bst.findMax());

        System.out.println("delete leaf 20       -> " + bst.delete(20) + "  inorder " + bst.inorder());
        System.out.println("delete 30 (1 child)  -> " + bst.delete(30) + "  inorder " + bst.inorder());
        System.out.println("delete 50 (2 children, root) -> " + bst.delete(50) + "  inorder " + bst.inorder());
        System.out.println("  new root = " + bst.getRoot() + ", preorder " + bst.preorder());
        System.out.println("delete 999 (absent)  -> " + bst.delete(999) + ", size=" + bst.size());
    }

    private static void heaps() {
        System.out.println("\n-- HeapTree --");
        HeapTree minHeap = HeapTree.minHeap();
        for (int v : new int[] {40, 10, 30, 5, 20, 15}) {
            minHeap.insert(v);
        }
        System.out.println("Min-Heap after inserts: " + minHeap + ", peek=" + minHeap.peek());
        minHeap.printTraversals();

        HeapTree maxHeap = HeapTree.maxHeap();
        maxHeap.buildHeap(new int[] {3, 9, 2, 1, 4, 5, 8, 7});
        System.out.println("Max-Heap via O(n) buildHeap: " + maxHeap);
        StringBuilder sb = new StringBuilder();
        while (!maxHeap.isEmpty()) {
            sb.append(maxHeap.extractRoot()).append(' ');
        }
        System.out.println("extractRoot repeatedly (heap sort, descending): " + sb.toString().trim());
        StringBuilder asc = new StringBuilder();
        while (!minHeap.isEmpty()) {
            asc.append(minHeap.extractRoot()).append(' ');
        }
        System.out.println("Min-Heap drained (ascending): " + asc.toString().trim());
    }
}
