package week4_04_CollectionFrasmework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListIteration03 {
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList<Integer>();
        al.add(78);
        al.add(10);
        al.add(67);
        al.add(20);
        al.add(99);
        al.add(30);
        System.out.println(al);

        System.out.println("***********For loop**********");

        for(int i=0;i<al.size();i++)
        {
            System.out.println(al.get(i));
        }

        System.out.println("***********For each loop**********");

        for (Integer i:al)
        {
            System.out.println(i);
        }

        System.out.println("***********Iterator()**********");

        /*
         * iterator () is collection framework method
         *
         * iterator() return Iterator<Object>
         * Iterator interface in Java
         * 1. hasNext()
         * 2. next()
         */
        Iterator<Integer> ir=al.iterator();

        while(ir.hasNext())//hasNext() - Returns true if the iteration has more elements. (In other words, returns true if next would return an element rather than throwing an exception.)
        {
            System.out.println(ir.next());//next() - Returns the next element in the iteration.
        }

        System.out.println("***********ListIterator()**********");
        /*
         * listIterator() is only for list interface and classes
         */
        ListIterator<Integer> lr=al.listIterator();

        while(lr.hasNext())
        {
            System.out.println(lr.next());
        }

        System.out.println("**********Sort the Elements of List**********");

        /*
         * Collections is class in java and it has static method
         */

        System.out.println("Original list: "+al);
        Collections.sort(al);
        System.out.println("Sorted list: "+al);

        System.out.println("Max Element: "+Collections.max(al));
        System.out.println("Min Element: "+Collections.min(al));
    }
}
