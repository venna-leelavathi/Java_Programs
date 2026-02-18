package corejava;

public class Student_info {
	String student_name;
	  int student_id;
	  char gender;
      double total_marks=600;
      int a;
      int b;
      int c;
      int d;
      int e;
      int f;
      int sum;
      int avg;

	public static void main(String[] args) {
	  Student_info s=new Student_info();
	  s.student_name="leela";
	  s.student_id=111;
	  s.gender='F';
	  s.a=98;
	  s.b=94;
	  s.c=92;
	  s.d=94;
	  s.e=94;
	  s.f=94;
	  s.sum=s.a+s.b+s.c+s.d+s.e+s.f;
      s.avg=(s.a+s.b+s.c+s.d+s.e+s.f)/6;
  System.out.println("student name is:" +s.student_name);
  System.out.println("student id is:" +s.student_id);
  System.out.println("student gender is:" +s.gender);
  System.out.println("student marks is:" +s.sum);
  System.out.println("student average marks is:" +s.avg);
  Student_info s1=new Student_info();
  s1.student_name="leela";
  s1.student_id=112;
  s1.gender='M';
  s1.a=98;
  s1.b=94;
  s1.c=94;
  s1.d=94;
  s1.e=94;
  s1.f=94;
  s1.sum=s1.a+s1.b+s1.c+s1.d+s1.e+s1.f;
  s1.avg=(s1.a+s1.b+s1.c+s1.d+s1.e+s1.f)/6;
System.out.println("student name is:" +s1.student_name);
System.out.println("student id is:" +s1.student_id);
System.out.println("student gender is:" +s1.gender);
System.out.println("student marks is:" +s1.sum);
System.out.println("student average marks is:" +s1.avg);



	  
	  

	}

}
