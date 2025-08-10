class employee{
    int id;
    String name;
    public employee(String myname,int i){ //constructor
        id=i;
        name=myname;

    }
}
public class constructor {
    public static void main(String[] args) {
        employee harry=new employee("harry sharma", 45);
        System.out.println(harry.id);
        System.out.println(harry.name);


        
    }
    
}
