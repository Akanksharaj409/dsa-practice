import java.util.LinkedList; //JCF -> optimized

public class Classroom {
    public static void main(String args[]) {
        //create - objects int, float, boolean -> Integer, Float, Chracter
        LinkedList<Integer> ll = new LinkedList<>();

        //add
        ll.addLast(1);
        ll.addLast(2);
        ll.addFirst(0);
        //0->1->2
        System.out.println(ll); //print

        //remove
        ll.removeLast();
        ll.removeFirst();
        System.out.println(ll);
    }
}
