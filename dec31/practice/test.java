interface display 
{
 public void quality();
}

class Phone 
 {
   display redmi = new display()
    {
      public void quality()
       {
         System.out.println("Redmi Display");
        }
     };
    display iphone = new display()
      {
        public void quality()
         {
           System.out.println("Iphone Display");
        
         }


};


}


class Test 
 {
   public static void main(String[]ar)
     {
      Phone p = new Phone();
       p.redmi.quality();
       p.iphone.quality();
     }
} 
             