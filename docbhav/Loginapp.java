import java.util.Scanner;
public class Loginapp{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
String correctuser="admin";
String correctpass="123";
System.out.print("Enter username");
String username=sc.nextLine();
String password=sc.nextLine();
if(username.equals(correctuser) && password.equals(correctpass)){
System.out.println("login successful");
}
else{
System.out.println("Login denied");
}
}
}