package LinkedList_DS;

public class LL {
    int size;

    // creating a node:
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    // declaring head of list:
    static Node head;

    // inserting node in list

    // :at beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;

    }

    // :at middle
    public void addMiddle(int data) {
        if (head == null) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node currNode = head, slow = head, fast = head;
        while (fast != null) {
            currNode = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        currNode.next = newNode;
        newNode.next = slow;

    }

    // :at last
    public void addLast(int data) {
        if (head == null) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode;

    }

    // print list
    public void printList() {
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + "-> ");
            currNode = currNode.next;
        }
        System.out.println("Null");
    }

    // return size of list
    public int sizeofList() {
        return size;
    }

    // checking list is empty
    public boolean isEmpty() {
        return head == null;
    }

    // delete elements inlist

    // : at beginning
    public void removeFirst() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        head = head.next;
        size--;
    }

    // : at last
    public void removeLast() {
        if (head == null) {
            System.out.println("list is empty");
            return;
        }
        Node currNode = head, prevNode = null;
        while (currNode.next != null) {
            prevNode = currNode;
            currNode = currNode.next;
        }
        prevNode.next = null;
        size--;
    }

    // iterative searching
    public int iterativeSearch(int key) {
        if (head == null) {
            return -1;
        }
        Node currNode = head;
        int pos = 0;
        while (currNode.data != key) {
            pos++;
            if (currNode.next == null) {
                return -1;
            }
            currNode = currNode.next;
        }
        return pos;

    }

    // recursive search
    public int helper(Node head, int key) {
        if (head == null) {
            return -1;
        } else if (head.data == key) {
            return 0;
        }
        int idx = helper(head.next, key);
        if (idx == -1) {
            return -1;
        }
        return idx + 1;
    }

    public int recursiveSearch(int key) {
        return helper(head, key);
    }

    public static void main(String[] args) {
        LL list = new LL();
        list.addLast(4);
        list.addLast(5);
        list.addFirst(3);
        list.addFirst(2);
        list.addMiddle(11);
        list.addMiddle(21);
        list.printList();
        // System.out.println(list.sizeofList());
        // list.removeFirst();
        // System.out.println(list.sizeofList());
        // list.printList();
        // System.out.println(list.isEmpty());
        // list.removeLast();
        // list.printList();
        // System.out.println(list.sizeofList());

        System.out.println(list.iterativeSearch(5));
        // System.out.println(list.recursiveSearch(5));

    }

}