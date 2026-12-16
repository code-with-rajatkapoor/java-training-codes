
// Constructor 
class Practice3
{
public Practice3()
{
System.out.println("Default Constructor");
}
public Practice3(String name)
{
System.out.println("Constructor loaded" +name);
}
public Practice3(String name, String city)
{
System.out.println("Constructor laoded"+name+"from"+city);
}
public static void main(String[]ar)
{
Practice3 p = new Practice3();
Practice3 p2 = new Practice3("rajat");
Practice3 p3 = new Practice3("rajat","kanpur");
}
}
