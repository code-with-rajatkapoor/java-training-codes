interface Greeting {
 void sayHello();
}

class Outer4 {
   public static void main(String[]ar) {
     Greeting g = new Greeting(){
         public void sayHello() {
          System.out.println("Hello");
}
};
g.sayHello();
}
}
