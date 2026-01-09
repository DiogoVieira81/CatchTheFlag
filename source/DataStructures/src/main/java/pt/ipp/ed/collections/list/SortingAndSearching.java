package pt.ipp.ed.collections.list;

import java.util.Iterator;
import pt.ipp.ed.collections.common.LinearNode;

/**
 * SortingAndSearching is designed to handle data sorting and searching operations.
 *
 * @author 8100423 - Joaquim Sousa
 *         8200690 - Diogo Vieira
 *
 * @version 1.0, 07/11/2023
 */
public class SortingAndSearching {

    /**
     * Searches the specified array of objects using a linear search algorithm.
     *
     * @param <T>
     * @param data the array to be sorted
     * @param min the integer representation of the min value
     * @param max the integer representation of the max value
     * @param target the element being searched for
     * @return true if the desired element is found
     */
    public static <T extends Comparable<? super T>> boolean
            linearSearch(T[] data, int min, int max, T target) {
        int index = min;
        boolean found = false;
        while (!found && index <= max) {
            if (data[index].compareTo(target) == 0) {
                found = true;
            }
            index++;
        }
        return found;
    }

    /**
     * Searches the specified array of objects using a binary search algorithm.
     *
     * @param data the array to be sorted
     * @param min the integer representation of the minimum value
     * @param max the integer representation of the maximum value
     * @param target the element being searched for
     * @return true if the desired element is found
     */
    public static <T extends Comparable<? super T>> boolean
            binarySearch(T[] data, int min, int max, T target) {
        boolean found = false;
        int midpoint = (min + max) / 2; // determine the midpoint
        if (data[midpoint].compareTo(target) == 0) {
            found = true;
        } else if (data[midpoint].compareTo(target) > 0) {
            if (min <= midpoint - 1) {
                found = binarySearch(data, min, midpoint - 1, target);
            }
        } else if (midpoint + 1 <= max) {
            found = binarySearch(data, midpoint + 1, max, target);
        }
        return found;
    }

    /**
     * Sorts the specified array of objects using an insertion sort algorithm.
     *
     * @param data the array to be sorted
     */
    public static <T extends Comparable<? super T>> void insertionSortArray(T[] data) {
        for (int index = 1; index < data.length; index++) {
            T key = data[index];
            int position = index;
            /**
             * Shift larger values to the right
             */
            while (position > 0 && data[position - 1].compareTo(key) > 0) {
                data[position] = data[position - 1];
                position--;
            }
            data[position] = key;
        }
    }

    /**
     * Sorts the specified array of integers using the selection sort algorithm.
     *
     * @param data the array to be sorted
     */
    public static <T extends Comparable<? super T>> void selectionSortArray(T[] data) {
        int min;
        T temp;
        for (int index = 0; index < data.length - 1; index++) {
            min = index;
            for (int scan = index + 1; scan < data.length; scan++) {
                if (data[scan].compareTo(data[min]) < 0) {
                    //p-w
                    min = scan;
                }
            }
            /**
             * Swap the values
             */
            temp = data[min];
            data[min] = data[index];
            data[index] = temp;
        }
    }

    /**
     * Sorts the specified array of objects using a bubble sort algorithm.
     *
     * @param data the array to be sorted
     */
    public static <T extends Comparable<? super T>> void
            bubbleSortArray(T[] data) {
        int position, scan;
        T temp;
        for (position = data.length - 1; position >= 0; position--) {
            for (scan = 0; scan <= position - 1; scan++) {
                if (data[scan].compareTo(data[scan + 1]) > 0) {
                    /**
                     * Swap the values
                     */
                    temp = data[scan];
                    data[scan] = data[scan + 1];
                    data[scan + 1] = temp;
                }
            }
        }
    }

    /**
     * Sorts the specified array of objects using the quick sort algorithm.
     *
     * @param data the array to be sorted
     * @param min the integer representation of the minimum value
     * @param max the integer representation of the maximum value
     */
    public static <T extends Comparable<? super T>> void
            quickSortArray(T[] data, int min, int max) {
        int indexofpartition;
        if (max - min > 0) {
            /**
             * Create partitions
             */
            indexofpartition = findPartition(data, min, max);
            /**
             * Sort the left side
             */
            quickSortArray(data, min, indexofpartition - 1);
            /**
             * Sort the right side
             */
            quickSortArray(data, indexofpartition + 1, max);
        }
    }

    /**
     * Used by the quick sort algorithm to find the partition.
     *
     * @param data the array to be sorted
     * @param min the integer representation of the minimum value
     * @param max the integer representation of the maximum value
     */
    private static <T extends Comparable<? super T>> int
            findPartition(T[] data, int min, int max) {
        int left, right;
        T temp, partitionelement;
        int middle = (min + max) / 2;
// use middle element as partition
        partitionelement = data[middle];
        left = min;
        right = max;
        while (left < right) {
            /**
             * search for an element that is > the partitionelement
             */
            while (data[left].compareTo(partitionelement) < 0) {
                left++;
            }
            /**
             * search for an element that is < the partitionelement
             */
            while (data[right].compareTo(partitionelement) > 0) {
                right--;
            }
            /**
             * swap the elements
             */
            if (left < right) {
                temp = data[left];
                data[left] = data[right];
                data[right] = temp;
            }
        }
        /**
         * move partition element to partition index
         */
        temp = data[min];
        data[min] = data[right];
        data[right] = temp;
        return right;
    }

