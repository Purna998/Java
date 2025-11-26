public class precedence{
	public static void main(String[]args){
		int a=3,b=2,c=1,d=8;
		int result1=a*(b+d)-c; 
	//result may be 13 without parentheses() but hierarchy/priority of bracket() comes first                 here so result will be 29
		int result2=a*b+d-c;
	//result is 13 because '*' comes first in hierarchy then after '+' and then '-'
		System.out.println("First result:"+result1);
		System.out.println("Second result:"+result2);
	}
}