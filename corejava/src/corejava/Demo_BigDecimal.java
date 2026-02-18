package corejava;
import java.math.BigDecimal;
//import java.math.RoundingMode;
import java.util.Scanner;
 public class Demo_BigDecimal {
   
public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter a number in big numbers also:");
		BigDecimal a=s.nextBigDecimal();
		System.out.println("enter b number in big numbers:");
        BigDecimal b=s.nextBigDecimal();
		BigDecimal sum=a.add(b);
		BigDecimal product=a.multiply(b);
	    //  BigDecimal division=a.divide(b);
		BigDecimal subtract=a.subtract(b);

System.out.println("addition  is:" +sum);
System.out.println("multiplication is:" +product);
//System.out.println("division is:" +division);
System.out.println("subtraction is:" +subtract);
}
 }





