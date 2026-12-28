class A{
     void show_A(){
        System.out.println("this is class A");
    }
}
class B extends A {
     void show_B(){
        System.out.println("this is class B");
    }
}
class C extends B{
     void show_C(){
        System.out.println("this is class C");
    }

}
class multilevel_inheritance
{
    public static void main(String[] args) {

        C obj = new C();
        obj.show_A();
        obj.show_B();
        obj.show_C();

        }
    }
    
