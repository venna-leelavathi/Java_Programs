package corejava;
import java.math.BigInteger;
import java.util.Scanner;
public class Demo1 {
	BigInteger a;
	BigInteger b;

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter a number in big numbers also:");
		BigInteger a=s.nextBigInteger();
		System.out.println("enter b number in big numbers:");
        BigInteger b=s.nextBigInteger();
		BigInteger sum=a.add(b);
		BigInteger product=a.multiply(b);
		BigInteger division=a.divide(b);
		BigInteger subtract=a.subtract(b);
		BigInteger modulus=a.mod(b);

System.out.println("addition  is:" +sum);
System.out.println("multiplication is:" +product);
System.out.println("division is:" +division);
System.out.println("subtraction is:" +subtract);
System.out.println("modulo is:" +modulus);

	}

}
