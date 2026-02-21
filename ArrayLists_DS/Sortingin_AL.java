package ArrayLists_DS;

import java.util.ArrayList;
import java.util.Collections;

public class Sortingin_AL {
    public static void main(String[] args) {
         ArrayList<Integer> list = new ArrayList<>();
         list.add(4);
        list.add(1);
        list.add(5);
        list.add(3);
        list.add(2);

        System.out.println(list);

        // sorting in ascending order
        Collections.sort(list);
        System.out.println(list);

        // sorting in reverse order
        Collections.sort(list,Collections.reverseOrder());

        // sorting an list between range in ascending order
        // Collections.sort(list,0,5);
        System.out.println(list);

    }
}
