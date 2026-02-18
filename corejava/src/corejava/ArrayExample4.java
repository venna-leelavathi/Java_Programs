package corejava;

public class ArrayExample4 {

	public static void main(String[] args) {
    int[] age=new int[5];
    age[1]=29;
    age[3]=37;
    age[0]=33;
    for(int i=0;i<5;++i) {
    	System.out.println("element at index"+i+":"+age[i]);
    }


	}

}
