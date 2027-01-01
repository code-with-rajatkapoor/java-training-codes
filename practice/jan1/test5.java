import java.util.*;
class Test5 
{
public static void main(String[]ar)
{
HashMap<String, Integer> marks = new HashMap<>();
marks.put("Rajat", 92);
marks.put("Mist" , 78);
marks.put("Nexxsy", 88);

System.out.println(marks.get("Mist"));

marks.put("Mist", 95);


System.out.println(marks.get("Mist"));


if (marks.containsKey("Rajat"))
{
System.out.println("Rajat exists");
}

marks.remove("Nexxsy");

for(String student : marks.keySet()) 
{
System.out.println(student+ "="+marks.get(student));

}
}
}