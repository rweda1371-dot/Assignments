package assignment_1;

import java.util.Arrays;

public class Assignment1_OddQuestions {

    // 1. Write a program to clone an array

    public static int[] cloneArray(int[] original) {
        if (original == null) return null;
        int[] copy = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }
        return copy;
    }

    // 3. Write a program in Java to remove a specific element from an array

    public static int[] removeSpecificElement(int[] arr, int element) {
        int count = 0;
        for (int num : arr) {
            if (num == element) count++;
        }
        if (count == 0) return arr;

        int[] result = new int[arr.length - count];
        int index = 0;
        for (int num : arr) {
            if (num != element) {
                result[index++] = num;
            }
        }
        return result;
    }

    // (Singly & Circular Node)

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // 5. Write a function to concatenate two linked lists

    public static Node concatenateLists(Node head1, Node head2) {
        if (head1 == null) return head2;
        if (head2 == null) return head1;

        Node current = head1;
        while (current.next != null) {
            current = current.next;
        }
        current.next = head2;
        return head1;
    }

    // 7. Write a function to search for element in singly linked list and return its position

    public static int searchSinglyList(Node head, int target) {
        Node current = head;
        int position = 1;
        while (current != null) {
            if (current.data == target) {
                return position;
            }
            current = current.next;
            position++;
        }
        return -1;
    }


    // 9. Write a function to remove at specific position from singly linked list


    public static Node removeAtPositionSingly(Node head, int position) {
        if (head == null || position < 1) return head;

        if (position == 1) {
            return head.next;
        }

        Node current = head;
        for (int i = 1; current != null && i < position - 1; i++) {
            current = current.next;
        }

        if (current == null || current.next == null) {
            return head;
        }

        current.next = current.next.next;
        return head;
    }

    // (Doubly Linked List Node)

    static class DNode {
        int data;
        DNode prev, next;

        DNode(int data) {
            this.data = data;
        }
    }


    // 11. Write a function to traverse a doubly linked list in reverse and print all the elements

    public static void printDoublyReverse(DNode head) {
        if (head == null) return;

        DNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }


        while (tail != null) {
            System.out.print(tail.data + " ");
            tail = tail.prev;
        }
        System.out.println();
    }

    // 13. Write a function to insert a node at a specific position in a circular linked list

    public static Node insertAtPositionCircular(Node head, int data, int position) {
        Node newNode = new Node(data);

        if (head == null) {
            if (position == 1) {
                newNode.next = newNode;
                return newNode;
            }
            return null;
        }

        if (position == 1) {
            Node tail = head;
            while (tail.next != head) {
                tail = tail.next;
            }
            newNode.next = head;
            tail.next = newNode;
            return newNode;
        }

        Node current = head;
        for (int i = 1; i < position - 1 && current.next != head; i++) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;
        return head;
    }

    // 15. Write a function to search for an element in a circular linked list

    public static int searchCircularList(Node head, int target) {
        if (head == null) return -1;

        Node current = head;
        int position = 1;
        do {
            if (current.data == target) {
                return position;
            }
            current = current.next;
            position++;
        } while (current != head);

        return -1;
    }

    // دالة Main لاختبار جميع الدوال والتأكد من عملها بدون أخطاء
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};
        System.out.println("Q1 Cloned Array: " + Arrays.toString(cloneArray(arr)));

        System.out.println("Q3 After removing 30: " + Arrays.toString(removeSpecificElement(arr, 30)));

        Node list1 = new Node(1);
        list1.next = new Node(2);
        Node list2 = new Node(3);
        list2.next = new Node(4);
        Node merged = concatenateLists(list1, list2);
        System.out.println("Q7 Position of 3: " + searchSinglyList(merged, 3));
        merged = removeAtPositionSingly(merged, 2);
        System.out.println("Q9 Position of 3 after removing pos 2: " + searchSinglyList(merged, 3));

        DNode d1 = new DNode(100);
        DNode d2 = new DNode(200);
        DNode d3 = new DNode(300);
        d1.next = d2; d2.prev = d1;
        d2.next = d3; d3.prev = d2;
        System.out.print("Q11 Doubly Reverse: ");
        printDoublyReverse(d1);

        Node cHead = insertAtPositionCircular(null, 10, 1);
        cHead = insertAtPositionCircular(cHead, 20, 2);
        cHead = insertAtPositionCircular(cHead, 15, 2);
        System.out.println("Q15 Position of 15 in Circular List: " + searchCircularList(cHead, 15));
    }
}
