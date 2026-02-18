package corejava;

public class Employee_Anualsalary {
	Double basicsalary=50000.0;
	Double pf=basicsalary*0.08;
	Double da=basicsalary*0.03;
	Double gst=basicsalary*0.06;
	Double monthlysalary=basicsalary+da-pf-gst;
    Double annualsalary=monthlysalary*12;
   	public static void main(String[] args) {
   		Employee_Anualsalary s=new Employee_Anualsalary();
		System.out.println("monthly salary:" +s.monthlysalary);
		System.out.println("annual salary:" +s.annualsalary);
	}
	}


