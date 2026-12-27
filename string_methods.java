

public class string_methods {
    public static void main(String[] args) 
    {
        String s1 ="Hello Java";
        String s2 ="Hello";
        String s3 ="Java";

            System.out.println("Orignal string:"+s1);
            System.out.println("length :"+ s1.length());
            System.out.println("char At :"+ s1.charAt(1));
            System.out.println("substring :"+ s1.substring(6));
            System.out.println("uppercase :"+ s1.toUpperCase());
            System.out.println("lowercase :"+ s1.toLowerCase());
            System.out.println("equals :"+ s2.equals(s3));
            System.out.println("equals ignor case:"+ s1.equalsIgnoreCase("hello java"));
            System.out.println("concat :"+ s2.concat(s3));
            System.out.println("contains :"+ s1.contains("Java"));
            System.out.println("start with :"+ s1.startsWith("Hello"));
            System.out.println("end with :"+ s1.endsWith("Java"));
            System.out.println("index of :"+ s1.indexOf('a'));
            System.out.println("last index of:"+ s1.lastIndexOf('a'));
            System.out.println("replace :"+ s1.replace('a', 'o'));
            System.out.println("trim :"+"Hello".trim());
            System.out.println("is empty :"+ s1.isEmpty());
            System.out.println("compare to :"+ s2.compareTo(s3));
            System.out.println("to string :"+ s1.toString());


    }
}
