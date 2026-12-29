class Outer3 {
 public static void main(String[]ar) {
    class Local {
    void msg() {
    System.out.println("Main Method ki Local Class");
     }
  }
Local l = new Local();
l.msg();
}
}
              