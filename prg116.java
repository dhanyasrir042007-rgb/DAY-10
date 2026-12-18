class Dept // Nested class - Dept - Outer class
{
    private static String msg = "Static msg";
    private String msg1 = "Non Static and Static msg";

    public static class Manager // static inner class
    {
        public void printMessage()
        {
            System.out.println(msg + " from Manager ");
        }
    }

    public class Emp // concrete inner class
    {
        public void display()
        {
            System.out.println(msg + " from Emp ");
            System.out.println(msg1 + "from Emp");
        }
    }
}

class Main
{
    public static void main(String args[])
    {
        // Emp.getReference of singleton example
        Dept.Manager m = new Dept.Manager();
        m.printMessage();

        Dept d = new Dept();
        Dept.Emp e = d.new Emp();
        e.display();
    }
}




1) Nested static class doesn’t need reference of Outer class,
 but Non-static nested class or Inner class requires Outer class reference.

2) Non-static nested class can access both static and non-static members of Outer class. 
A static class cannot access non-static members of the Outer class. 
It can access only static members of Outer class.