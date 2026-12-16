package model.util;

public class DoublyLinkedList {


    private class Node<T>{
        private T prev;
        private T value;
        private T next;
        
        Node(T value){
            this.prev = null;
            this.value = value;
            this.next = null;
        }

        

    }

}
