abstract class Employee implements Payable{
    private int id;
    private String name;
Employee(int id,String name){           
    this.id = id;
    this.name = name;
}
public int getId(){
    return id;
}
public String getName(){
    return name;
}
abstract double calculateSalary();
public void paySalary(){
    System.out.println(getName() + " Salary : " + calculateSalary());
}
}

class FullTimeEmployee extends Employee{
private double monthlySalary;
private double bonus;
FullTimeEmployee(int id,String name,double monthlySalary,double bonus){
    super(id,name);
    this.monthlySalary = monthlySalary;
    this.bonus=bonus;
}

@Override
public double calculateSalary(){
double Totalsalary = monthlySalary + bonus;
return Totalsalary;
}
}
class PartTimeEmployee extends Employee{
    private int hoursWorked;
    private double hourlyRate;
PartTimeEmployee(int id,String name,int hoursWorked,double hourlyRate){
    super(id,name);
    this.hoursWorked = hoursWorked;
    this.hourlyRate = hourlyRate;
}
@Override
public double calculateSalary(){
double Salary = hoursWorked * hourlyRate;
return Salary;
}
}
interface Payable{
    public void paySalary();
}

class EmployeeSalarySystem{
    public static void main(String[] args){
        Employee[] details = new Employee[2];
        details[0] = new FullTimeEmployee(1,"sugandhi",20000,5000);
        details[1] = new PartTimeEmployee(2,"sai",40,250);
for(int i=0;i<details.length;i++){
    details[i].paySalary();
}



     }
}
