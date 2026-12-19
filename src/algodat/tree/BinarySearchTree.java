package algodat.tree;

import java.util.NoSuchElementException;

/**
 * Binary search tree of distinct {@code int} values (duplicates are rejected).
 * Operations are O(h): O(log n) when balanced, O(n) when degenerate.
 */
public class BinarySearchTree extends BinaryTree {

    /** Returns {@code false} (and changes nothing) if the value is already present. */
    @Override
    public boolean insert(int value) {
        if (root == null) {
            root = new TreeNode(value);
            size++;
            return true;
        }
        TreeNode current = root;
        while (true) {
            if (value == current.data) {
                return false;
            }
            if (value < current.data) {
                if (current.left == null) {
                    current.left = new TreeNode(value);
                    size++;
                    return true;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new TreeNode(value);
                    size++;
                    return true;
                }
                current = current.right;
            }
        }
    }

    public boolean search(int value) {
        TreeNode current = root;
        while (current != null) {
            if (value == current.data) {
                return true;
            }
            current = value < current.data ? current.left : current.right;
        }
        return false;
    }

    public int findMin() {
        if (root == null) {
            throw new NoSuchElementException("Tree is empty");
        }
        return minNode(root).data;
    }

    public int findMax() {
        if (root == null) {
            throw new NoSuchElementException("Tree is empty");
        }
        TreeNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    /** Deletes a leaf, a node with one child, or a node with two children. Returns whether it was found. */
    public boolean delete(int value) {
        if (!search(value)) {
            return false;
        }
        root = delete(root, value);
        size--;
        return true;
    }

    private TreeNode delete(TreeNode node, int value) {
        if (node == null) {
            return null;
        }
        if (value < node.data) {
            node.left = delete(node.left, value);
        } else if (value > node.data) {
            node.right = delete(node.right, value);
        } else {
            if (node.left == null) {      // leaf or only a right child
                return node.right;
            }
            if (node.right == null) {     // only a left child
                return node.left;
            }
            TreeNode successor = minNode(node.right);   // two children: copy in-order successor
            node.data = successor.data;
            node.right = delete(node.right, successor.data);
        }
        return node;
    }

    private TreeNode minNode(TreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }
}
