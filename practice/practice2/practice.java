
class Practice
{
  public void sum(int x, int y)
	{
	System.out.println("Addition 1 = "+(x+y));
	}

 public void sum(int x, int y , int z)
	{
	System.out.println("Addition 2  = "+(x+y+z));
	}

 public void sum(float x, float y)
	{
	System.out.println(" Float Addition 3 = "+(x+y));
	}


 public void sum(long x, long y)
	{
	System.out.println(" Long Addition 4 = "+(x+y));
	}



 public void sum(double x, double y)
	{
	System.out.println(" Double Addition 5 = "+(x+y));
	}

 public void sum(int x, double y)

	{
	System.out.println("Addition 6  = "+(x+y));
	}


 public void sum(double x, int y)
	{
	System.out.println("Addition 7  = "+(x+y));
	}


 public static void main(String []ar)
	{
	  Practice obj = new Practice();
		obj.sum(10.7F,20.8F);
	}


}



class Redmi
{
public void display()
{
System.out.println("Basic Display");
}
}

class Redmi2 extends Redmi
{
public void battery()
{
System.out.println("Silver battery");
}
}

class Redmi3 extends Redmi2
{
public void battery()
{
System.out.println("Gold battery");
}
public void camera()
{
System.out.println("Basic camera");
}
public void display()
{
System.out.println("Premium Display");
}
}


class Practice2
{
public static void main(String[]ar)
{
Redmi ip = new Redmi();
ip.display();
Redmi2 ips = new Redmi2();
ips.battery();
ips.display();
Redmi3 ipx = new Redmi3();
ipx.camera();
ipx.battery();
ipx.display();
}
}


// Constructor 
class Practice3
{
System.out.println("Default Constructor");
}
public Practice3(String name)
{
System.out.println("Constructor loaded"+name);
}
public Practice3(String name, String city)
{
System.out.println("Constructor laoded"+name+"from"+city);
}
public static void main(String[]ar)
{
Practice3 p = new Practice3();
}
}



