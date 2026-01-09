package pt.ipp.ed.collections.trees;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArrayBinarySearchTreeTest {

    private ArrayBinarySearchTree<Integer> bst;

    @BeforeEach
    public void setup() {
        bst = new ArrayBinarySearchTree<>();
    }
    @Test
    void addElement() {
        bst.addElement(5);
        bst.addElement(3);
        bst.addElement(7);

        Assertions.assertEquals(3, bst.size());
        Assertions.assertTrue(bst.contains(5));
        Assertions.assertTrue(bst.contains(3));
        Assertions.assertTrue(bst.contains(7));
    }

    @Test
    void removeElement() {
        bst.addElement(5);
        bst.addElement(3);
        bst.addElement(7);

        Assertions.assertEquals(3, bst.removeElement(3));
        Assertions.assertEquals(2, bst.size());
        Assertions.assertFalse(bst.contains(3));
    }

    @Test
    void removeAllOccurrences() {
    }

    @Test
    void removeMin() {
    }

    @Test
    void removeMax() {
    }

    @Test
    void findMin() {
    }

    @Test
    void findMax() {
    }
}