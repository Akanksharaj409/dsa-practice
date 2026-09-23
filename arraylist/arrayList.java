import java.lang.reflect.Array;
import java.util.*;
import java.util.Collections;

public class arrayList {
public static void swap(ArrayList<Integer> list, int idx1, int idx2) {
    int temp = list.get(idx1);
    list.set(idx1, list.get(idx2));
    list.set(idx2, temp);
}


    public static void main(String args[]) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<Boolean> list3 = new ArrayList<>();

        //add operation
        list.add(2);  //O(1)
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);

//        int idx1 = 1, idx2 = 3;
        System.out.println("before sorting: " + list);
//        swap(list, idx1, idx2);
        Collections.sort(list);
        System.out.println("after sorting: " + list);

        Collections.sort(list, Collections.reverseOrder());
        System.out.println(list);

//       int max = Integer.MIN_VALUE;
//
//        for(int i=0; i<list.size(); i++) {
//            //if(list.get(i) > max) {
//            //    max = list.get(i);
        // }
        //  OR
//            max = Math.max(max, list.get(i));
//        }
//
//        System.out.println(max);


//        System.out.println(list.size());
//
//        //print the arraylist
//        for(int i=0; i<list.size(); i++) {
//            System.out.print(list.get(i)+" ");
//        }
//        System.out.println();
//
//        //Reverse print
//        for(int i=list.size()-1; i>=0; i--) {
//            System.out.print(list.get(i)+" ");
//        }
//        System.out.println();

        //get operation
//        int elmt = list.get(2);
//        System.out.println(elmt);

        //delete - O(n)
//        list.remove(2);
//        System.out.println(list);

        //set
//        list.set(2, 10);
//        System.out.println(list);

        //contains
//        System.out.println(list.contains(10));
    }

}
