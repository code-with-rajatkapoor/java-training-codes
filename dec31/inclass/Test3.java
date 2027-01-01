//java Collections package and classes
import java.util.*;
class Test3
{
   public static void main(String []ar)
	{
ArrayList list1= new ArrayList();
	System.out.println("Size = "+ list1.size());
	list1.add(1001);
	list1.add(1002);
	list1.add("Computer");
	list1.add(1004);
	list1.add(1005);
	System.out.println("Size = "+ list1.size());
	System.out.println(list1);
	list1.remove("Computer");
	System.out.println(list1);	
	System.out.println("Size = "+ list1.size());
	}
}