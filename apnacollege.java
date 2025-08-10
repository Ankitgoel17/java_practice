import java.util.*; //encapsulation
class pen{
    String color;
    String type;

    public void write(){
        System.out.println("writing something");
    }
    public void printcolor(){
        System.out.println(this.color);//reference variable
    }
}
class shape{
    public void area(){
        System.out.println("writing something");
    }
    //String color;
}
//inheritance 
class Triangle extends shape{//single level inheritance; 
   // String type;
   public void area(int l,int h){
    System.out.println(1/2*l*h);
   }
}
//multilevel inheritance
class Equlateraltriange extends Triangle{
    public void area(int l,int h){
        System.out.println(1/2*l*h);
    }}
    //hierarical inheritance
    class circle extends shape{
        public void area(int r){
            System.out.println((3.14)*r*r);
        }
    }
    abstract     class Animal{
        abstract void walk();
        Animal(){
            System.out.println("you are creating an animal");
        }

        }
    
    class horse extends Animal{
        horse(){
            System.out.println("created a horse");
        }
        public void walk(){
            System.out.println("walks on four legs");
        }
    }
    class chicken{
        public void walk(){
            System.out.println("walks on two legs");
        }
    }

 

class Student{
    String name;
    int age;
//polymorphism
    public void printinfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
    public void printinfo(String name){
        System.out.println(name);
    }
    public void printinfo(int age){
        System.out.println(age);
    }
// parameterised constructor
    //Student(String name,int age){
        //this.name=name;
       // this.age=age;
   // }
   Student(Student s2){//copy constructor
    this.name=s2.name;
    this.age=s2.age;
   }
   Student(){

   }
}


public class apnacollege {
    public static void main(String[] args) {
        pen p1=new pen();
        p1.color="blue";
        p1.type="gel";
        p1.write();
        pen p2=new pen();
        p2.color="black";
        p2.type="ball";
        p1.printcolor();
        p2.printcolor();
        Student s1=new Student();//by default
        s1.name="Ankit";
        s1.age=20;
        s1.printinfo();
        Student s2=new Student(s1);
        s2.printinfo(s1.name);
        s2.printinfo(s1.name);
        //Triangle t1=new Triangle();
        //t1.color="red";
        //System.out.println(t1.color);
       horse Horse=new horse();
       Horse.walk();
       //Animal animal=new Animal();
         

    }

    
}

