package ArrayLists_DS;
import java.util.ArrayList;
import java.util.Collections;

class Intro_ToArrayList {
    public static void main(String[] args) {
        // Integer | Float | String | Boolean and much more classes
        ArrayList<Integer> list = new ArrayList<>();
        // also declared by :
        // ArrayList<String> list2 = new ArrayList<String>();
        // ArrayList<Boolean> list3 = new ArrayList<Boolean>();

        // add elements t=O(1)
        list.add(0);
        list.add(2);
        list.add(3);

        System.out.println(list);

        // get elements t=O(1)
        System.out.println(list.get(0));
        // System.out.println(list.get(1));
        // System.out.println(list.get(2));

        // add element in between t=O(1)
        list.add(1, 1);
        System.out.println(list);

        // change element at any index or set element  t=O(n)
        list.set(0, 5);
        System.out.println(list);

        // delete or remove element  t=O(n)
        list.remove(3);
        System.out.println(list);

        // size of list
        System.out.println(list.size());

        // loops
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        
        // sorting
        Collections.sort(list);
        System.out.println("\n" + list);
        
        // check list contain an object  t=O(n)
        System.out.println(list.contains(2));
    }

}