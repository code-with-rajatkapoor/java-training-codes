class Demo 
{


public final void show()
{
System.out.println("Parent Class Demo");
}


public static void display()
{
System.out.println("Display Demo class");
}


public static void show2()
{
System.out.println("Show2 from parent class Demo");
}



}

// overriding is not possible with final and static member 
// if both members are static then dynamic hiding is possible 
// static -> overhiding , non-static -> overriding


class Test extends Demo 
{


public static void display()
{
System.out.println("Display from Class Test");
}




public static void show2()
{
System.out.println("Display from class Test");
}



public static void main(String[]ar)
{
Demo d = new Test();
d.show();
d.show2();
d.display();
Test t = new Test();
t.show2();
t.display();
}




}



