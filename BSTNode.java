/**
 * BSTNode
 *
 * @author Linda Su
 * @version 2025.11.28
 */
public class BSTNode<T extends Comparable<T>> extends BTNode<T> {

    public BSTNode(T element) {
        super(element);
    }

    public void add(T item) {
        if (item.compareTo(element) < 0) {
            if (left == null)
                left = new BSTNode(item);
            else //  Add recursively 
                ((BSTNode) left).add(item);
        } else { //  item >= element, go right
            if (right == null)
                right = new BSTNode (item);
            else //  Add recursively 
                ((BSTNode) right).add (item);
        }
    }

    public BSTNode<T> find(T target) {
        if (target.compareTo(element) == 0)
            return this;

        // Since left and right are defined as BTNodes in the parent class,
        // we cast them to BSTNodes here so we can call compareTo
        BSTNode<T> l = (BSTNode<T>) left;
        BSTNode<T> r = (BSTNode<T>) right;

        if (target.compareTo(element) < 0 && l != null) {
            return l.find(target);
        }

        if (r != null) {
            return r.find(target);
        }

        return null;
    }

    /**
     * return true if the tree is a valid binary search tree.
     * 
     * @return true if the tree is a valid binary search tree.
     */
    public boolean isValid()
    {
      return isValidHelper(this, null , null); 
    }
    
    /**
     * return true if the tree is a valid binary search tree.
     * 
     * @return true if the tree is a valid binary search tree.
     */
    public boolean isValidHelper(BTNode<T> node, T min, T max)
    {
        if (node == null)
        {
            return true;
        }
        T base = node.getElement();
        if (min != null && base.compareTo(min)<0)
        {
            return false;
        }
        if (max != null && base.compareTo(max)>0)
        {
            return false;
        }
        return isValidHelper(node.getLeft(), min, base) 
        && isValidHelper(node.getRight(), base, max); 
    }
}