package OOPS;

public class MethodOverridingChildClass extends MethodOverridingParentClass {
	public void myMethod() {
		System.out.println("Iam a method from child class");
	}

	public static void main(String[] args) {
		
		/* When parent class reference refers to the parent class object
		Then the method of parent class (Overriden method) is called 
		*/
		MethodOverridingParentClass Obj=new MethodOverridingParentClass();
		Obj.myMethod();
		
		/* When parent class reference refers to the child class object 
		 * then the method of child class (overriding method) is called
		 * This we call as runtime polymorphism 
		 */
		
		 MethodOverridingParentClass Obj1=new MethodOverridingChildClass();
		 Obj1.myMethod();

	}

}
