public interface JavaInterface{

/*An interface in Java is a completely abstract reference type used to define a contract of behaviors that implementing classes must follow.
It looks like a class, but it is not really a class.
It can have methods and variables. 
The methods declared in the interface are by default abstract. 
Abstract method: A method declared without an implementation (no method body) that acts as a blueprint for subclasses to complete. Only signature, no body.
Variables declared in an interface are public, static, and final by default.
Interfaces are used for abstraction.
The methods here do not have a body, so they have to be implemented by a class before you can access them.
The class that implements this interface must implement all the methods of this interface.
Java doesn't support multiple inheritance using interfaces.
Interfaces cannot contain constructors or instance variables.
You cannot instantiate an interface.*/

public void method1();
public void method2();

}