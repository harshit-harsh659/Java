import java.util.Scanner;

class EmployeeDetails{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        
        System.out.print("Enter your employee ID: ");
        int id = input.nextInt();
        
        System.out.print("Enter your salary: ");
        long salary = input.nextLong();
        
        System.out.println("Employee ID     :  " + id);
        System.out.println("Employee Name   :  " + name);
        System.out.println("Employee Salary : " + salary);
    }
}