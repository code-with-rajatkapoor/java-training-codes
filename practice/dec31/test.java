import java.util.*;   
import java.text.*;
class Test 
{
public static void main(String[]ar)
{
Date d = new Date();  //  date ek bani bnai class h jo package se use ho rhi 
SimpleDateFormat f1 = new SimpleDateFormat("dd/MM/yyyy"); // Simple date format is also class
System.out.println(f1.format(d));



Date d2 = new Date();
System.out.println(d2);
System.out.println(d2.getTime());  //ms



Calendar c = Calendar.getInstance();
System.out.println("Year=" +c.get(Calendar.YEAR));
System.out.println("Month=" +c.get(Calendar.MONTH));
System.out.println("Day=" +c.get(Calendar.DAY_OF_MONTH));


c.add(Calendar.MONTH , 2);
System.out.println("Month=" +c.get(Calendar.MONTH));





}
}