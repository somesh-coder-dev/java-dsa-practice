import java.util.*;

public class Vector_program {
    public static void main(String[] args) {
        Vector v = new Vector<>(3, 2);
        Enumeration pValue = v.elements();
        System.out.println("Initial size: " + v.size());
        System.out.println("Initial capacity: " + v.capacity());
        v.addElement(new Integer(1));
        v.addElement(new Integer(2));
        v.addElement(new Integer(3));
        v.addElement(new Integer(4));

        System.out.println("Capacity after four additions: " + v.capacity());

        v.addElement(new Double(5.45));
        System.out.println("Current capacity: " + v.capacity() + " size: " + v.size());

        v.addElement(new Double(6.08));
        v.addElement(new Integer(7));
        System.out.println("Current capacity: " + v.capacity() + " size: " + v.size());

        System.out.println("First element: " + v.firstElement());
        System.out.println("Last element: " + v.lastElement());

        if (v.contains(1000)) {
            System.out.println("Vector contains 1000.");
        }

        System.out.print("\nPrinting array elements: \n");
        while (pValue.hasMoreElements()) {
            System.out.print(pValue.nextElement() + " ");
        }
        System.out.println();
    }
}
