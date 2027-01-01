interface exam
{
  public void result();
}
class College
{
    exam bca = new exam(){
	public void result()
	{
	System.out.println("BCA Result");
	}

};
    exam bba = new exam(){
	public void result()
	{
	System.out.println("BBA Result");
	show();
	}
	
	public void show()
	{
	System.out.println("show");
	}

};


}

class Test
{
   public static void main(String []ar)
	{
	College c = new College();
		c.bba.result();

	}
 }