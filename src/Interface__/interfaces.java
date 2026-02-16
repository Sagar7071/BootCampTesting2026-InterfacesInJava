package Interface__;
interface FirstInterface{
	public void my_Method() ;
}
interface SecondInterface{
	public void my_otherMethod() ;
}

class demoClass implements FirstInterface , SecondInterface{
	public void my_Method() {
		System.out.println("Enter some Text...");
	}
	public void my_otherMethod() {
		System.out.println("Enter some other text...");
	}
}
public class interfaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		demoClass myobj = new demoClass();
        myobj.my_Method();
        myobj.my_otherMethod();

	}

}
