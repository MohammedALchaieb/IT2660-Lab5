public class Main {
    public static void main(String[] args) {
        BST<Integer> lab5Tree = new BST<>();

        int[] data = {13, 22, 36, 5, 48, 17, 39, 2, 26, 40, 29, 34, 10};
        for (int x : data) lab5Tree.insert(x);

        lab5Tree.delete(17);

        System.out.print("Inorder:   ");
        lab5Tree.inorder();
        System.out.println();

        System.out.print("Postorder: ");
        lab5Tree.postorder();
        System.out.println();

        System.out.print("Preorder:  ");
        lab5Tree.preorder();
        System.out.println();

        System.out.println("Search 36: " + lab5Tree.search(36));

        System.out.println("Search 37: " + lab5Tree.search(37));

        System.out.print("Path to 2:  ");
        printPath(lab5Tree.path(2));

        System.out.print("Path to 34: ");
        printPath(lab5Tree.path(34));
    }

    private static void printPath(java.util.ArrayList<BST.TreeNode<Integer>> nodes) {
        System.out.print("[");
        for (int i = 0; i < nodes.size(); i++) {
            System.out.print(nodes.get(i).element);
            if (i < nodes.size() - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
