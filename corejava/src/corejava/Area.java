package corejava;

public class Area {
	double area;
	double height;
	double base;

	public static void main(String[] args) {
		Area s= new Area();
		s.height=10;
		s.base=12;
		s.area=0.5*s.height*s.base;
		System.out.println("base is:"+s.base);
		System.out.println("height is:"+s.height);
        System.out.println("area of the triangle is:"+s.area);
	

	}

}
