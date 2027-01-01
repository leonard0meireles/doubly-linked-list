package model.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Doubly Linked List implemented by the author to study and understand Data
 * Structures.
 * 
 * @param <T> the type of the elements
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
     * @param element to be added at end of the list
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
     * Adds a new {@code element} at start of the list.
     * 
     * @param element to be added at start of the list
     */
    public void addAtStart(T element) {
        Node<T> node = new Node<T>(element);
        if (this.isEmpty()) {
            this.setHead(node);
            this.setTail(node);
            this.setSize(this.size + 1);
            return;
        }
        node.setNext(this.getHead());
        this.getHead().setPrev(node);
        this.setHead(node);
        this.setSize(this.size + 1);
    }

    /**
     * Adds a {@code element} at {@code index} position on the list. If index does
     * not exists, add at the end of the list.
     * 
     * @param index   of the position at the list, invalid index adds at the end
     * @param element to be added
     */
    public void addAtPosition(int index, T element) {
        if (index == 0) {
            this.addAtStart(element);
            return;
        }
        if (index < 0 || index >= this.getSize()) {
            this.addAtEnd(element);
            return;
        }
        Node<T> node = new Node<T>(element);
        Node<T> current = this.getNode(index - 1);
        current.getNext().setPrev(node);
        node.setNext(current.getNext());
        node.setPrev(current);
        current.setNext(node);
        this.setSize(this.size + 1);
    }

    /**
     * Removes the {@code head} of the list, otherwise, the {@code first} element
     * and returns its value. If the list is empty, will throw
     * NoSuchElementException
     * 
     * @return value of the head removed
     * @throws NoSuchElementException if the list is empty
     */
    public T removeHead() {
        if (this.isEmpty()) {
            throw new NoSuchElementException("The list is empty");
        }
        Node<T> node = this.getHead();
        this.setHead(this.getHead().getNext());
        if (this.getHead() == null) {
            this.setTail(null);
        } else {
            this.getHead().setPrev(null);
        }
        this.setSize(this.size - 1);
        return node.getValue();
    }

    /**
     * Removes the {@code tail} of the list, otherwise, the {@code last} element and
     * returns its value. If the list is empty, will throw NoSuchElementException
     * 
     * @return value of the tail removed
     * @throws NoSuchElementException if the list is empty
     */
    public T removeTail() {
        if (this.isEmpty()) {
            throw new NoSuchElementException("The list is empty");
        }
        Node<T> node = this.getTail();
        this.setTail(this.getTail().getPrev());
        if (this.getTail() == null) {
            this.setHead(null);
        } else {
            this.getTail().setNext(null);
        }
        this.setSize(this.size - 1);
        return node.getValue();
    }

    /**
     * Remove an element at position {@code index} in the list and return its value.
     * If the index does not exist, returns {@code null}.
     * 
     * @param index at the specified position on the list
     * @return value of the element at {@code index}, else {@code null}
     */
    public T removeAtPosition(int index) {
        if (index < 0 || index >= this.getSize()) {
            return null;
        }
        if (index == 0) {
            return this.removeHead();
        }
        if (index == this.getSize() - 1) {
            return this.removeTail();
        }
        Node<T> current = this.getNode(index);
        current.getPrev().setNext(current.getNext());
        current.getNext().setPrev(current.getPrev());
        this.setSize(this.size - 1);
        return current.getValue();
    }

    /**
     * Removes the first occurrence of the {@code element} on the list. Returns
     * {@code true} if the list contains the element, else returns {@code false}.
     * 
     * @param element on the list
     * @return {@code true} if the contains the element, else returns {@code false}
     */
    public boolean remove(T element) {
        if (this.isEmpty()) {
            return false;
        }
        int index = this.indexOf(element);
        if (index != -1) {
            this.removeAtPosition(index);
            return true;
        }
        return false;
    }

    /**
     * Returns the element at the given {@code index}. Returns {@code null} if the
     * index is out of range, and also when the stored element is {@code null}.
     * 
     * @param index position of the element
     * @return the element at position of the list, {@code null} for an invalid index or
     *         when the stored element is {@code null}
     */
    public T get(int index) {
        Node<T> current = this.getNode(index);
        if (current != null) {
            return current.getValue();
        }
        return null;
    }

    private Node<T> getNode(int index) {
        if (index < 0 || index >= this.getSize()) {
            return null;
        }
        Node<T> current = this.getHead();
        int currentIndex = 0;
        while (current != null && currentIndex < index) {
            current = current.getNext();
            currentIndex++;
        }
        return current;
    }

    /**
     * Search an {@code element} on the list and return its {@code index}. If it
     * does not exists, returns -1.
     * 
     * @param element on the list
     * @return index if it was found, else {@code -1}
     */
    public int indexOf(T element) {
        Node<T> current = this.getHead();
        int index = 0;
        while (current != null) {
            if (Objects.equals(current.getValue(), element)) {
                return index;
            }
            current = current.getNext();
            index++;
        }
        return -1;
    }

    /**
     * Return {@code true} if the element exists in the list, else will return
     * {@code false}.
     * 
     * @param element to be searched on the list
     * @return {@code true} if the element exists in the list, else {@code false}
     */
    public boolean contains(T element) {
        int indexElement = this.indexOf(element);
        return (indexElement != -1);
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
     * Remove all the elements of the list, leaving empty.
     */
    public void clear() {
        this.setHead(null);
        this.setTail(null);
        this.setSize(0);
    }

    /**
     * Returns {@code head} of the list.
     * 
     * @return head of the list
     */
    private Node<T> getHead() {
        return head;
    }

    /**
     * Returns {@code tail} of the list.
     * 
     * @return tail of the list
     */
    private Node<T> getTail() {
        return tail;
    }

    /**
     * Returns {@code size} of the list.
     * 
     * @return size of the list
     */
    public int getSize() {
        return size;
    }

    /**
     * Set new reference for {@code head} of the list.
     * 
     * @param head the new reference for head
     */
    private void setHead(Node<T> head) {
        this.head = head;
    }

    /**
     * Set new reference for {@code tail} of the list.
     * 
     * @param tail the new reference for tail
     */
    private void setTail(Node<T> tail) {
        this.tail = tail;
    }

    /**
     * Set new {@code size} of the list.
     * 
     * @param size the new size of the list
     */
    private void setSize(int size) {
        this.size = size;
    }

    /**
     * Reverses the elements on the list.
     */
    public void reverse() {
        Node<T> nodeHead = this.getHead();
        Node<T> nodeTail = this.getTail();
        Node<T> current = nodeHead;
        Node<T> aux = new Node<>(null);
        this.setHead(nodeTail);
        this.setTail(nodeHead);
        while (current != null) {
            aux = current.getNext();
            current.setNext(current.getPrev());
            current.setPrev(aux);
            current = aux;
        }
    }

    /**
     * Returns an {@code Object[]} of a doubly linked list.
     * 
     * @return {@code Object[]} of a doubly linked list.
     */
    public Object[] toArray() {
        Object[] vect = new Object[getSize()];
        Node<T> current = this.getHead();
        for (int i = 0; i < getSize(); i++) {
            vect[i] = current.getValue();
            current = current.getNext();
        }
        return vect;
    }

    /**
     * Returns a {@code string} representation of the contents of the list.
     * 
     * @return string representation of the contents of the list.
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
     * Private class node responsible to handle the data and two references: next
     * node and previous node.
     * 
     * @param <T> the type of the elements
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
         * @return prev node reference
         */
        private Node<T> getPrev() {
            return prev;
        }

        /**
         * Returns node {@code value}.
         * 
         * @return value of the node
         */
        private T getValue() {
            return value;
        }

        /**
         * Return {@code next} node reference.
         * 
         * @return next node reference
         */
        private Node<T> getNext() {
            return next;
        }

        /**
         * Set new reference of {@code previous} node.
         * 
         * @param prev the new reference to previous node
         */
        private void setPrev(Node<T> prev) {
            this.prev = prev;
        }

        /**
         * Set new {@code value} of node.
         * 
         * @param value the new value to node
         */
        private void setValue(T value) {
            this.value = value;
        }

        /**
         * Set new reference of {@code next} node.
         * 
         * @param next the new reference for next node
         */
        private void setNext(Node<T> next) {
            this.next = next;
        }

    }

    /**
     * Iterator implementation of {@code DoublyLinkedList} class.
     */
    private final class DoublyLinkedListIterator implements Iterator<T> {

        Node<T> current = head;

        /**
         * Returns {@code true} if contains next node, else returns {@code false}.
         * 
         * @return {@code true} if contains next node, else returns {@code false}
         */
        @Override
        public boolean hasNext() {
            return current != null;
        }

        /**
         * Returns content {@code T} of the Iterator. If does not have next throws
         * {@code NoSuchElementException}
         * 
         * @return content {@code T} of the Iterator
         * @throws NoSuchElementException if does not have next
         */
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
