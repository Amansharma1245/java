import java.util.Arrays;
import java.util.Scanner;
public class pp {
        
   
    public static void main(String[] args)
    {
        System.out.println("Hello world");
        int a =5;
        System.out.println(a);
        String name = "amankumar";
        System.out.println(name);
        System.out.println(name.length());
        name="akki";
        System.out.println(name);
        String name2 ="debanga ";
        String name3= name+name2;
        System.out.println(name3);
        System.out.println(name3.charAt(6));
        System.out.println(name3.length());
        System.out.println(name.replace('a','i'));
        System.out.println(name3.substring(0,7));
        int []marks={1,23,4};
         System.out.println(marks[2]);
        String name5 ;
        name5="arun ";
        System.out.println(name5);
        int []marks1={1,2,3};
        int []marks3=new int[5];
        marks3[0]=11;
        marks3[1]=2;
        marks3[2]=3;
        marks3[4]=0;
        
        System.out.println(marks3[4]);
        System.out.println(marks3.length);
        Arrays.sort(marks3);
        System.out.println(marks3[4]);
        int a11=2;
        float b1=a11+(int)2.33;
        System.out.println(b1);
        final float PI=3.14F;
        System.out.println(PI);
       int  x=Math.min(2,4);
       int y=Math.max(9,3);
        System.out.println(x);
        System.out.println(y);
        System.out.println((int)(Math.random()*100));
        System.out.println("Enter a number ");
        Scanner sc =new Scanner(System.in);
        int j =sc.nextInt();
        System.out.println(j);
        System.out.println("Enter a name ");
        String k=sc.next();
        sc.nextLine();
        System.out.println(k);
        System.out.println("Enter a line");
        String line=sc.nextLine();
        System.out.println(line);


    }
}
