
import java.util.concurrent.CountDownLatch;


public class string_buffer {
    public static void main(String[] args)
     {
        StringBuffer sb = new StringBuffer("Hello");

        System.out.println("Original sting :"+sb);

        sb.append("Java");
        System.out.println("Append:"+sb);

        sb.insert(5, "World");
        System.out.println("Insert:"+ sb);

        sb.replace(6, 11, "India");
        System.out.println("repalce:"+sb);

        
        sb.delete(5, 11);
        System.out.println("delete:"+ sb);

        
        sb.reverse();
        System.out.println("reverse:"+ sb);

    
        System.out.println("length:"+ sb.length());

        System.out.println("capacity:" + sb.capacity());

        System.out.println("char At" + sb.charAt(1));

        sb.setCharAt(index, ch);
        System.out.println();
    }
    
}
