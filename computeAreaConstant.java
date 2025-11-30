 import java.util.Scanner;
   public class computeAreaConstant{
    public static void main(String[] args){
    
     final double Pi=3.1415;
     Scanner input = new Scanner(System.in);
     
     System.out.println("Enter the number for radius :");
     double radius=input.nextDouble();
     
     double area = (radius * radius) * (Pi);
     System.out.println("The area of the circle of the radius  " +   radius +    " Is:"     + area);
    }
}