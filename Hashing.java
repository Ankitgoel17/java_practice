import java.util.*;
public class Hashing {
    public static void main(String[] args) {
        //creating hashset
        HashSet<Integer> set=new HashSet<>();
        //insert
        set.add(0);
        set.add(1);
        set.add(2);
        set.add(3);
        //print all elements
        System.out.println(set);
        //size of set
        System.out.println("size of set is"+set.size());
        //iterator
        Iterator it=set.iterator();
        System.out.println(it.next());//return 0;
        System.out.println(it.next());//returns next value(1)
        System.out.println(it.hasNext());//return true or false
    
        //iterator use in loop
        while(it.hasNext()){
            System.out.println(it.next());
        }
        
        //detete elements
        set.remove(0);
        if(!set.contains(0)){
            System.out.println("set doesnot contains");
        }
        if(!set.contains(6)){
            System.out.println("does not contain");
        }
        

    }
    
}
