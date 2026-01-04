package linkedlistdemo;

public class Main {
    public static void main(String[] args) {
        // ------------------------
        // Singly Linked List Test
        // ------------------------
        SinglyLinkedList sList = new SinglyLinkedList();

        // Insert at head
        sList.insertAtHead(10);
        sList.insertAtHead(20);
        sList.insertAtHead(30);

        // Insert at tail
        sList.insertAtTail(40);
        sList.insertAtTail(50);

        System.out.println("Singly Linked List after insertions:");
        sList.traverseForward();

        // Delete a value
        sList.deleteByValue(20);
        System.out.println("Singly Linked List after deleting 20:");
        sList.traverseForward();

        // ------------------------
        // Doubly Linked List Test
        // ------------------------
        DoublyLinkedList dList = new DoublyLinkedList();

        // Insert at head
        dList.insertAtHead(10);
        dList.insertAtHead(20);
        dList.insertAtHead(30);

        // Insert at tail
        dList.insertAtTail(40);
        dList.insertAtTail(50);

        System.out.println("\nDoubly Linked List forward:");
        dList.traverseForward();

        System.out.println("Doubly Linked List backward:");
        dList.traverseBackward();

        // Delete a value
        dList.deleteByValue(20);
        System.out.println("Doubly Linked List after deleting 20 (forward):");
        dList.traverseForward();
    }
}
