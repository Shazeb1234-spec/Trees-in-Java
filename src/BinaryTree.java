public class BinaryTree {

    Node root;

    public BinaryTree() {
        root = null;
    }

    void insert(int data) {
        root = insertRec(root, data);
    }

    // function calling itself and inserts a new data in the binary search tree
    // Who on left is less than the tree and the right is more than the tree
    Node insertRec(Node root, int data) {

        if (root == null) {
            root = new Node(data);
            return root;
        }

        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }

        return root;

    }

    // For the Binary search tree it gives you the sorted list value
    void inOrderTraversal(Node node) {
        if (node != null) {
            inOrderTraversal(node.left);
            System.out.print(node.data + " ");
            inOrderTraversal(node.right);
        }
    }

    void printInOrder() {
        inOrderTraversal(root);

    }

    public static void main(String[] args) throws Exception {

        // Creating an object in Binary tree
        // Object in java means reference(reference is like a friend)
        BinaryTree tree = new BinaryTree();
        int[] elements = { 8, 67, 9, 14, 4, 5, 9, 21 };

        // Inserting elements in Binary Search tree
        for (int element : elements) {
            tree.insert(element);

        }

        System.out.println("In OrderTreversal Ascending Order");
        tree.printInOrder();
    }
}
