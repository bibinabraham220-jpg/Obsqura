package HierarchichalInheritence;

public class Son extends Father {
	public void sonMethod() {
	System.out.println("This is Son Method");
	}
	public static void main(String[] args) {
	Son s = new Son();
	s.fatherMethod ();
	s.sonMethod();
	
			

	}

}
