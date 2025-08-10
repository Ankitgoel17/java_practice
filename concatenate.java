public class concatenate {
    public static void main(String[] args){
        String str1="Hello";
        String str2="world";
         StringBuilder StringBuilder=new StringBuilder();

         StringBuilder.append(str1);
         StringBuilder.append(str2);

         String concatenatedString=StringBuilder.toString();

         System.out.println(concatenatedString);

    }
    
}
