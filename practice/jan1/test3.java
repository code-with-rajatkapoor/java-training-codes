import java.io.*;
class Test3
{
 public static void main(String[]ar) throws IOException 
{
 try (BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"))) {
bw.write("Hello JAVA");
}
}
}