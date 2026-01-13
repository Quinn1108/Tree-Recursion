import java.util.LinkedList;

/**
 * Test
 *
 * @Linda Su
 * @2025.12.2
 */
public class Driver
{
    public static void main (String[] args) {
        //all test cases assumed no existence of dummy nodes
        //testing BTNode
        //testing the constructor and add method
        BTNode<Integer> root = new BTNode<>(10);
        System.out.println("How many leaves the tree have? (expected: 1) " + root.countLeaves());
        System.out.println("How many nodes at level 0? (expected: 1) " + root.countNodesAtLevel(0));
        LinkedList<Integer> onlyChildren = root.collectOnlyChildren();
        System.out.println("Nodes with no siblings (expected: []): " + onlyChildren);
        // construct the incomplete tree
        root.setLeft(new BTNode<>(5));
        root.setRight(new BTNode<>(15));
        root.getLeft().setLeft(new BTNode<>(3));
        root.getLeft().setRight(new BTNode<>(7));
        root.getRight().setRight(new BTNode<>(18));
        System.out.println("How many leaves the tree have? (expected: 3) " + root.countLeaves());
        System.out.println("How many nodes at level 1? (expected: 2) " + root.countNodesAtLevel(1));
        System.out.println("How many nodes at level 0? (expected: 1) " + root.countNodesAtLevel(0));
        //testing for non-existent level
        System.out.println("How many nodes at level 3? (expected: 0) " + root.countNodesAtLevel(3));
        LinkedList<Integer> onlyChildren1 = root.collectOnlyChildren();
        System.out.println("Nodes with no siblings (expected: [18]): " + onlyChildren1);
        //testing for a complete tree
        root.getRight().setLeft(new BTNode<>(12));
        LinkedList<Integer> onlyChildren2 = root.collectOnlyChildren();
        System.out.println("Nodes with no siblings (expected: []): " + onlyChildren2);
        System.out.println("How many leaves the tree have? (expected: 4) " + root.countLeaves());
        System.out.println("How many nodes at level 1? (expected: 2) " + root.countNodesAtLevel(1));
        System.out.println("How many nodes at level 0? (expected: 1) " + root.countNodesAtLevel(0));
        System.out.println("How many nodes at level 3? (expected: 0) " + root.countNodesAtLevel(3));
        //test for a tree with only left children
        BTNode<Integer> leftRoot = new BTNode<>(20);
        leftRoot.setLeft(new BTNode<>(15));
        leftRoot.getLeft().setLeft(new BTNode<>(10));
        leftRoot.getLeft().getLeft().setLeft(new BTNode<>(5));
        System.out.println("How many leaves the left-only tree have? (expected: 1) " + leftRoot.countLeaves());
        System.out.println("How many nodes at level 2  in left-only tree? (expected: 1) " + leftRoot.countNodesAtLevel(2));
        LinkedList<Integer> onlyChildren3 = leftRoot.collectOnlyChildren();
        System.out.println("Nodes with no siblings in left-only tree (expected: [15, 10, 5]): " + onlyChildren3);   
        //test for a tree with only right children
        BTNode<Integer> rightRoot = new BTNode<>(30);
        rightRoot.setRight(new BTNode<>(35));
        rightRoot.getRight().setRight(new BTNode<>(40));
        rightRoot.getRight().getRight().setRight(new BTNode<>(45));
        System.out.println("How many leaves the right-only tree have? (expected: 1) " + rightRoot.countLeaves());
        System.out.println("How many nodes at level 2  in right-only tree? (expected: 1) " + rightRoot.countNodesAtLevel(2));
        LinkedList<Integer> onlyChildren4 = rightRoot.collectOnlyChildren();
        System.out.println("Nodes with no siblings in right-only tree (expected: [35, 40, 45]): " + onlyChildren4); 
        //test for a tree with single child nodes at various levels
        BTNode<Integer> mixedRoot = new BTNode<>(50);
        mixedRoot.setLeft(new BTNode<>(45));
        mixedRoot.setRight(new BTNode<>(55));
        mixedRoot.getLeft().setRight(new BTNode<>(47));
        mixedRoot.getRight().setLeft(new BTNode<>(53));
        System.out.println("How many leaves the mixed tree have? (expected: 2) " + mixedRoot.countLeaves());
        System.out.println("How many nodes at level 1  in mixed tree? (expected: 2) " + mixedRoot.countNodesAtLevel(1));
        LinkedList<Integer> onlyChildren5 = mixedRoot.collectOnlyChildren();
        System.out.println("Nodes with no siblings in mixed tree (expected: [47, 53]): " + onlyChildren5);
        //testing the constructor
        BSTNode<Integer> root1 = new BSTNode<>(10);
        //the helper is made public for testing purpose
        root1.add(5);
        root1.add(15);
        root1.add(3);
        root1.add(7);
        root1.add(12);
        root1.add(18);
        System.out.println("Is valid BST helper: (expected: true) " + root1.isValidHelper(root1, null, null));
        System.out.println("Is valid BST: (expected: true) " + root1.isValid());
        root1.getLeft().setRight(new BTNode<>(2));
        System.out.println("Is valid BST helper: (expected: false) " + root1.isValidHelper(root1, null, null));
        System.out.println("Is valid BST: (expected: false) " + root1.isValid());
        //test invalid BST with duplicates
        BSTNode<Integer> root2 = new BSTNode<>(10);
        root2.add(5);
        root2.add(15);
        root2.add(10); // duplicate
        System.out.println("Is valid BST helper: (expected: true) " + root2.isValidHelper(root2, null, null));
        System.out.println("Is valid BST with duplicates: (expected: true) " + root2.isValid());
        //test valid BST with negative numbers
        BSTNode<Integer> root3 = new BSTNode<>(0);
        root3.add(-10);
        root3.add(10);
        root3.add(-20);
        root3.add(-5);
        System.out.println("Is valid BST helper: (expected: true) " + root3.isValidHelper(root3, null, null));
        System.out.println("Is valid BST with negative numbers: (expected: true) " + root3.isValid());
        //test invalid BST with violation in right subtree
        BSTNode<Integer> root4 = new BSTNode<>(10);
        root4.add(5);
        root4.add(15);
        root4.add(12);
        root4.getRight().setRight(new BTNode<>(8)); 
        System.out.println("Is valid BST helper: (expected: false) " + root4.isValidHelper(root4, null, null));
        System.out.println("Is valid BST with violation in right subtree: (expected: false) " + root4.isValid());   
        //test valid BST with all-skewed tree (right-skewed)
        BSTNode<Integer> root5 = new BSTNode<>(1);
        root5.add(2);
        root5.add(3);
        root5.add(4);
        System.out.println("Is valid BST helper: (expected: true) " + root5.isValidHelper(root5, null, null));
        System.out.println("Is valid right-skewed BST: (expected: true) " + root5.isValid());
        //test valid BST with all-skewed tree (left-skewed)
        BSTNode<Integer> root6 = new BSTNode<>(4);
        root6.add(3);
        root6.add(2);
        root6.add(1);
        System.out.println("Is valid BST helper: (expected: true) " + root6.isValidHelper(root6, null, null));
        System.out.println("Is valid left-skewed BST: (expected: true) " + root6.isValid());
        //test valid BST with single node
        BSTNode<Integer> root7 = new BSTNode<>(42);
        System.out.println("Is valid BST helper: (expected: true) " + root7.isValidHelper(root7, null, null));
        System.out.println("Is valid single-node BST: (expected: true) " + root7.isValid());
}
}