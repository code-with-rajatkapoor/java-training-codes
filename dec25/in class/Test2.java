class User extends Exception
{
   public User(String msg)
	{
	super(msg);
	}
}
class Test2
{
  public static void main(String []ar) 
	{
	int age = 17;
	try
	{
	  if(age<18)
	     throw new User("Age is not Valid for Vote!.");
	}
	catch(User u)
	{
	    System.err.println(u.getMessage());
	}
	}
}