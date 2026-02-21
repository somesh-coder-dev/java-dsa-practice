package BinaryTree_DS;

public class BuildTreePreorder {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }

    static class BinaryTree {
        static int idx = -1;
        
        public static Node buildTree_Preorder(int[] nodes) {
            /*preorder */
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree_Preorder(nodes);
            newNode.right = buildTree_Preorder(nodes);
            return newNode;
        }

        public static Node buildTree_Postorder(int[] nodes) {
            /*postorder */
            int postidx = nodes.length - 1;
            if (nodes[postidx]==-1) {
                return null;
            }
            Node newNode = new Node(nodes[postidx]);
            newNode.right = buildTree_Postorder(nodes);
            newNode.left = buildTree_Postorder(nodes);
            return newNode;
        }
    }

    public static void main(String[] args) {
        int nodes[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1,5 };
        BinaryTree tree = new BinaryTree();
        Node root =tree.buildTree_Postorder(nodes);
        System.out.println(root.data);
    }
}
