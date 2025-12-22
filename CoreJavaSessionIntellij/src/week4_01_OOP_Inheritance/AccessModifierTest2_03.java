package week4_01_OOP_Inheritance;

import week2.AccessModifierTest1_12;
import week4_02.AccessModifierProtected01;

public class AccessModifierTest2_03 extends AccessModifierProtected01 {
    public static void main(String[] args) {

        AccessModifierProtected01 a1=new AccessModifierProtected01();
        System.out.println(a1.name);//I can access only public data. default, private not

        /*
         * Protected modifier - you can access data in different package only with subclass
         */

        AccessModifierTest2_03 t1=new AccessModifierTest2_03();
        System.out.println(t1.acno);//protected
        System.out.println(t1.name);//public

    }

}
