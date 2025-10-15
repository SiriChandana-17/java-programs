import java.lang.*;
public class stringbuffer
{
	public static void main(String[] args)
	{
		Stringbuffer sb1 = new Stringbuffer("Hello World");
		sb1.delete(0,6);
		System.out.println(sb1);
		stringbuffer sb2 = new stringbuffer("some context");
		System.out.println(sb2);
		sb2.delete(0,sb2.length());
		System.out.println(sb2);
		stringbuffer sb3 = new stringbuffer("Hello World");
		sb3.deleteCharAt(2);
		System.out.println(sb3);
		}
}
