package LinkedList_DS;

import java.util.LinkedList;

public class LLinCollections_Framework {
    public static void main(String[] args) {
        // create a list
        LinkedList<Integer> ll = new LinkedList<>();

        // add 
        ll.addLast(1);
        ll.addLast(2);
        ll.addFirst(0);
        ll.add(5);// also add at end bydefault

        // print ll
        System.out.println(ll);

        // remove 
        ll.remove(0);
        ll.removeFirst();
        ll.removeLast();

        // print ll
        System.out.println(ll);

    }
}
