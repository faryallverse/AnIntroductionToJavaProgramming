public class Prints implements Printable{


	public void print(){
		System.out.println("How you doin'?");
	}

	public static void main(String[] args){
		Printable o1 = new Prints();
		o1.print();
	}

}