import java.util.*;
public class arraylist {
    public static void main(String[] args) {
        ArrayList<Integer>l1=new ArrayList<>();
        l1.add(1);
        l1.add(2);
        l1.add(3);
       // l1.clear();//it clears all the elements
       System.out.println(l1.contains(4));
       System.out.println(l1.indexOf(1));
        for(int i=0;i<l1.size();i++){
            System.out.println(l1.get(i));
        }
    }
    
}
