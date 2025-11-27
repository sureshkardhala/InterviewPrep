package BinarySearchTree;

public class BST{
    static class Node{
        int val;
        Node left;
        Node right;

        public  Node(int val){
            this.left=null;
            this.right=null;
            this.val=val;
        }
    }

    //Searching in binary tree way similar to inserting in a binary tree
    //root.val==target return true, else check root.val<target should go to RST
    //root.val>target go to LST
    //else return false;
    public static boolean searchInBST(Node root, int target){
        if(root == null) return false;

        if(root.val > target){
            return searchInBST(root.left, target);
        }else if(root.val<target){
            return searchInBST(root.right, target);
        }else{
            return true;
        }
    }

    //Deleting a node in BST
    //Search and delete
    //if node found, should follow this cases
    //Case 1: no child just return null
    //Case 2: single child and this child to its parent
    //Case 3: Find next Inorder successor(Right most left child and delete in order successor

    public static Node deleteNodeInBST(Node root, int val){
        if(root.val<val){
            root.right = deleteNodeInBST(root.right, val);
        }else if(root.val>val){
            root.left= deleteNodeInBST(root.left, val);
        }else{
            //case 1 : No child
            if(root.left==null && root.right==null){
                return null;
            }
            //case 2 : Any single child
            else if(root.right==null){
                return root.left;
            } else if(root.left==null){
                return root.right;
            }
            //case 3 : Have both left and right child
            else{
                Node ioS = inOrderSuccessor(root.right);
                root.val=ioS.val;
                root.right=deleteNodeInBST(root.right, ioS.val);
            }
        }
        return root;
    }

    public static Node inOrderSuccessor(Node root){
        while(root.left!=null){
            root=root.left;
        }
        return root;
    }


    public static Node buildBST(Node root, int val){
        if (root==null) return new Node(val);

        if(root.val<val){
            root.right = buildBST(root.right, val);
        }
        if(root.val>val){
            root.left=buildBST(root.left, val);
        }
        return root;
    }

    public static void inOrder(Node root){
        if(root==null) return;

        inOrder(root.left);
        System.out.print(root.val +" ");
        inOrder(root.right);
    }

    public static void main(String[] args) {
        int [] nodes = {3,2,1,4,5,6};
        System.out.println("Building Binary Search Tree");
        Node root=null;
        for(int val: nodes){
            System.out.print(val+" ");
            root=buildBST(root,val);
        }
        System.out.println();
        System.out.println("Inorder : ");
        inOrder(root);

        System.out.println();
        System.out.println("Search 7 in BST : "+ searchInBST(root,7));
        System.out.println();
        System.out.println("Search 4 in BST : "+ searchInBST(root, 4));

        System.out.println();
        System.out.println("Before deleting : ");
        inOrder(root);
        root=deleteNodeInBST(root, 3);
        System.out.println();
        System.out.println("After deleting : ");
        inOrder(root);
    }
}