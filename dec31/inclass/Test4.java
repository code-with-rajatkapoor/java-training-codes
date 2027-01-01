	//java Collections package and classes
import java.util.*;
class Test4
{
   public static void main(String []ar)
	{
       
LinkedList list1= new LinkedList();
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
	list1.addFirst(5002);
	System.out.println(list1);	
	System.out.println("After Adding New Value , Size = "+ list1.size());
	list1.removeFirst();
	System.out.println("After Removing First Value , Size = "+ list1.size());
	System.out.println(list1);	

	list1.removeLast();
	System.out.println("After Removing Last Value , Size = "+ list1.size());
	System.out.println(list1);
	list1.add(1,1900);	
	System.out.println("After adding 1 Index Value , Size = "+ list1.size());
	System.out.println(list1);



	}
}