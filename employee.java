import java.util.Scanner;
public class employee 
{
	int employeeId;
	String name;
	double salary;
	static int ecount=0;
	employee(int employeeId,String name,double salary)
	{
		this.employeeId=employeeId;
		this.name=name;
		this.salary=salary;
		ecount++;
	}
	void displayEmployee()
	{
		System.out.println("Employee ID: "+employeeId+"\nName: "+name+"\nSalary: \n"+salary);
	}
	void displayEmployeeCount()
	{
		System.out.println("Total Employees: "+ecount);
	}
	public static void main(String [] args)
	{
		employee e1=new employee(101,"Alice",50000.0);
		employee e2=new employee(102,"Bob",60000.0);
		employee e3=new employee(103,"Charlie",55000.0);
		e1.displayEmployee();
		e2.displayEmployee();
		e3.displayEmployee();
		e1.displayEmployeeCount();
		
		
	}

}
