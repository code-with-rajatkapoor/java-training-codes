class Phone
{
public void dial(long num)
{
System.out.println("Calling:"+num);
}
public void sms(long to,String msg)
{
System.out.println("sending sms to"+to+"Message:"+msg);
}
}

class Redmi5A extends Phone 
{
public void camera()
{
System.out.println("20 MP front camera");
}
public void battery()
{
System.out.println("4000maH battery");
}
}


class Redmi6A extends Redmi5A
{
@Override
public void camera()
{
System.out.println("40 MP front camera");
}

@Override
public void battery()
{
System.out.println("6000maH battery");
}

public void sensor()
{
System.out.println("Proximity Sensor Available");
}


}



class Test 
{
public static void main (String[]ar)
{
System.out.println("-----------Nokia Phone---------");
Phone nokia = new Phone();
nokia.dial(1234567897L);
nokia.sms(1234567897L,"Hello Java");


System.out.println("------------Redmi5A------------");
Redmi5A A5 = new Redmi5A();
A5.dial(1234567897L);

































}
}



