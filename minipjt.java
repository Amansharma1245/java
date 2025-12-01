import java.util.Scanner;
import java.util.Arrays;
public class minipjt {
     
    public static void main(String[]args){
        int a =(int)(Math.random()*100);
      //  System.out.println(a);
       Scanner sc = new Scanner(System.in);
        System.out.println("Guess the number ");
        int b=0; 
        while(b>=0){
            b=sc.nextInt();
            if(b<a)
                System.out.println("Enter some greater value");
            else System.out.println("Enter some smaller value");
           
            if(b==a)
                System.out.println("WoOh you got it ");
        }
        System.out.println("number is");
        System.out.println(a);
        


    }
    
}
