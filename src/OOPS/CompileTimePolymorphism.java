package OOPS;

public class CompileTimePolymorphism {
    void myMethod(int a) {
    	System.out.println("Value of a is " + a);
    }
    void myMethod(int a,int b) {
    	System.out.println("Value of a is " + a + " and value of b is " + b);
    }
    void myMethod(String a) {
    	System.out.println(a);
    }
	public static void main(String[] args) {
		CompileTimePolymorphism Obj=new CompileTimePolymorphism();
		Obj.myMethod(5);
		Obj.myMethod(3, 7);
		Obj.myMethod("Iam a String");

	}

}
