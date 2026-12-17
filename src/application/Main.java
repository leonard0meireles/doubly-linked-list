package application;

import java.util.Arrays;

import model.util.DoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        
        DoublyLinkedList<Integer> doublyLinkedList = new DoublyLinkedList<Integer>();
        // 20 <-> 9 <-> 86 <-> -2 <-> 16
        doublyLinkedList.addAtEnd(20);
        doublyLinkedList.addAtEnd(9);
        doublyLinkedList.addAtEnd(86);
        doublyLinkedList.addAtEnd(-2);
        doublyLinkedList.addAtEnd(16);
        // 20 <-> 9 <-> 86 <-> -2 <-> 16 <-> 23
        doublyLinkedList.addAtEnd(23);
        System.out.println(Arrays.toString(doublyLinkedList.toArray()));
    }
}
