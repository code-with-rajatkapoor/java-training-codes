class Outer {
  static int x = 10;

 static class Nested {
   void show() {
    System.out.println("Static x =" +x);
}
 }
  } 

class Practice {
public static void main(String[]ar) {
Outer.Nested obj = new Outer.Nested();
obj.show();
}
 }