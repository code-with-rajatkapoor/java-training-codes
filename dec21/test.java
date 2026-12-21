class Student
{
private int roll_no;
private String name;
private String stream;
public void setDetails(int roll_no, String name, String stream)
{
this.roll_no=roll_no;
this.name=name;
this.stream=stream;
}

public void getDetails()
{
System.out.println("Student roll_no:"+roll_no);
System.out.println("Student name:"+name);
System.out.println("Student stream:"+stream);
}

}


class Test 
{
public static void main(String[]ar)
{
Student []student = new Student[3];
for (int i=0;i<student.length;i++)
{
student[i]=new Student();
student[i].setDetails(i+2,"rajat","commerce");
}
for(int i=0;i<student.length;i++)
{
student[i].getDetails();
}
}
}