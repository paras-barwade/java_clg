import java.util.Vector;

class vector_methods
{
    public static void main(String[] args) {
        Vector v = new Vector(); 

        v.add("apple");
        v.add("orange");
        v.add("mango");

      
      System.out.println("element:"+v);

      v.addElement("banana");
      System.out.println("After addElemnt:"+v);

      System.out.println("1st element:"+v.firstElement());

      System.out.println("last element:"+v.lastElement());

      System.out.println("size:"+v.size());

      System.out.println("element at index 1:"+v.get(1));

      v.remove("mango");
      System.out.println("after remove:"+v);

      System.out.println("is vector is empty:"+v.isEmpty());
      
        
    }
}