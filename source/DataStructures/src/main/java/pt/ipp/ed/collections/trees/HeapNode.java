package pt.ipp.ed.collections.trees;

/**
 *
 * @author ESTG
 * @param <T>
 */
public class HeapNode<T> extends BinaryTreeNode<T> {

    protected HeapNode<T> parent;
    
    public HeapNode(T obj) {
        super(obj);
        this.parent = null;
    }

    public HeapNode<T> getParent() {
        return parent;
    }

    public void setParent(HeapNode<T> parent) {
        this.parent = parent;
    }
}
