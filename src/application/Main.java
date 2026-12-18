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
        //doublyLinkedList.addAtEnd(23);
        //System.out.println(Arrays.toString(doublyLinkedList.toArray()));
        
        /*System.out.println("Is the list empty? " + doublyLinkedList.isEmpty());
        System.out.println("List size: " + doublyLinkedList.getSize());
        doublyLinkedList.clear();
        System.out.println("\nAfter clear \n" + Arrays.toString(doublyLinkedList.toArray()) + "\nIs the list empty? " + doublyLinkedList.isEmpty());
        System.out.println("List size: " + doublyLinkedList.getSize());*/
        
        // Add at start
        //23 <-> 20 <-> 9 <-> 86 <-> -2 <-> 16
        /*doublyLinkedList.addAtStart(23);
        System.out.println("\n"+ Arrays.toString(doublyLinkedList.toArray()));
        System.out.println("List size: " + doublyLinkedList.getSize());

        doublyLinkedList.addAtStart(-1000);
        System.out.println("\n"+ Arrays.toString(doublyLinkedList.toArray()));
        System.out.println("List size: " + doublyLinkedList.getSize());*/

        //System.out.println(doublyLinkedList.get(0));

        // Add at position
        //20 <-> 9 <-> 23 <-> 86 <-> -2 <-> 16
        /*doublyLinkedList.addAtPosition(2, 23);
        System.out.println(Arrays.toString(doublyLinkedList.toArray()));

        doublyLinkedList.addAtPosition(5, 100);
        System.out.println(Arrays.toString(doublyLinkedList.toArray()));

        doublyLinkedList.addAtPosition(100, -25);
        System.out.println(Arrays.toString(doublyLinkedList.toArray()));

        doublyLinkedList.addAtPosition(0, 50);
        System.out.println(Arrays.toString(doublyLinkedList.toArray()));*/

        // Index of
        //20 <-> 9 <-> 86 <-> -2 <-> 16
        /*System.out.println("\nIndex of element 9: " + doublyLinkedList.indexOf(9));

        System.out.println("\nIndex of element 23: " + doublyLinkedList.indexOf(23));
    
        System.out.println("\nIndex of element 16: " + doublyLinkedList.indexOf(16));*/

        //Contains 20 <-> 9 <-> 86 <-> -2 <-> 16
        /*System.out.println("\nDoes it contains 20? "+ doublyLinkedList.contains(20));

        System.out.println("\nDoes it contains -2? "+ doublyLinkedList.contains(-2));

        System.out.println("\nDoes it contains 505? "+ doublyLinkedList.contains(505));

        doublyLinkedList.addAtEnd(-1);
        System.out.println("\nDoes it contains -1? "+ doublyLinkedList.contains(-1));*/

        //Remove head
        //20 <-> 9 <-> 86 <-> -2 <-> 16
        /*System.out.println(doublyLinkedList.removeHead());
        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());

        System.out.println(doublyLinkedList.removeHead());
        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());

        System.out.println(doublyLinkedList.removeHead());
        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        
        System.out.println(doublyLinkedList.removeHead());
        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        
        System.out.println(doublyLinkedList.removeHead());
        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());*/
        
        //Expected to throw exception
        //System.out.println(doublyLinkedList.removeHead());
        
        //Remove tail
        //20 <-> 9 <-> 86 <-> -2 <-> 16        
        /*System.out.println(doublyLinkedList.removeTail());
        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());

        System.out.println(doublyLinkedList.removeTail());
        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());

        System.out.println(doublyLinkedList.removeTail());
        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        
        System.out.println(doublyLinkedList.removeTail());
        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        
        System.out.println(doublyLinkedList.removeTail());
        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());*/

        //Expected to throw exception
        //System.out.println(doublyLinkedList.removeHead());

        //Remove at position
        //20 <-> 9 <-> 86 <-> -2 <-> 16
        /*System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(doublyLinkedList.removeAtPosition((int) doublyLinkedList.getSize()/2)  + "\n");

        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(doublyLinkedList.removeAtPosition((int) doublyLinkedList.getSize()/2));

        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(doublyLinkedList.removeAtPosition((int) doublyLinkedList.getSize()/2)  + "\n");
        
        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(doublyLinkedList.removeAtPosition((int) doublyLinkedList.getSize()/2)  + "\n");

        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(doublyLinkedList.removeAtPosition((int) doublyLinkedList.getSize()/2)  + "\n");

        System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(doublyLinkedList.removeAtPosition((int) doublyLinkedList.getSize()/2)  + "\n");*/

        //Remove 
        //20 <-> 9 <-> 86 <-> -2 <-> 16
        /*System.out.println(Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(String.format("Removed element %d : %b", -2, doublyLinkedList.remove(-2)));

        System.out.println("\n" + Arrays.toString( doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(String.format("Removed element %d : %b", 9, doublyLinkedList.remove(9)));

        System.out.println("\n" + Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(String.format("Removed element %d : %b", 100, doublyLinkedList.remove(100)));

        System.out.println("\n" + Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(String.format("Removed element %d : %b", 86, doublyLinkedList.remove(86)));

        System.out.println("\n" + Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(String.format("Removed element %d : %b", 16, doublyLinkedList.remove(16)));

        System.out.println("\n" + Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(String.format("Removed element %d : %b", 20, doublyLinkedList.remove(20)));

        System.out.println("\n" + Arrays.toString(doublyLinkedList.toArray()) + " List size: " + doublyLinkedList.getSize());
        System.out.println(String.format("Removed element %d : %b", 16, doublyLinkedList.remove(16)));*/

        //Reverse
        //20 <-> 9 <-> 86 <-> -2 <-> 16
        System.out.println(Arrays.toString(doublyLinkedList.toArray()));
        doublyLinkedList.reverse();
        //16 <-> -2 <-> 86 <-> 9 <-> 20
        System.out.println(Arrays.toString(doublyLinkedList.toArray()));
    }
}
