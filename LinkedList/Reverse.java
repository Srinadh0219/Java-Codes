import java.util.*;

class LinkedList {

  class ListNode {
    int data; // or int val (both are fine)
    ListNode next;

    ListNode(int data) {
      this.data = data;
      this.next = null;
    }
  }

  ListNode head;

  // 1️⃣ Insert at Beginning

  void insertAtBeginning(int data) {
    ListNode newListNode = new ListNode(data);
    newListNode.next = head;
    head = newListNode;

  }

  // 2️⃣ Insert at End
  void insertAtEnd(int data) {
    ListNode newListNode = new ListNode(data);
    if (head == null) {
      head = newListNode;
      return;
    }
    ListNode temp = head;
    while (temp.next != null) {
      temp = temp.next;
    }
    temp.next = newListNode;
  }
  
  // 3️⃣ Insert at Position (1-based index)
  void insertAtPosition(int data, int pos) {
    if (pos == 1) {
      insertAtBeginning(data);
      return;
    }
    ListNode newListNode = new ListNode(data);
    ListNode temp = head;

    for (int i = 1; i < pos - 1 && temp != null; i++) {
      temp = temp.next;
    }

    if (temp == null) {
      System.out.println("Invalid Position");
      return;
    }

    newListNode.next = temp.next;
    temp.next = newListNode;
  }

  // 4️⃣ Delete from Beginning
  void deleteFromBeginning() {
    if (head == null)
      return;
    head = head.next;
  }

  // 5️⃣ Delete from End
  void deleteFromEnd() {
    if (head == null || head.next == null) {
      head = null;
      return;
    }
    ListNode temp = head;
    while (temp.next.next != null) {
      temp = temp.next;
    }
    temp.next = null;
  }

  // 6️⃣ Delete by Value
  void deleteByValue(int key) {
    if (head == null)
      return;

    if (head.data == key) {
      head = head.next;
      return;
    }

    ListNode temp = head;
    while (temp.next != null && temp.next.data != key) {
      temp = temp.next;
    }

    if (temp.next != null) {
      temp.next = temp.next.next;
    }
  }

  // 7️⃣ Search (Iterative)
  boolean search(int key) {
    ListNode temp = head;
    while (temp != null) {
      if (temp.data == key)
        return true;
      temp = temp.next;
    }
    return false;
  }

  // 8️⃣ Length of Linked List
  int length() {
    int count = 0;
    ListNode temp = head;
    while (temp != null) {
      count++;
      temp = temp.next;
    }
    return count;
  }

  // 9️⃣ Reverse Linked List
  void reverse() {
    ListNode prev = null;
    ListNode curr = head;

    while (curr != null) {
      ListNode next = curr.next;
      curr.next = prev;
      prev = curr;
      curr = next;
    }
    head = prev;
  }

  // 🔟 Find Middle ListNode
  void findMiddle() {
    ListNode slow = head;
    ListNode fast = head;

    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
    }
    System.out.println("Middle: " + slow.data);
  }

  // 1️⃣1️⃣ Detect Loop
  boolean detectLoop() {
    ListNode slow = head;
    ListNode fast = head;

    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
      if (slow == fast)
        return true;
    }
    return false;
  }

  // 1️⃣2️⃣ Display List
  void display() {
    ListNode temp = head;
    while (temp != null) {
      System.out.print(temp.data + " -> ");
      temp = temp.next;
    }
    System.out.println("null");
  }
}

public class Reverse {
  public static void main(String[] args) {
    LinkedList list = new LinkedList();

    list.insertAtEnd(10);
    list.insertAtEnd(20);
    list.insertAtBeginning(5);
    list.insertAtPosition(15, 3);

    list.display();

    list.deleteByValue(20);
    list.display();

    list.reverse();
    list.display();

    list.findMiddle();
    System.out.println("Length: " + list.length());
    System.out.println("Found 15? " + list.search(15));
  }
}
