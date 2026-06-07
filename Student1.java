package clinic;

public class Student1 {

	 String Name;
	    String RollNo;
	    

	    public void display() {
	        System.out.println("Name : " + Name + " Roll No:" + RollNo );
	    }

	    public static void main(String[] args) {
	        Student1 student = new Student1();
	        student.Name="Lavanya";
	        student.RollNo ="25EC085";
	        student.display();
	       
	        Student1 student1=new Student1();
	        student1.Name="Kavyasree";
	        student1.RollNo="25EC079";
	        student1.display();
	    }

}
