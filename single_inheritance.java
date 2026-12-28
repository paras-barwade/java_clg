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
class single_inheritance
{
    public static void main(String[] args) {

        B obj = new B();
        obj.show_A();
        obj.show_B();

        }
    }
    
