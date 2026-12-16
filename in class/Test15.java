class Parent
{

    public Parent()
	{
	System.out.println("Parent Class Constructor...");
	}

    public Parent(int x)
	{
	System.out.println("Parent Class Constructor..." +x);
	}

}

class Child extends Parent
{
    public Child()
	{
	System.out.println("Child Class Constructor...");
	}

    public Child(int x)
	{
	super(x);
	System.out.println("Child Class Constructor..." + x);
	}

}
class Test2
{

public static void main(String []ar)
	{
	//Parent p = new Parent();
	  Child c = new Child(100);
	}
}




