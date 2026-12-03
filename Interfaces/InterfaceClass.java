public class InterfaceClass implements JavaInterface{

//a single class can implement multiple interfaces separated by commas.

	public void method1(){
		System.out.println("Implementation of method 1 from the interface.");
	}

	public void method2(){
		System.out.println("Implementation of method 2 from the interface.");
	}

	public static void main(String[] args){

	/*You cannot directly instantiate an interface in Java because interfaces do not have constructors or method implementations
	(e.g., new MyInterface() will cause a compiler error).
	You can create an object that implements the interface and assign it to an interface reference variable.*/

	InterfaceClass o1 = new InterfaceClass();
	o1.method1();
	o1.method2();

	}
}