    /**
     * Sorts the specified array of objects using the merge sort algorithm.
     *
     * @param data the array to be sorted
     * @param min the integer representation of the minimum value
     * @param max the integer representation of the maximum value
     */
    public static <T extends Comparable<? super T>> void
            mergeSortArray(T[] data, int min, int max) {
        T[] temp;
        int index1, left, right;
        /**
         * return on list of length one
         */
        if (min == max) {
            return;
        }
        /**
         * find the length and the midpoint of the list
         */
        int size = max - min + 1;
        int pivot = (min + max) / 2;
        temp = (T[]) (new Comparable[size]);
        mergeSortArray(data, min, pivot); // sort left half of list
        mergeSortArray(data, pivot + 1, max); // sort right half of list
        /**
         * copy sorted data into workspace
         */
        for (index1 = 0; index1 < size; index1++) {
            temp[index1] = data[min + index1];
        }
        /**
         * merge the two sorted lists
         */
        left = 0;
        right = pivot - min + 1;
        for (index1 = 0; index1 < size; index1++) {
            if (right <= max - min) {
                if (left <= pivot - min) {
                    if (temp[left].compareTo(temp[right]) > 0) {
                        data[index1 + min] = temp[right++];
                    } else {
                        data[index1 + min] = temp[left++];
                    }
                } else {
                    data[index1 + min] = temp[right++];
                }
            } else {
                data[index1 + min] = temp[left++];
            }
        }
    }

    public static <T extends Comparable<? super T>> boolean linearSearchWithIterator(LinkedUnorderedList<T> list, T target) {
        Iterator<T> itr = list.iterator();
        boolean encontrou = false;
        while (itr.hasNext()) {
            if (itr.next().compareTo(target) == 0) {
                encontrou = true;
            }
        }
        return encontrou;
    }

    public static <T extends Comparable<? super T>> boolean linearSearchWithLinearNode(LinkedUnorderedList<T> list, T target) {
        LinearNode current = list.head;

        boolean encontrou = false;
        while (current != null && !encontrou) {
            if (((T) current.getElement()).compareTo(target) == 0) {
                encontrou = true;
            }

            current = current.getNext();
        }

        return encontrou;
    }

    public static <T extends Comparable<? super T>> void insertionSortList(LinkedUnorderedList<T> data) {
        // Initialize sorted linked list 
        LinearNode<T> sorted = null;
        LinearNode<T> current = data.head;
        // Traverse the given linked list and insert every 
        // node to sorted 
        while (current != null) {
            // Store next for next iteration 
            LinearNode<T> next = current.getNext();
            // insert current in sorted linked list 
            /* Special case for the head end */
            if (sorted == null || sorted.getElement().compareTo(current.getElement()) >= 0) {
                current.setNext(sorted);
                sorted = current;
            } else {
                LinearNode<T> temp = sorted;
                /* Locate the node before the point of insertion */
                while (temp.getNext() != null && temp.getNext().getElement().compareTo(current.getElement()) < 0) {
                    temp = temp.getNext();
                }
                current.setNext(temp.getNext());
                temp.setNext(current);
            }
            // Update current 
            current = next;
        }
        // Update head_ref to point to sorted linked list 
        data.head = sorted;
    }

    public static <T extends Comparable<? super T>> void selectionSortList(LinkedUnorderedList<T> data) {
        LinearNode<T> min;
        T temp;
        LinearNode<T> index = data.head;
        LinearNode<T> scan;
        while (index != null) {
            min = index;
            scan = index.getNext();
            while (scan != null) {
                if (scan.getElement().compareTo(min.getElement()) < 0) {
                    min = scan;
                }
                scan = scan.getNext();
            }
            temp = min.getElement();
            min.setElement(index.getElement());
            index.setElement(temp);

            index = index.getNext();
        }
    }

    public static <T extends Comparable<? super T>> void bubbleSortList(LinkedUnorderedList<T> data) {
        // Initialize sorted linked list 
        
        while (true) {
            boolean trocou = false;
            
            LinearNode<T> anterior = null;
            LinearNode<T> atual = data.head;
            LinearNode<T> temp;

            // Traverse the given linked list and insert every 
            // node to sorted 
            while (atual != null) {
                // Store next for next iteration 
                LinearNode<T> next = atual.getNext();

                // insert current in sorted linked list 
                /* Special case for the head end */
                if (next != null && atual.getElement().compareTo(next.getElement()) >= 0) {
                    temp = next.getNext();
                    atual.setNext(temp);
                    next.setNext(atual);

                    if (anterior == null) {
                        data.head = next;
                    } else {
                        anterior.setNext(next);
                    }
                    anterior = next;
                    trocou = true;
                } else {
                    anterior = atual;
                    atual = atual.getNext();
                }
            }    
            if (!trocou) {
                break;
            }
        }
    }

    public static <T extends Comparable<? super T>> void mergeSortList(LinkedUnorderedList<T> data, int min, int max) {

    }

}
