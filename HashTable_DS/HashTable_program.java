import java.util.Enumeration;
import java.util.Hashtable;

public class HashTable_program {
    public static void main(String[] args) {
        // create a hash map
        Hashtable balance = new Hashtable<>();
        Enumeration names;
        String str;
        double bal;

        balance.put("Somesh", new Double(3434.34));
        balance.put("Samosa", new Double(123.22));
        balance.put("Dasiy", new Double(1378.00));
        balance.put("Motu", new Double(99.22));
        balance.put("Bheem", new Double(-19.0845));

        // show all balances in hash table.
        names = balance.keys();
        while (names.hasMoreElements()) {
            str = (String) names.nextElement();
            System.out.println(str + ": " + balance.get(str));

        }
        System.out.println();
        // Deposit 1,000 into Somesh's account
        bal = ((Double) balance.get("Somesh")).doubleValue();
        balance.put("Somesh", new Double(bal + 1000));
        System.out.println("Somesh's new balance: " + balance.get("Somesh"));
    }
}
