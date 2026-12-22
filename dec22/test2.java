interface iphone
{
public void camera();
public void design();
public void security();
}

interface samsung
{
public void battery();
public void screen();
public void price();
}


class Phone
{
}

class Redmi extends Phone implements iphone , samsung
{

public void camera()
{
}

public void battery()
{
}


public void design()
{
System.out.println("Premium");
}


public void screen()
{
}

public void security()
{
}

public void price()
{
}

}


class Test2
{
public static void main(String[]ar)
{
Redmi r = new Redmi();
r.design();
}
}
