package algodat.tree;

import algodat.queue.LinkedQueue;
import java.util.ArrayList;
import java.util.List;

/**
 * General binary tree filled in level order (always the first free slot, so it stays complete),
 * with the four classic traversals.
 */
public class BinaryTree {
    protected TreeNode root;
    protected int size;

    public TreeNode getRoot() {
        return root;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    /** Level-order insert, O(n). Always returns {@code true}. */
    public boolean insert(int value) {
        TreeNode node = new TreeNode(value);
        size++;
        if (root == null) {
            root = node;
            return true;
        }
        LinkedQueue<TreeNode> queue = new LinkedQueue<>();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            TreeNode current = queue.dequeue();
            if (current.left == null) {
                current.left = node;
                return true;
            }
            queue.enqueue(current.left);
            if (current.right == null) {
                current.right = node;
                return true;
            }
            queue.enqueue(current.right);
        }
        return true;
    }

    /** Height in edges; an empty tree has height -1, a single node 0. */
    public int height() {
        return height(root);
    }

    private int height(TreeNode node) {
        return node == null ? -1 : 1 + Math.max(height(node.left), height(node.right));
    }

    public List<Integer> preorder() {
        List<Integer> out = new ArrayList<>();
        preorder(root, out);
        return out;
    }

    public List<Integer> inorder() {
        List<Integer> out = new ArrayList<>();
        inorder(root, out);
        return out;
    }

    public List<Integer> postorder() {
        List<Integer> out = new ArrayList<>();
        postorder(root, out);
        return out;
    }

    public List<Integer> levelOrder() {
        List<Integer> out = new ArrayList<>();
        if (root == null) {
            return out;
        }
        LinkedQueue<TreeNode> queue = new LinkedQueue<>();
        queue.enqueue(root);
        while (!queue.isEmpty()) {
            TreeNode current = queue.dequeue();
            out.add(current.data);
            if (current.left != null) {
                queue.enqueue(current.left);
            }
            if (current.right != null) {
                queue.enqueue(current.right);
            }
        }
        return out;
    }

    private void preorder(TreeNode node, List<Integer> out) {
        if (node != null) {
            out.add(node.data);
            preorder(node.left, out);
            preorder(node.right, out);
        }
    }

    private void inorder(TreeNode node, List<Integer> out) {
        if (node != null) {
            inorder(node.left, out);
            out.add(node.data);
            inorder(node.right, out);
        }
    }

    private void postorder(TreeNode node, List<Integer> out) {
        if (node != null) {
            postorder(node.left, out);
            postorder(node.right, out);
            out.add(node.data);
        }
    }

    public void printTraversals() {
        System.out.println("  Preorder   : " + preorder());
        System.out.println("  Inorder    : " + inorder());
        System.out.println("  Postorder  : " + postorder());
        System.out.println("  Level-order: " + levelOrder());
    }
}
