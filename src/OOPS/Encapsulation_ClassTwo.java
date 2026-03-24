package OOPS;

public class Encapsulation_ClassTwo {

	public static void main(String[] args) {
		Encapsulation_ClassOne Obj=new Encapsulation_ClassOne();
		//  setting values of the variables
		Obj.setAge(30);
		Obj.setName("Reshmi kumar");
		// getting values of the variables
        System.out.println("My name is " + Obj.getName());
        System.out.println("My age is " + Obj.getAge());
	} 

}
