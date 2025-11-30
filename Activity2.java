import java.util.*;
   public class Activity2{
    public static void main(String [] args){

     Scanner console = new Scanner (System.in);
     

      int width;
      int length;
      int area;
      int perimeter;
      
      System.out.println("Enter the width : ");
      width = console.nextInt();

      System.out.println("Enter the length : ");
      length = console.nextInt();

      area=length * width;
      System.out.println("Area = " + area);

      perimeter = 2 * (length + width);
      System.out.println("perimeter : " + perimeter);
  }
}