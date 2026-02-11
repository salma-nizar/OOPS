package practice;

public class  JavaParent2{
public static void main(String [] args) throws VotingException {
int a=15;
if (a>18)
{
	System.out.println("eligible");
}else {
	throw new VotingException("not eligible");
}
}
}