package HierarchichalInheritence;

public class Daughter extends Father {
	public void daughterMethod() {
		System.out.println("This is Daughter Method");
	}

	public static void main(String[] args) {
		Daughter d = new Daughter();
		d.daughterMethod();
		d.fatherMethod();

	}

}
