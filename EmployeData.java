class Con {
   
    int id;
    String name;
    int salary;
    String email;
    String role;
    static String company="google";

    public Con(String name,int id,int salary,String email,String role){
        this.name=name;
        this.id=id;
        this.salary=salary;
        this.email=email;
        this.role=role;
    

    }
    public void displayDetails(){
        System.out.println("Name is:"+this.name);
        System.out.println("Id  is:"+this.id);
        System.out.println("Salary is:"+this.salary);
        System.out.println("Email is:"+this.email);
        System.out.println("Role is:"+this.role);
        System.out.println("Company is: "+Con.company);
        System.out.println("---------------");

    }
}
    public class EmployeData{
        public static void main(String[] args) {
            Con e1 =new Con("Revathi",495,25000,"rev@gmail.com","Dev");
             Con e2 =new Con("Uday",493,35000,"uday@gmail.com","Manager");
            e1.displayDetails();
             e2.displayDetails();
            
        }
    }
    

