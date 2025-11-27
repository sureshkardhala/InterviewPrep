import java.util.*;
public class BinaryTree {
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }

    static class BTreeInfo{
        public int diam;
        public int height;

        public BTreeInfo(int diam, int height){
            this.diam=diam;
            this.height=height;
        }
    }


    static  class BTree{
        public static int idx=-1;

        public static Node buildTree(int[] nodes) {
            idx = -1; // reset for this build
            return build(nodes);
        }

        private static Node build(int[] nodes) {
            idx++;
            if (nodes[idx] == -1) return null;

            Node root = new Node(nodes[idx]);
            root.left = build(nodes);
            root.right = build(nodes);
            return root;
        }

        //post order traversal
        public void postOrder(Node root){
            if(root == null) return;
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data+" ");
        }

        //Inorder traversal
        public void inOrder(Node root){
            if(root == null) return;
            inOrder(root.left);
            System.out.print(root.data+" ");
            inOrder(root.right);
        }

        //pre order traversal
        public void preOrder(Node root){
            if(root == null) return;
            System.out.print(root.data+" ");
            preOrder(root.left);
            preOrder(root.right);
        }

        //Level order traversal
        public void levelOrder(Node root){
            Queue<Node> queue = new LinkedList<>();
            queue.add(root);
            queue.add(null);
            while(!queue.isEmpty()){
                Node currNode = queue.remove();
                if(currNode==null){
                    if(queue.isEmpty()){
                        break;
                    }else{
                        queue.add(null);
                    }
                    System.out.println();
                }else{
                    System.out.print(currNode.data+" ");
                    if(currNode.left!=null) queue.add(currNode.left);
                    if(currNode.right!=null) queue.add(currNode.right);
                }
            }
        }

        public static int countNodes(Node root){
            if(root == null) return 0;
            int leftSubTreeCount = countNodes(root.left);
            int rightSubTreeCount = countNodes(root.right);
            return leftSubTreeCount + rightSubTreeCount+1;
        }

        public static int countSum(Node root){
            if(root == null) return 0;
            int leftSubTreeSum = countSum(root.left);
            int rightSubTreeSum = countSum(root.right);
            return leftSubTreeSum + rightSubTreeSum+root.data;
        }

        public static int treeHeight(Node root){
            if(root==null) return 0;
            int leftSubTreeHeight=treeHeight(root.left);
            int rightSubTreeHeight=treeHeight(root.right);
            return Math.max(leftSubTreeHeight, rightSubTreeHeight)+1;
        }

        //Aprroach1 - O(N^2)
        public static int diameter1(Node root){
            if(root==null) return 0;

            int diameter_1 = diameter1(root.left);
            int diameter_2 = diameter1(root.right);

            int diameter_3 = treeHeight(root.left) + treeHeight(root.right)+1;
            return Math.max(diameter_3, Math.max(diameter_1, diameter_2));
        }

        //Approach2 - O(N)
        public static  BTreeInfo diameter2(Node root){
            if(root==null) return new BTreeInfo(0,0);

            BTreeInfo bTreeInfo1 = diameter2(root.left);
            BTreeInfo bTreeInfo2 = diameter2(root.right);

            int height = Math.max(bTreeInfo1.height , bTreeInfo2.height)+1;

            int diam1 = bTreeInfo1.diam;
            int diam2 = bTreeInfo2.diam;

            int diam3 = bTreeInfo1.height+bTreeInfo2.height+1;

            int diam = Math.max(diam3, Math.max(diam1, diam2));

            return new BTreeInfo(diam, height);
        }
        public static  boolean isSameTree(Node root, Node subRoot){
            if(root==null && subRoot==null) return true;
            if(root==null || subRoot==null) return false;
            if(root.data==subRoot.data) {
                return isSubTree(root.left, subRoot.left) && isSubTree(root.right, subRoot.right);
            }else{
                return false;
            }
        }
        public static  boolean isSubTree(Node root, Node subRoot){
            if(subRoot == null) return  true;
            if(root==null) return false;

            if(root.data==subRoot.data){
                return isSameTree(root, subRoot);
            }else{
                return isSubTree(root.left, subRoot) || isSubTree(root.right, subRoot);
            }
        }

    }
    public static void main(String[] args) {
        int [] nodes = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        int [] subNodes = {7,8,9,-1,-1,10,-1,-1,11,-1,12,-1,-1};
        BTree bTree = new BTree();
        Node root = BTree.buildTree(nodes);
        System.out.println("Pre Order : ");
        bTree.preOrder(root);
        System.out.println();
        System.out.println("In Order : ");
        bTree.inOrder(root);
        System.out.println();
        System.out.println("Post Order : ");
        bTree.postOrder(root);
        System.out.println();
        System.out.println("Level Order : ");
        bTree.levelOrder(root);
        System.out.println();
        System.out.println("Count No of Nodes : ");
        System.out.println(BTree.countNodes(root));
        System.out.println();
        System.out.println("Sum of Node : ");
        System.out.println(BTree.countSum(root));
        System.out.println();
        System.out.println("height of tree : ");
        System.out.println(BTree.treeHeight(root));
        System.out.println("Diameter of the tree : Approach 1 ");
        System.out.println(BTree.diameter1(root));
        System.out.println("Diameter of the tree : Approach 2 ");
        System.out.println(BTree.diameter2(root).diam);
        BTree bTree2 = new BTree();
        Node subRoot = bTree2.buildTree(subNodes);
        System.out.println("Is SubTree : "); //Bug in subtree method check when time
        System.out.println(BTree.isSubTree(root, root));
    }
}