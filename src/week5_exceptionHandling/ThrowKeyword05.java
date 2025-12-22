package week5_exceptionHandling;

public class ThrowKeyword05 {
    public static void main(String[] args) throws StringIsNullException05 {
        String s1=null;
        if(s1==null)
        {
            throw new StringIsNullException05("String is null!");
        }
    }
}
