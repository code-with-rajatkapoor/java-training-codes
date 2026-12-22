abstract class Student 
{
public void display()
{
}
}

class PCM extends Student
{
}

class Commerce extends Student 
{
}

class Accounts extends Commerce
{
public void display()
{
System.out.println("Accounts-Commerce");
}
}

class Chemistry extends PCM 
{
public void display()
{
System.out.println("Chemistry-PCM");
}
}

class Eco extends Commerce
{
public void display()
{
System.out.println("Eco-Commerce");
}
}


class Test 
{
public static void main (String[]ar)
{
Student[]s = new Student[3];
s[0] = new Accounts();
s[1] = new Chemistry();
s[2] = new Eco();

for(int i=0; i<3; i++)
{
if(s[i] instanceof PCM)
s[i].display();
}


}
}

