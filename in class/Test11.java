class Animal
{

}

class PetAnimal extends Animal
{

}

class WildAnimal extends Animal
{


}
class Dog extends PetAnimal
{

}
class Lion extends WildAnimal
{

}
 

class Test2 		//java.lang.Object
{
   public static void main(String []ar)
	{
	
	   Parent c;            // reference Variable
	           c = new Child();   // c is an Object
	  Object o= new Test2();
	}
}