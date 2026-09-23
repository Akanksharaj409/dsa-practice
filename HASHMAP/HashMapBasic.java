import java.util.HashMap;

public class HashMapBasic {

    public static void main(String args[]) {
        //create
        HashMap<String,Integer> hm = new HashMap();

        //Insert - O(1) add elmt
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);

        System.out.println(hm);

        //Get - O(1) return value of the key
        int population = hm.get("India");
        System.out.println(population);

        System.out.println(hm.get("Indonesia"));

        //ContainsKey - O(1) check any key exists in map or not
        System.out.println(hm.containsKey("India")); //true
        System.out.println(hm.containsKey("Indonesia")); //false

        //Remove - O(1) delete the key and value and return the value
        System.out.println(hm.remove("China"));
        System.out.println(hm);
        System.out.println(hm.remove("Indonesia"));
        System.out.println(hm.remove("china"));

        //size
        System.out.println(hm.size());

        //Is Empty
        System.out.println(hm.isEmpty());

        //Clear - empty the hashmap
        hm.clear();
        System.out.println(hm.isEmpty());
        System.out.println(hm);
    }
}
