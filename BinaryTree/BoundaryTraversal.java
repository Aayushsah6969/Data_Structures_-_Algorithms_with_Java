
import java.util.*;

public class BoundaryTraversal {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    static class Solution {

        ArrayList<Integer> boundaryTraversal(Node root) {

            ArrayList<Integer> ans = new ArrayList<>();

            if (root == null) {
                return ans;
            }

            // Add root if it is not a leaf
            if (!isLeaf(root)) {
                ans.add(root.data);
            }

            // 1. Left boundary
            Node curr = root.left;

            while (curr != null) {

                if (!isLeaf(curr)) {
                    ans.add(curr.data);
                }

                if (curr.left != null) {
                    curr = curr.left;
                } else {
                    curr = curr.right;
                }
            }

            // 2. Leaf nodes
            addLeaves(root, ans);

            // 3. Right boundary
            curr = root.right;

            ArrayList<Integer> temp = new ArrayList<>();

            while (curr != null) {

                if (!isLeaf(curr)) {
                    temp.add(curr.data);
                }

                if (curr.right != null) {
                    curr = curr.right;
                } else {
                    curr = curr.left;
                }
            }

            // Reverse right boundary
            for (int i = temp.size() - 1; i >= 0; i--) {
                ans.add(temp.get(i));
            }

            return ans;
        }

        boolean isLeaf(Node root) {
            return root.left == null && root.right == null;
        }

        void addLeaves(Node root, ArrayList<Integer> ans) {

            if (root == null) {
                return;
            }

            if (isLeaf(root)) {
                ans.add(root.data);
                return;
            }

            addLeaves(root.left, ans);
            addLeaves(root.right, ans);
        }
    }

    public static void main(String[] args) {

        /*
                   1
                 /   \
                2     3
               / \   / \
              4   5 6   7
                 / \
                8   9
        */

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        root.left.right.left = new Node(8);
        root.left.right.right = new Node(9);

        Solution sol = new Solution();

        ArrayList<Integer> result = sol.boundaryTraversal(root);

        System.out.println("Boundary Traversal: " + result);
    }
}
