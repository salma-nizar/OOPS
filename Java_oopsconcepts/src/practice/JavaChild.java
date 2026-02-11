package practice;


public class JavaChild extends JavaParent {
	
@Override
	public void display() {
		// TODO Auto-generated method stub
	System.out.println("child class method");
		super.display();
	}
public void sum(int a,int b)
{
	System.out.println(a+b);
	super.sum(3, 5);
}

public static void main(String [] args) {
	JavaChild c=new JavaChild();
	c.display();
	c.sum(7, 4);
}





}	
