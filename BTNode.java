/**
 * BTNode
 *
 * @author Linda Su
 * @version 2025.11.28
 */
import java.util.LinkedList;
import java.util.ArrayList;

public class BTNode<T> {
    protected T element;
    protected BTNode<T> left, right;

    public BTNode(T elmt) {
        element = elmt;
        left = right = null;
    }

    public T getElement() { 
        return element; 
    }

    public void setElement(T element)
    { this.element = element; }

    public BTNode<T> getLeft() { 
        return left; 
    }

    public void setLeft(BTNode<T> left) { 
        this.left = left; 
    }

    public BTNode<T> getRight() { 
        return right; 
    }

    public void setRight(BTNode<T> right) {
        this.right = right; 
    }

    public BTNode<T> find(T target) {
        BTNode<T> result = null;

        if (element.equals(target)) {
            result = this;
        } else {
            if (left != null)
                result = left.find(target);
            if (result == null && right != null)
                result = right.find(target);
        }

        return result;
    }

    public int count() {
        int result = 1;

        if (left != null)
            result = result + left.count();

        if (right != null)
            result = result + right.count();

        return result;
    }

    /**
     * return an integer counting the number of leaves in tree.
     * @return result an integer counting the number of leaves in tree
     */
    public int countLeaves()
    {
        int result = 0;
        if (left == null && right == null)
        {
            result += 1;
        }
        else {
            if (left != null)
            {
                result += left.countLeaves();   
            }
            if (right != null)
            {
                result += right.countLeaves();
            }
        }
        return result;
    }

    /**
     * return the number of nodes at a given level in the tree. 
     * In this method, we’ll say that level 0 represents the root.
     * @param level the level(non-negative integer) to be counted
     * @return result an integer counting the number of leaves in tree
     */
    public int countNodesAtLevel(int level)
    {
        int result = 0;
        if (level == 0)
        {
            result += 1; 
        }
        else{
            if (left != null)
            {
                result += left.countNodesAtLevel(level-1);   
            }
            if (right != null)
            {
                result += right.countNodesAtLevel(level-1);   
            }
        }
        return result;
    }

    /**
     * return a list of all elements T 
     * that belong to nodes that have no siblings.
     * 
     * @return x an integer counting the number of leaves in tree
     */
    public LinkedList<T> collectOnlyChildren()
    {
        LinkedList<T> elements = new  LinkedList<T>();
        if (left != null && right == null)
        {
            elements.add(left.getElement());
        }
        if (left == null && right != null)
        {
            elements.add(right.getElement());
        }
        if (left != null)
        {
            elements.addAll(left.collectOnlyChildren());
        }
        if (right != null)
        {
            elements.addAll(right.collectOnlyChildren());
        }
        return elements;
    }
}