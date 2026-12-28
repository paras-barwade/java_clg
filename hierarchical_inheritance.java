class A
{
     void show_A()
     {
        System.out.println("this is class A");
    }
}
class B extends A 
{
     void show_B()
     {
        System.out.println("this is class B");
    }
}
 class C extends A
  {
     void show_C()
     {
        System.out.println("this is class c");
    }

}
class hierarchical_inheritance
{
    public static void main(String[] args) 
    {

        B obj1= new B();
        obj1.show_A();
        obj1.show_B();

        C obj2 = new C();
        obj2.show_A();
        obj2.show_C();

    }
}
    
