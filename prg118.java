import pack1.D;
class A
{
    int def1=100;
    private int pri1=100;
    protected int pro1=100;
    public int pub1=100;
void displayA()
{
    System.out.println("Default: " + def1);
    System.out.println("Private: " + pri1);
    System.out.println("Protected: " + pro1);
    System.out.println("Public: " + pub1);

}
}

class B extends A{
    void displayB()
{
    System.out.println("Default: " + def1);
    //System.out.println("Private: " + pri1);//Error
    System.out.println("Protected: " + pro1);
    System.out.println("Public: " + pub1);
}
}
class C{
     void displayC()//Same package non sub class
{
    A obja=new A();
    System.out.println("Default: " + obja.def1);
    //System.out.println("Private: " + pri1);
    System.out.println("Protected: " + obja.pro1);
    System.out.println("Public: " + obja.pub1);
}
}
class E extends D{
    void displayE(){
    //System.out.println("Default: " + def2);
    // System.out.println("Private: " + pri2);
    System.out.println("Protected: " + pro2);
    System.out.println("Public: " + pub2);
    }
}
class Main3
{
    public static void main(String args[])
    {
        System.out.println("------ A Class ---------");
        A a=new A();
        a.displayA();
        System.out.println("------ B Class ---------");
        B b=new B();
        b.displayB();
        System.out.println("------ C Class ---------");
        C c=new C();
        c.displayC();
        System.out.println("------ E Class ---------");
        E e=new E();
        e.displayE();
    }
}