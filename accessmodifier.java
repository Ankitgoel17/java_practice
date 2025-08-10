import java.util.*;
class employee{
    private int id;
    private String name;
    public String getName(){
        return name;
    }
    public void setName(String n){
        name=n;
    }
    public int getid(){
        return id;
    }
    public void setid(int i){
        id=i;
    }
}

public class accessmodifier {
    public static void main(String[] args) {
        employee harry = new employee();
        //harry.id=34;
        //harry.name="harry sharma";//this will throw an error due to private keyword
        harry.setName("harry sharma");
        harry.setid(45);
        System.out.println(harry.getid());
        System.out.println(harry.getName());
        
    }
    
}
