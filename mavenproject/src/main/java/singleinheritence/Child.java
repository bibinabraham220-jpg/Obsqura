package singleinheritence;

public class Child extends Parent {
public void childMethod() {
	System.out.println ("This is Child Method");
}
	public static void main(String[] args) {
Child c = new Child();
c.childMethod();
c.parentMethod();

	}

}
