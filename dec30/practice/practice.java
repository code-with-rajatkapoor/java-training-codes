class College 
{
  static class BCA 
   {
     public void fees()
      {
        System.out.println("BCA fees = 180000/-");
       }
}


class BBA 
 {
   public void fees()
    {
      System.out.println("BBA fees = 200000/-");
      }
}


public static void main(String[]ar)
 {
   College dams = new College();
   College.BCA bca = new College.BCA();
   bca.fees();
   College.BBA bba = new College().new BBA();
   bba.fees();
}
}