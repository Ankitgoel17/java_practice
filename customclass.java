import java.util.*;
class employee{
    int id;
    String name;
    int salary;
    public void printdetails(){ //methods to print the details
            System.out.println("my id is"+ id);
            System.out.println("my name is"+ name);

    }
    public int getsalary(){
        return salary;
    }
}
public class customclass {
    public static void main(String[] args) {
        System.out.println("this is our custom class");
         employee ankit=new employee(); //installing the new employee object
         employee john=new employee();
         ankit.id=12; //setting the attributes
         ankit.name="goel";
         ankit.salary=12;


         john.id=17;
         john.name="john cena";
         john.salary=16;
         //System.out.println(ankit.id);
         //System.out.println(ankit.name);
         ankit.printdetails();
         john.printdetails();
         System.out.println(ankit.getsalary());
         System.out.println(john.getsalary());

        
    }
    
}
