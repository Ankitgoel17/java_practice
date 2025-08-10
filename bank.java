package bank;
class Account{
   public String name;
   protected String email;
   private String password;

   //getters and setter
   public String getpassword(){
    setPassword(randomPass);
    return this.password;

   }
   private void setpassword(String pass){
    this.password=pass;
   }

}
public class bank {
    public static void main(String[] args) {
        Account account=new Account();
        account.name="apna colleage";
        account.email="abc@gmail.com";
        account.setpassword("abcd");
        //we use setter we cant directly acces the private string
        System.out.println(account.getpassword());

    }

    
}
 