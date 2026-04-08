
public class Student {
	private int rollno; //Instance Variable
	private String name; //Instance Variable
	private String branch; //Instance Variable

	public void setStudent(int rollno, String name, String branch)
	{
		this.rollno = rollno;
		this.name = name;
		this.branch = branch;
	}
	public void getStudent()
	{
		System.out.println("Rolle no. = "+rollno);
		System.out.println("Name = "+name);
		System.out.println("Branch = "+branch);

	}
}
