package exercise3;

public class Employee extends Sortable{
    public Employee(String n, double s, int day, int month, int year){
        name = n;
        salary = s;
        hireday = day;
        hiremonth = month;
        hireyear = year;
    }

    @Override
    public int compare(Sortable b){
        Employee e = (Employee)b;
        if(salary < e.salary) return -1;
        else if(salary > e.salary) return 1;
        else return 0;
    }

    public void print(){
        System.out.println(name + " " + salary + " " + hireYear());
    }
    public void raiseSalary(double byPercent){
        salary *= 1 + byPercent / 100;
    }
    public int hireYear(){
        return hireyear;
    }
    private String name;
    private double salary;
    private int hireday;
    private int hiremonth;
    private int hireyear;
}