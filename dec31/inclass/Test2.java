interface csjmu
{
  public void show();
}
interface aktu
{
  public void disp(csjmu c);
}
class Test2
{

aktu ak = new aktu(){
	public void disp(csjmu cs)
	{
		cs.show();
	}
};



   public static void main(String []ar)
	{
Test2 t= new Test2();
	t.ak.disp(new csjmu(){
		public void show()
			{
		 System.out.println("Annonymous Interface by an argument calling");	
			}
	});

Test2 t2= new Test2();
	t2.ak.disp(new csjmu(){
		public void show()
			{
		 System.out.println("Next Calling...");	
			}
	});



	}
 }