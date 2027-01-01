import java.util.*;
class Test4
{
public static void main(String[]ar)
{
ArrayList<String> friends = new ArrayList<>();
friends.add("Aman");
friends.add("Raman");
friends.add("Mahesh");
friends.add("Raman");
System.out.println(friends.size());


System.out.println(friends.get(0));
System.out.println(friends.get(1));
System.out.println(friends.get(2));
System.out.println(friends.get(3));

friends.set(1, "Ramesh");
System.out.println(friends);

friends.remove(3);
System.out.println(friends);

System.out.println(friends.size());
}
}