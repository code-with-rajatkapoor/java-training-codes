class Employee
{
   private int id;
   private String  name;
   private String  dept;
	public void setDetails(int id , String name , String dept)
		{
		   this.id=id;
		   this.name=name;
		   this.dept=dept;
		}

	public void getDetails()
		{
		  System.out.println("Emp Id : "+ id);
		  System.out.println("Emp Name : "+ name);
		  System.out.println("Emp Department : "+ dept);
		}


}

class Test2
{
  public static void main(String []ar)
	{
	  Employee []emp = new Employee[3];
	  for(int i= 0 ; i< emp.length ; i++)
		{
		  emp[i]=new Employee();
	  	  emp[i].setDetails(i+1, "aman", "Sales");
		}

	  for(int i= 0 ; i< emp.length ; i++)
		{
	  	  emp[i].getDetails();
		}

	}
}
