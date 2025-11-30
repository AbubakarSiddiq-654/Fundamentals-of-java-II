
//a)
import java.util.Scanner;
  public class Activity3{
    public static void main(String [] args){
//b)
  
   Scanner console= new Scanner(System.in);
//c)
  
    int SECRET = 11;
    double RATE = 12.50;
//d and e)
    
    int num1;
    int num2;
    int newNum;
    String name;
    double hoursWorked; 
    double  wages;
    System.out.println("Enter the two numbers : " );
    
    System.out.println( "num1 = "  + " num2 = " );
 
//f)
       num1=13;
       num2=28;
       System.out.print(" num1 = " + num1 + " num2 = " + num2);
  
//g)
   
        newNum=(num1 * num2 + num2);
        System.out.println( " newNum = "  + newNum);
   
//h)
        
        
        newNum=newNum + 11;
        System.out.println("The new value is : " + newNum);

//i)
       System.out.println("Enter the last name : ");
       String lastName =console.next();
       System.out.println("The last name of a person is :" + lastName );
        
// j  
       System.out.println("Enter the decimal number  between 0 and 70:");
       hoursWorked = console.nextDouble();  
       System.out.println(hoursWorked);

//k
      RATE= 12.50;
      
      wages = RATE * hoursWorked;
      System.out.println(  wages);


//L)
      name = "Mustafa";
      System.out.println("Name:"+ name);
      
      System.out.println("pay Rate :" + RATE);
      hoursWorked = 45.6;
      System.out.println("Hours worked:" + hoursWorked);
      wages = RATE * hoursWorked;
      System.out.println("Salary :" + wages);
       
//m Testing)
       
   }
}
 
        
        
        