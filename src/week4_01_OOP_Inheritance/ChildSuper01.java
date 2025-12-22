package week4_01_OOP_Inheritance;

public class ChildSuper01 extends ParentSuper01 {

	int cid=201;
	
	public void childIncome()
	{
		System.out.println("Parent id is: "+super.pid);
		super.parentIncome();
		System.out.println("Child id is: "+cid);
		System.out.println("Child income is: $80000");
	}
	
	public ChildSuper01()
	{
		super();// to call parent constructor
		System.out.println("Default child constructor calling!");
	}
	
	public static void main(String[] args) {
		
		ChildSuper01 c1=new ChildSuper01();
		c1.childIncome();
		
	}

}
