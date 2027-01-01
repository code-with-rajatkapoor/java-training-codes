import java.io.*;
class Test2
 {
   public static void main(String[]ar)
   {
      try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) 
      {
        String line;

      while((line = br.readLine()) != null)
       {
         System.out.println(line);
        }
  }

catch (IOException e) 
  {
    System.out.println("File read krne mai error");
}
}
}