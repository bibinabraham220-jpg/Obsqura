package MultiLevelInheritence;

public class Son extends Father {
	public void sonMethod (int a,int b) {
		int sum = a+b;
		System.out.println(sum);
	}

	public static void main(String[] args) {
    Son s = new Son();
    s.grantFatherMethod("This is Grand Father Method");
    s.fatherMethod ("This is Father Method");
    s.sonMethod (5,6);

	}

}
