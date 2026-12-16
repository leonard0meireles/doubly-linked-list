package model.util;

/**
 * Doubly Linked List implemented by the author to study and understand Data Structures.
 * @author Leonardo
 */
public class DoublyLinkedList<T> {
    private T head;
    private T tail;
    private int size;

    public DoublyLinkedList(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public T getHead() {
        return head;
    }

    public T getTail() {
        return tail;
    }

    public int getSize() {
        return size;
    }
 
    public void setHead(T head) {
        this.head = head;
    }

    public void setTail(T tail) {
        this.tail = tail;
    }

    public void setSize(int size) {
        this.size = size;
    }


    /**
     * Private class node responsable to handle the data and two pointers: next node and previous node.
     * @author Leonardo
     */
    private class Node<T>{
        private T prev;
        private T value;
        private T next;
        
        protected Node(T value){
            this.prev = null;
            this.value = value;
            this.next = null;
        }

        public T getPrev() {
            return prev;
        }

        public T getValue() {
            return value;
        }

        public T getNext() {
            return next;
        }

        public void setPrev(T prev) {
            this.prev = prev;
        }

        public void setValue(T value) {
            this.value = value;
        }

        public void setNext(T next) {
            this.next = next;
        }

    }

}
