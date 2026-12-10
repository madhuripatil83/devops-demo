class Employee {

 //private data members
   
    private String name;
    private int age;
    private double salary;

//public getters and setters methods

public String getName(){
        return name;
}


public void setName(String name) {
  this.name  = name;
}

public int getAge(){
        return age;
}


public void setAge(int age) {
  this.age  = age;
}


public double getSalary(){
        return salary;
}


public void setSalary(double salary) {
  
if(salary > 0 ) { 
    this.salary  = salary;
    }
else {
    System.out.println("Salary must be greater than 0");   
 }
   }
}


public class EmployeeMain {

  public static void main(String args[]) {
    
            Employee emp = new Employee();
            emp.setName("John");
            emp.setAge(23);
	    emp.setSalary(25000);

      System.out.println("Employee details");
      System.out.println("Employee Name :" + emp.getName());
      System.out.println("Employee Age :" + emp.getAge());
      System.out.println("Employee Salary :" + emp.getSalary());

 } 
}



            