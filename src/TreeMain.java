public class TreeMain {
    public static void main(String[] args) {

        TreeNode root = new TreeNode(10);
        root.left= new TreeNode(20);
        root.right= new TreeNode(30);
        root.left.left= new TreeNode(40);
        root.left.right= new TreeNode(50);

        BinaryTree bt = new BinaryTree();
        bt.inorder(root);
        System.out.println();
        bt.preorder(root);
        System.out.println();
        bt.postorder(root);
        System.out.println();
        System.out.println(bt.height(root));
        System.out.println(bt.countNodes(root));
        System.out.println(bt.sumofNodes(root));
        System.out.println(bt.countleafNode(root));
        System.out.println(bt.countinternalnode(root));
        System.out.println(bt.search(root , 50));
        System.out.println(bt.maxnode(root));
        System.out.println(bt.minnode(root));
        bt.levelorder(root);
        System.out.println(bt.diameterofbinarytree(root));
        bt.inorder(root);
        bt.mirror(root);
        System.out.println();
        bt.inorder(root);

    }
}
//               10
//              /  \
//             20   30
//            / \
//           40  50