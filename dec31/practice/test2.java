interface commerce 
  {
    public void show();
  }
interface science 
 {
  public void display(commerce c);
 }

class Test2
  {
    science sci = new science()
     {
       public void display(commerce co)
        {
         co.show();
        }
   };

public static void main(String[]ar)
 {
   Test2 t = new Test2();
   t.sci.display(new commerce()
     {
       public void show()
        {
          System.out.println("Anonymous interface by an argument calling");
        }
     });

Test2 t2 = new  Test2();
t2.sci.display(new commerce()
 {
   public void show()
    {
      System.out.println("Next Calling");
    }
});


}
}