package oops_assess;

/*
 * This question Display the employee’s updated information
 */

class Employee {

	int employeeId;
	String name;
	String designation;
	double salary;

	Employee(int employeeId, String name, String designation, double salary) {
		this.employeeId = employeeId;
		this.name = name;
		this.designation = designation;
		this.salary = salary;
	}

	void displayInfo() {
		System.out.println("Employee Name: " + name);
		System.out.println("Designation: " + designation);
		System.out.println("Salary: " + salary);
	}

	void increaseSalary(double percentage) {
		salary = salary + (salary * percentage / 100);
	}

	void increaseSalary(double percentage, double bonus) {
		salary = salary + (salary * percentage / 100) + bonus;
	}
}

public class ques3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee emp = new Employee(101, "Angel", "Tester", 30000);

		System.out.println("Employee Details:");
		emp.displayInfo();

		emp.increaseSalary(10);
		System.out.println("\nAfter 10% Salary Increase:");
		emp.displayInfo();

		emp.increaseSalary(5, 2000);
		System.out.println("\nAfter 5% Increase with Bonus:");
		emp.displayInfo();

	}

}
