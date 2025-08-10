import java.util.*;
public class function{
public static void fahrenitevalue(int start,int end,int gap){
    int current_value=start;
    while(current_value<=end){
        int fahrenitevaluee= (int)((5.0/9)  *  (current_value-32));
        System.out.println(current_value + "  " + fahrenitevaluee);
        current_value+=gap;
    }
}

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
            int a=scan.nextInt();
            int b=scan.nextInt();
            int c=scan.nextInt();
            fahrenitevalue(a,b,c);

            scan.close();
            
        }
    }
    

