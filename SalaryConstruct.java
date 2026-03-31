
/* 
Wap to take emp name, emp code, and basic salary of employee and compute the net salary of employee depends on the following condition.
1. DA 35% of the basic salary
2. CA 6% of basic salary
3. PF 8% of basic salary
4. HRA 15% of basic salary
5. ESI 2.5% of basic salary
6. LIC 3.5% of basic salary

*/ 
import java.util.Scanner;
public class SalaryConstruct {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter Employee name , Employee code and basic salary");
        String name = in.nextLine();
        String emp_cod= in.nextLine();
        double basic_salary= in.nextDouble();

    }
    
}
class EmpData {
    double bsalary ;
    EmpData(){
    String name1, e_code;
    bsalary = 0;
    }
    void EmpData(String n, String ec, double bs){
    
    name1= n;
    e_code= ec;
    bsalary= bs;
}  


void compute(){
    double da,ca, hra, gross_salary, pa, pf,esi, lic, net_salary;
}
}
