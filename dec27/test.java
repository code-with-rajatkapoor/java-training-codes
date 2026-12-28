class User extends Exception 
{
public User(String msg)
{
super(msg);
}
}

class Test2
{
public static void main(String[]ar)
{
int age=19;
try 
{
if(age<18)
throw new User("Age is not valid for Vote!");
}
catch(User u)
{
System.out.println(u.getMessage());
}
System.out.println("Age is Valid for vote");
}
}