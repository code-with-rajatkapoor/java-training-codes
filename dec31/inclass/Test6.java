//java Collections package and classes
import java.util.*;
class Test6
{
   public static void main(String []ar)
	{
	HashMap hm = new HashMap();
		hm.put("101","Mouse");       
		hm.put("102","Cpu");
		hm.put("103","RAM");
		hm.put("104","Monitor");
		hm.put("105","Keyboard");
	System.out.println(hm);
		hm.remove("104");
	System.out.println(hm);
	}
}