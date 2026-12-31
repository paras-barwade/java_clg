public class student {
    int roll;
    String name;
     student() {
        roll=123;
        name="paras";
    }
     student(int r, String n){
        roll=r;
        name=n;
    }
     student(student s){
        roll=s.roll;
        name=s.name;
    }
    void display(){
        System.out.println("roll no :"+roll);
        System.out.println("name:"+name);
    }
        
    public static void main(String[] args) {

        student s1 =new student();
        System.out.println("Default counstructor:");
        s1.display();

        student s2 =new student(123,"om");
        System.out.println("Parameterized counstructor:");
        s2.display();

        student s3 =new student(s2);
        System.out.println("copy counstructor:");
        s1.display();


        
    }
    
}
