package algodat.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Binary heap stored in a dynamically growing {@code int[]}; configurable as Min-Heap or Max-Heap.
 * Children of index i are 2i+1 and 2i+2.
 */
public class HeapTree {
    private int[] data = new int[8];
    private int size;
    private final boolean minHeap;

    public HeapTree(boolean minHeap) {
        this.minHeap = minHeap;
    }

    public static HeapTree minHeap() {
        return new HeapTree(true);
    }

    public static HeapTree maxHeap() {
        return new HeapTree(false);
    }

    public boolean isMinHeap() {
        return minHeap;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    /** O(log n) amortized. */
    public void insert(int value) {
        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
        data[size] = value;
        siftUp(size);
        size++;
    }

    /** O(1). */
    public int peek() {
        if (size == 0) {
            throw new NoSuchElementException("Heap is empty");
        }
        return data[0];
    }

    /** Removes and returns the min (Min-Heap) or max (Max-Heap). O(log n). */
    public int extractRoot() {
        if (size == 0) {
            throw new NoSuchElementException("Heap is empty");
        }
        int root = data[0];
        size--;
        data[0] = data[size];
        if (size > 0) {
            siftDown(0);
        }
        return root;
    }

    /** Replaces the heap's contents with {@code values} using bottom-up heapify, O(n). */
    public void buildHeap(int[] values) {
        data = Arrays.copyOf(values, Math.max(8, values.length));
        size = values.length;
        for (int i = size / 2 - 1; i >= 0; i--) {
            siftDown(i);
        }
    }

    private boolean before(int a, int b) {
        return minHeap ? a < b : a > b;
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (!before(data[index], data[parent])) {
                break;
            }
            swap(index, parent);
            index = parent;
        }
    }

    private void siftDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = left + 1;
            int best = index;
            if (left < size && before(data[left], data[best])) {
                best = left;
            }
            if (right < size && before(data[right], data[best])) {
                best = right;
            }
            if (best == index) {
                return;
            }
            swap(index, best);
            index = best;
        }
    }

    private void swap(int i, int j) {
        int tmp = data[i];
        data[i] = data[j];
        data[j] = tmp;
    }

    /** Snapshot of the heap's array layout (which is also its level-order). */
    public int[] toArray() {
        return Arrays.copyOf(data, size);
    }

    public List<Integer> preorder() {
        List<Integer> out = new ArrayList<>();
        preorder(0, out);
        return out;
    }

    public List<Integer> inorder() {
        List<Integer> out = new ArrayList<>();
        inorder(0, out);
        return out;
    }

    public List<Integer> postorder() {
        List<Integer> out = new ArrayList<>();
        postorder(0, out);
        return out;
    }

    public List<Integer> levelOrder() {
        List<Integer> out = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            out.add(data[i]);
        }
        return out;
    }

    private void preorder(int i, List<Integer> out) {
        if (i < size) {
            out.add(data[i]);
            preorder(2 * i + 1, out);
            preorder(2 * i + 2, out);
        }
    }

    private void inorder(int i, List<Integer> out) {
        if (i < size) {
            inorder(2 * i + 1, out);
            out.add(data[i]);
            inorder(2 * i + 2, out);
        }
    }

    private void postorder(int i, List<Integer> out) {
        if (i < size) {
            postorder(2 * i + 1, out);
            postorder(2 * i + 2, out);
            out.add(data[i]);
        }
    }

    public void printTraversals() {
        System.out.println("  Preorder   : " + preorder());
        System.out.println("  Inorder    : " + inorder());
        System.out.println("  Postorder  : " + postorder());
        System.out.println("  Level-order: " + levelOrder());
    }

    @Override
    public String toString() {
        return (minHeap ? "MinHeap" : "MaxHeap") + Arrays.toString(toArray());
    }
}
