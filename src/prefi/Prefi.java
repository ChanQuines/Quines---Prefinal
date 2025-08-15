package prefi;


import java.util.Scanner;


public class Prefi{
    
    
    
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        
          int pri;
          int mid;
            
          System.out.print("Enter Prelim Score: ");
          pri = sc.nextInt();
          System.out.print("Enter Midterm Score: ");
          mid = sc.nextInt();
         
          int total = pri + mid;
          int average = total/2;
          
       System.out.print("Total Average: " + average );
        
    }
    }
    










