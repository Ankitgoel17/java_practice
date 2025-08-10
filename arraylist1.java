import java.util.*;
public class arraylist1 {
    //memory non contigous
    //list size variable
    //stored in heap
    //objects:Integer,Float,Boolean
    public static void main(String[] args) {
        ArrayList<Integer>List1=new ArrayList<>();
        ArrayList<String>List2=new ArrayList<>();
        ArrayList<Boolean>List3=new ArrayList<>();
      //add elements
      List1.add(0);
      List1.add(1);
      List1.add(2);
      List1.add(3);
      List1.add(4);
      System.out.println(List1);
      //get elements
      int ele=List1.get(0);
      System.out.println(ele);

      //add element in between
      List1.add(1,5);
      System.out.println(List1);

      //set element
      List1.set(2,6);
      System.out.println(List1);


      //delete element
      List1.remove(4);
      System.out.println(List1);

      //size
      int size=List1.size();
      System.out.println(size);

      //loops
      for(int i=0;i<List1.size();i++){
        System.out.println(List1.get(i));
      }

      //sorting
      Collections.sort(List1);
      System.out.println(List1);
    }

}
 