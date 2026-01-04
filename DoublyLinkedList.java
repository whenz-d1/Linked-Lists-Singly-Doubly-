package linkedlistdemo;

public class DoublyLinkedList {
    private DNode head;
    private DNode tail;

    public DoublyLinkedList() {
        head = tail = null;
    }

    // Insert at head
    public void insertAtHead(int value) {
        DNode newNode = new DNode(value);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    // Insert at tail
    public void insertAtTail(int value) {
        DNode newNode = new DNode(value);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Delete by value
    public void deleteByValue(int value) {
        DNode current = head;
        while (current != null && current.data != value) {
            current = current.next;
        }

        if (current == null) return;

        if (current.prev != null) current.prev.next = current.next;
        else head = current.next; // deleted head

        if (current.next != null) current.next.prev = current.prev;
        else tail = current.prev; // deleted tail
    }

    // Traverse forward
    public void traverseForward() {
        DNode current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Traverse backward
    public void traverseBackward() {
        DNode current = tail;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.prev;
        }
        System.out.println("null");
    }
}
