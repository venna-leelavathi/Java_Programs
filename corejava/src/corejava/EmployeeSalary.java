package corejava;

public class EmployeeSalary {
   String empname;
   int empid;
   double empsalary;
   double bonus;
   double Currentsalary;
	public static void main(String[] args) {
		EmployeeSalary s=new EmployeeSalary();
		s.empname="Rani";
		s.empid=1234;
		s.empsalary=30000;
		s.bonus=20;
		s.bonus=s.empsalary*s.bonus/100;
		s.Currentsalary=s.empsalary+s.bonus;
	  System.out.println("original salary is:"+s.empsalary);
      System.out.println("bonus  salary is:"+s.bonus);
      System.out.println("salary of after bonus is:"+s.Currentsalary);


	}

}
