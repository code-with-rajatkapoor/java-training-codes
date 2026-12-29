class Outer2 {
 private int secret = 100;

 class Inner {
  void reveal() {
    System.out.println("Private data =" +secret);
}
 }
  }

class Practice2 {
  public static void main(String[]ar) {
   Outer2 out = new Outer2();
   Outer2.Inner in = out.new Inner();
   in.reveal();
 }
}
