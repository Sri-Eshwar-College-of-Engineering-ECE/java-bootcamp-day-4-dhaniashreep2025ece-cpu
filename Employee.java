package clinic;

public class Employee {
	static int count=0;
	String employeeName;
	
	public static void main(String[] args) {
		Employee emp1=new Employee();
		emp1.employeeName="Lavanya";
		count++;
		Employee emp2=new Employee();
		emp2.employeeName="Kavya";
		count++;
		System.out.println("Total employees: "+count);
	}

}
