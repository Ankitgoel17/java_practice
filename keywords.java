public class keywords {
    int a=20;
    void print(int a){
        this.a=a;
    }
    keywords(int b){
       // this();
        System.out.println(b);
    }
    keywords(){
        this(30);
        System.out.println("hello");
    }
    public static void main(String args[]){
        keywords k=new keywords();
    }
    
    
}
