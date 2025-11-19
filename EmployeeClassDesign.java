package lab.com;

import java.util.Scanner;

public class EmployeeClassDesign{
	    public static void main(String[] args){
	        Scanner sc=new Scanner(System.in);
	        Employee e=new Employee();
	        System.out.println("Enter employee name: ");
	        e.setEmpName(sc.nextLine());
	        System.out.println("Enter employee id: ");
	        e.setEmpId(Integer.parseInt(sc.nextLine()));
	        System.out.println("Enter employee salary: ");
	        e.setSalary(Double.parseDouble(sc.nextLine()));
	        e.displayEmployee();
	        sc.close();
	    }
	}

	class Employee{
	    private String empName;
	    private int empId;
	    private double salary;

	    public Employee(){
	        this.empId=0;
	        this.empName="Unknown name";
	        this.salary=0.0;
	    }
	    
	    public Employee(String empName, int empId, double salary) {
			this.empName = empName;
			this.empId = empId;
			this.salary = salary;
		}


		public void setEmpName(String empName){
	        if(empName.isEmpty()){
	            System.out.println("Invalid Employee Name!");
	            System.exit(0);
	        }
	        else{
	            this.empName=empName;
	        }
	    }
	    public String getEmpName(){
	        return empName;
	    }

	    public void setSalary(double salary){
	        if(salary<0.0){
	            System.out.println("Invalid Salary!");
	            System.exit(0);
	        }
	        else{
	            this.salary=salary;
	        }
	    }
	    public double getSalary(){
	        return salary;
	    }

	    public void setEmpId(int empId){
	        if(empId<=0){
	            System.out.println("Invalid Employee Id!");
	            System.exit(0);
	        }
	        else{
	            this.empId=empId;
	        }
	    }
	    public int getEmpId(){
	        return empId;
	    }
	    public void displayEmployee(){
	        System.out.println("Employee Details:");
	        System.out.println("Name : "+empName);
	        System.out.println("ID : "+empId);
	        System.out.println("Salary : "+salary);
	    }
	}
