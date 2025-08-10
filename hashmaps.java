import java.util.*;
public class hashmaps {
    public static void main(String[] args) {
        //creates hashpap 
        HashMap<String,Integer> hashmap=new HashMap<>();
        //in hashmap we always gives two datatypes one is key other is value
       
        //put elements
        hashmap.put("india",120);
        hashmap.put("china",140);
        hashmap.put("uk",80);

        //print hashpap
        System.out.println(hashmap);
        hashmap.put("china",180);//value is updated
        System.out.println(hashmap);
        hashmap.put("usa",60);//value is added
        System.out.println(hashmap);
        //search in hashmap
        if(hashmap.containsKey("china")){ //check if the key is present or not
            System.out.println("key is present");
        }
        else{
            System.out.println("key is not present");
        }
      //  hashmap.get();// if exist returns the value correspondace to key if not then it returns null
      System.out.println(hashmap.get("china"));
      System.out.println(hashmap.get("indonesia"));
//there are two types of for loops
int[] arr={1,2,3,4};
for(int i=0;i<arr.length;i++){
    System.out.print(arr[i]);
}
System.out.println();

for(int value:arr){ //that loop we use in hashmap
    System.out.print(value);
}
//in both condition same answer is printed

//iteration in hashmaps
for(Map.Entry<String,Integer>e:hashmap.entrySet()){
    System.out.println(e.getKey());
    System.out.println(e.getValue());
} 
//iteration for keys
Set<String> keys=hashmap.keySet();
for(String key:keys){
    System.out.println(key +" "+hashmap.get(key));
}
//remove
hashmap.remove("china");
System.out.println(hashmap);

    }
    
}
