import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree {

    public void inorder(TreeNode root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public void preorder(TreeNode root){
        if(root == null){
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public void postorder(TreeNode root){
        if(root== null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    public int height(TreeNode root) {
        if (root==null){
            return 0;
        }
        int leftheight = height(root.left);
        int rightheight= height(root.right);
        return Math.max(leftheight , rightheight) + 1;
    }

    public int countNodes(TreeNode root){
        if(root == null){
            return 0;
        }
         int x = countNodes(root.left);
        int y = countNodes(root.right);
        return x+y+1;
    }

    public int sumofNodes(TreeNode root){
        if (root== null){
            return 0;
        }
        int x = sumofNodes(root.right);
        int y = sumofNodes(root.left);
        return x + y + root.data;
    }

    public int countleafNode(TreeNode root){
        if(root == null){
            return 0;
        }
        if(root.left== null && root.right==null){
            return 1;
        }
        int x = countleafNode(root.right);
        int y = countleafNode(root.left);
        return x+y;
    }

    public int countinternalnode(TreeNode root){
        if(root==null){
            return 0;
        }
        if(root.left == null && root .right== null){
            return 0;
        }
          int x =  countinternalnode(root.left);
           int y = countinternalnode(root.right);
           return x+y+1;
    }

    public boolean search(TreeNode root , int key){
        if(root== null){
            return false;
        }
        if(root.data == key){
            return true;
        }
           boolean x  = search(root.left , key);
        boolean y = search(root.right, key);
        return x || y ;
    }

    public int maxnode(TreeNode root){
        if(root==null){
            return Integer.MIN_VALUE;    // because tree can contain neg values
        }
        int x = maxnode(root.left);
        int y = maxnode(root.right);
        int c = Math.max(x , y);
        return Math.max(c ,root.data);
    }

    public int minnode(TreeNode root){
        if(root==null){
            return Integer.MAX_VALUE;
        }
        int x =minnode(root.left);
        int y = minnode(root.right);
        int c = Math.min(x , y);
        return Math.min(c , root.data);
    }


    public void levelorder(TreeNode root ){
        if(root== null){
            return;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()){
            TreeNode temp = q.remove();
            System.out.print(temp.data + " ");

            if(temp.left!=null){
                q.add(temp.left);
            }
            if(temp.right!=null){
                q.add(temp.right);
            }
        }
    }
    int diameter =0;
    public int diameterofbinarytree(TreeNode root){
        height1(root);
        return diameter;

    }

    public int height1(TreeNode root){
        if(root==null){
            return 0;
        }

        int x = height1(root.left);
        int y = height1(root.right);

        diameter = Math.max(diameter, x+y);
        return Math.min(x,y)+1;
    }

    public  void mirror(TreeNode root){
        if(root== null){
            return;
        }

        TreeNode temp = root.left;
        root.left= root.right;
        root.right= temp;

        mirror(root.left);
        mirror(root.right);
    }

    public boolean sametree(TreeNode root1, TreeNode root2){
        if(root1 == null && root2 == null){
            return true;
        }
        if(root1 == null || root2==null){
            return false;
        }
        if(root1.data != root2.data){
            return false;
        }

     boolean x =    sametree(root1.left, root2.left);
      boolean y =   sametree(root1.right, root2.right);
      return x&&y;

    }
    public  boolean symmetric(TreeNode root){
        return mirror1(root.left , root.right);

    }

    public boolean mirror1(TreeNode left , TreeNode right){
        if(left== null && right == null){
            return true;
        }
        if(left == null || right==null){
            return false;
        }
        if(left.data != right.data){
            return false;
        }
        return mirror1(left.left, right.right) && mirror1(left.right, right.left);

    }






}
