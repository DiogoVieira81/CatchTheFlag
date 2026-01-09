package pt.ipp.ed.collections.list;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CircularlyLinkedListTest {

    private CircularlyLinkedList<Integer> circularList;

    @BeforeEach
    public void setup() {
        circularList = new CircularlyLinkedList<>();
    }

    @Test
    public void testIsEmpty() {
        Assertions.assertTrue(circularList.isEmpty());
        circularList.add(5);
        Assertions.assertFalse(circularList.isEmpty());
    }

    @Test
    public void testSize() {
        Assertions.assertEquals(0, circularList.size());
        circularList.add(5);
        circularList.add(10);
        Assertions.assertEquals(2, circularList.size());
    }

    @Test
    public void testContains() {
        circularList.add(5);
        circularList.add(10);
        Assertions.assertTrue(circularList.contains(5));
        Assertions.assertFalse(circularList.contains(15));
    }

    @Test
    public void testGet() {
        circularList.add(5);
        circularList.add(10);
        Assertions.assertEquals(5, circularList.get(5));
        Assertions.assertNull(circularList.get(15));
    }

    @Test
    public void testAdd() {
        circularList.add(5);
        circularList.add(10);
        Assertions.assertEquals("List: [ 5 10 ]", circularList.toString());
    }

    @Test
    public void testAddFront() {
        circularList.add(5);
        circularList.addFront(10);
        Assertions.assertEquals("List: [ 10 5 ]", circularList.toString());
    }

    @Test
    public void testAddBack() {
        circularList.add(5);
        circularList.addBack(10);
        Assertions.assertEquals("List: [ 5 10 ]", circularList.toString());
    }

    @Test
    public void testAddAtPosition() {
        circularList.add(5);
        circularList.add(10);
        circularList.addAtPosition(8, 1);
        Assertions.assertEquals("List: [ 5 8 10 ]", circularList.toString());
    }

    @Test
    public void testRemove() {
        circularList.add(5);
        circularList.add(10);
        Assertions.assertTrue(circularList.remove(5));
        Assertions.assertEquals("List: [ 10 ]", circularList.toString());
    }

    @Test
    public void testRemoveFront() {
        circularList.add(5);
        circularList.add(10);
        circularList.removeFront();
        Assertions.assertEquals("List: [ 10 ]", circularList.toString());
    }

    @Test
    public void testRemoveBack() {
        circularList.add(5);
        circularList.add(10);
        circularList.removeBack();
        Assertions.assertEquals("List: [ 5 ]", circularList.toString());
    }

    @Test
    public void testRemoveAtPosition() {
        circularList.add(5);
        circularList.add(10);
        circularList.add(15);
        circularList.add(20);
        circularList.removeAtPosition(1);
        Assertions.assertEquals("List: [ 5 15 20 ]", circularList.toString());
    }

    @Test
    public void testToString() {
        circularList.add(5);
        circularList.add(10);
        Assertions.assertEquals("List: [ 5 10 ]", circularList.toString());
    }
}
