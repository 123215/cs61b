public class RedBlackTree<T extends Comparable<T>> {

    /* Root of the tree. */
    RBTreeNode<T> root;

    static class RBTreeNode<T> {

        final T item;
        boolean isBlack;
        RBTreeNode<T> left;
        RBTreeNode<T> right;

        /**
         * Creates a RBTreeNode with item ITEM and color depending on ISBLACK
         * value.
         * @param isBlack
         * @param item
         */
        RBTreeNode(boolean isBlack, T item) {
            this(isBlack, item, null, null);
        }

        /**
         * Creates a RBTreeNode with item ITEM, color depending on ISBLACK
         * value, left child LEFT, and right child RIGHT.
         * @param isBlack
         * @param item
         * @param left
         * @param right
         */
        RBTreeNode(boolean isBlack, T item, RBTreeNode<T> left,
                   RBTreeNode<T> right) {
            this.isBlack = isBlack;
            this.item = item;
            this.left = left;
            this.right = right;
        }
    }

    /**
     * Creates an empty RedBlackTree.
     */
    public RedBlackTree() {
        root = null;
    }

    /**
     * Flips the color of node and its children. Assume that NODE has both left
     * and right children
     * @param node
     */
    void flipColors(RBTreeNode<T> node) {
        // TODO: YOUR CODE HERE
        if (node.isBlack){
            node.isBlack=false;
            if (node.left!=null){
                node.left.isBlack=true;
            }
            if (node.right!=null){
                node.right.isBlack=true;
            }
        }else{
            node.isBlack=true;
            if (node.left!=null){
                node.left.isBlack=false;
            }
            if (node.right!=null){
                node.right.isBlack=false;
            }
        }
    }

    /**
     * Rotates the given node to the right. Returns the new root node of
     * this subtree. For this implementation, make sure to swap the colors
     * of the new root and the old root!
     * @param node
     * @return
     */
    RBTreeNode<T> rotateRight(RBTreeNode<T> node) {
        // TODO: YOUR CODE HERE
        boolean b=node.isBlack;
        node.isBlack=false;
        node.left.isBlack=b;
        RBTreeNode<T> main=node.left;
        RBTreeNode<T> sright=main.right;
        node.left=sright;
        main.right=node;
        return main;
    }

    /**
     * Rotates the given node to the left. Returns the new root node of
     * this subtree. For this implementation, make sure to swap the colors
     * of the new root and the old root!
     * @param node
     * @return
     */
    RBTreeNode<T> rotateLeft(RBTreeNode<T> node) {
        // TODO: YOUR CODE HERE
        boolean b=node.isBlack;
        node.isBlack=false;
        node.right.isBlack=b;
        RBTreeNode<T> main=node.right;
        RBTreeNode<T> sleft=main.left;
        node.right=sleft;
        main.left=node;
        return main;
    }

    /**
     * Helper method that returns whether the given node is red. Null nodes (children or leaf
     * nodes) are automatically considered black.
     * @param node
     * @return
     */
    private boolean isRed(RBTreeNode<T> node) {
        return node != null && !node.isBlack;
    }

    /**
     * Inserts the item into the Red Black Tree. Colors the root of the tree black.
     * @param item
     */
    public void insert(T item) {
        root = insert(root, item);
        root.isBlack = true;
    }

    /**
     * Inserts the given node into this Red Black Tree. Comments have been provided to help break
     * down the problem. For each case, consider the scenario needed to perform those operations.
     * Make sure to also review the other methods in this class!
     * @param node
     * @param item
     * @return
     */
    private RBTreeNode<T> insert(RBTreeNode<T> node, T item) {
        // TODO: Insert (return) new red leaf node.

        // TODO: Handle normal binary search tree insertion.

        // TODO: Rotate left operation

        // TODO: Rotate right operation

        // TODO: Color flip

        RBTreeNode<T> rnode=new RBTreeNode<T>(false,item);

        if (node!=null) {
            int cmp = item.compareTo(node.item);
            if (cmp < 0) {
                node.left = insert(node.left, item);
            } else {
                node.right = insert(node.right, item);
            }
        }else{
            return rnode;
        }

        if (node.right!=null && node.isBlack==true && node.right.isBlack==false){
            if (node.left!=null && !node.left.isBlack){
                flipColors(node);
            }else{node=rotateLeft(node);
        }}



        if (node.left!=null && node.left.left!=null && !node.left.isBlack&& !node.left.left.isBlack){
            node=rotateRight(node);
            flipColors(node);
        }

        if (node.left!=null && node.left.right!=null && !node.left.isBlack&& !node.left.right.isBlack){
            node.left=rotateLeft(node.left);
            node=rotateRight(node);
            flipColors(node);
        }

        return node; //fix this return statement
    }

    public void printtree(RBTreeNode<T> node,int d){
        if (node==null){
            return;
        }
        System.out.println(" ".repeat(d)+node.item+" "+node.isBlack);
        printtree(node.left,d+1);
        printtree(node.right,d+1);
    }

}
