package model.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Doubly Linked List implemented by the author to study and understand Data
 * Structures.
 * 
 * @author Leonardo
 * @since 12-16-2026
 */
public class DoublyLinkedList<T> implements Iterable<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Adds a new {@code element} at the end of the list.
     * 
     * @param element
     */
    public void addAtEnd(T element) {
        Node<T> node = new Node<T>(element);
        if (this.isEmpty()) {
            this.setHead(node);
            this.setTail(node);
            this.setSize(this.size + 1);
            return;
        }
        node.setPrev(this.getTail());
        this.getTail().setNext(node);
        this.setTail(node);
        this.setSize(this.size + 1);
    }

    /**
     * Returns {@code true} if list contains no element.
     * 
     * @return {@code true} if list contains no element
     */
    public boolean isEmpty() {
        return (this.head == null);
    }

    /**
     * Returns {@code head} of the list.
     * 
     * @return head
     */
    private Node<T> getHead() {
        return head;
    }

    /**
     * Returns {@code tail} of the list.
     * 
     * @return tail
     */
    private Node<T> getTail() {
        return tail;
    }

    /**
     * Returns {@code size} of the list.
     * 
     * @return size
     */
    public int getSize() {
        return size;
    }

    /**
     * Set new reference for {@code head} of the list.
     * 
     * @param head
     */
    private void setHead(Node<T> head) {
        this.head = head;
    }

    /**
     * Set new reference fo {@code tail} of the list.
     * 
     * @param tail
     */
    private void setTail(Node<T> tail) {
        this.tail = tail;
    }

    /**
     * Set new {@code size} of the list.
     * 
     * @param size
     */
    private void setSize(int size) {
        this.size = size;
    }

    /**
     * Returns a {@code string} representation of the contents of the list.
     * 
     * @return string
     */
    @Override
    public String toString() {
        if (this.isEmpty())
            return "DoublyLinkedList [empty]";
        return "DoublyLinkedList [Head = " + this.getHead().getValue() + ", Tail = " + this.getTail().getValue()
                + ", Size = " + this.getSize()
                + "]";
    }

    @Override
    public Iterator<T> iterator() {
        return new DoublyLinkedListIterator();
    }

    /**
     * Private class node responsable to handle the data and two references: next
     * node and previous node.
     * 
     * @author Leonardo
     */
    private static class Node<T> {
        private Node<T> prev;
        private T value;
        private Node<T> next;

        protected Node(T value) {
            this.prev = null;
            this.value = value;
            this.next = null;
        }

        /**
         * Returns {@code previous} node reference.
         * 
         * @return prev
         */
        private Node<T> getPrev() {
            return prev;
        }

        /**
         * Returns node {@code value}.
         * 
         * @return value
         */
        private T getValue() {
            return value;
        }

        /**
         * Return {@code next} node reference.
         * 
         * @return next
         */
        private Node<T> getNext() {
            return next;
        }

        /**
         * Set new reference of {@code previous} node.
         * 
         * @param prev.
         */
        private void setPrev(Node<T> prev) {
            this.prev = prev;
        }

        /**
         * Set new {@code value} of node.
         * 
         * @param value
         */
        public void setValue(T value) {
            this.value = value;
        }

        /**
         * Set new reference of {@code next} node.
         * 
         * @param next
         */
        private void setNext(Node<T> next) {
            this.next = next;
        }

    }

    /**
     * Iterator implementation of {@code DoublyLinkedList} class.
     */
    private class DoublyLinkedListIterator implements Iterator<T> {

        Node<T> current = head;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T value = current.getValue();
            current = current.getNext();
            return value;
        }

    }
}
