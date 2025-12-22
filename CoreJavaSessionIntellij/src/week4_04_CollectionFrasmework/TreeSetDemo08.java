package week4_04_CollectionFrasmework;

import java.util.ArrayList;
import java.util.TreeSet;

public class TreeSetDemo08 {
    public static void main(String[] args) {
        //sorted algorithm
        TreeSet<Integer> ts=new TreeSet<Integer>();
        ts.add(7);
        ts.add(13);
        ts.add(3);
        ts.add(9);
        ts.add(1);
        ts.add(18);
        ts.add(5);

        System.out.println(ts);
        System.out.println("Total elements: "+ts.size());

        System.out.println("Is 50 available: "+ts.contains(50));//false
        System.out.println("Is 18 available: "+ts.contains(18));//true

        //convert TreeSer to integer Array
        ArrayList<Integer> a1=new ArrayList<Integer>(ts);
        System.out.println(a1);

        System.out.println("*******************************");//another way

        ArrayList<Integer> a2=new ArrayList<Integer>();
        a2.addAll(ts);
        System.out.println(a2);
    }
}
