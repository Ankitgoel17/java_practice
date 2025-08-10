import java.util.*;
public class builder {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        StringBuilder str=new StringBuilder("hello");
        String y=scan.nextLine();
        StringBuilder z=new StringBuilder(y);
        System.out.println(z.reverse());
        str.setCharAt(0, 'm');
        str.append("   world");
        str.insert(2,'y');
        System.out.println(str);
    }
    
}
