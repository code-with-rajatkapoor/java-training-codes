import java.io.*;
class Test 
 {
   public static void main(String[]ar) throws IOException 
    {
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter ur Name");
        String name = br.readLine();

        System.out.println("Enter ur age");
        int age = Integer.parseInt(br.readLine());

        System.out.println(name);
        System.out.println(age);
        
br.close();
     }
}