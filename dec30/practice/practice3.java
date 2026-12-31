abstract class School
 {
   public abstract void fees();
 }

class A
 {
   School sci = new School()
    {
      public void fees()
       {
         System.out.println("Science Fees 80000");
        }
     };

School comm = new School()
  {
    public void fees()
      {
        System.out.println("Commerce fees 70000");
       }
     };
}

class Practice3
 {
   public static void main(String[]ar)
    {
      A x = new A();
      x.sci.fees();
      x.comm.fees();
    }
}