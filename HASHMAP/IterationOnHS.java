import java.util.*;

public class IterationOnHS {
    public static void main(String args[]) {
        HashSet<String> cities = new HashSet<>();
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Noida");
        cities.add("Bengaluru");

        //Iterators
//        Iterator it = cities.iterator();
//        while(it.hasNext()) {
//            System.out.println(it.next());
//        }

        //advanced for loop
        for(String city : cities) {
            System.out.println(city);
        }
    }
}
