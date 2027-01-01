import java.util.*;
import java.text.*;
class Test
{
//
public static void main(String []ar)
	{
	Date d = new Date();	
	SimpleDateFormat f1 = new SimpleDateFormat("dd/MM/yyyy");
			System.out.println(f1.format(d));
	/*
	Date d = new Date();	
	System.out.println(d);
	System.out.println(d.getTime());   //ms
	Calendar c= Calendar.getInstance();
	System.out.println("Year="+c.get(Calendar.YEAR));	
	System.out.println("Month="+c.get(Calendar.MONTH));	
	System.out.println("Day="+c.get(Calendar.DAY_OF_MONTH));	
	// Add / Modify Date
	//c.add(Calendar.MONTH , 2);
	//System.out.println("Month="+c.get(Calendar.MONTH));	
	*/
	}
}
