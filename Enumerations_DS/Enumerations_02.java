/*Description: Enumeration

 * Enumeration Interface --> is not a data structure itself but it provides context of other data structures.
 * 
 * It defines methods which is used to enumerate(obtain one element at a time) in a collection of objects.
 * 
 * Methods of Enumeration:
 * 
 * boolean hasMoreElements():
 * when it is used , it returns true if there are still more element need to extract, and false if all elements have been extracted or enumerated.
 * 
 * 
 * Object nextElement():
 * It returns the next element or object in the enumeration as a generic Object Reference.
 */

import java.util.Vector;
import java.util.Enumeration;

public class Enumerations_02 {
    public static void main(String[] args) {
        Enumeration days;
        Vector dayNames = new Vector<>();
        dayNames.add("Sunday");
        dayNames.add("Monday");
        dayNames.add("Tuesday");
        dayNames.add("Wednesday");
        dayNames.add("Thursday");
        dayNames.add("Friday");
        dayNames.add("Saturday");
        days = dayNames.elements();

        while (days.hasMoreElements()) {
            System.out.println(days.nextElement());
        }

    }
}
