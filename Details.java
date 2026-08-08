import java.util.*;
class Details
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String s;
        System.out.println("Enter the string:");
        s=sc.next();
        int l=s.length();
        int i;
         String s1[]=s.split(",");
         if(s1.length==3)
         {
             System.out.println("Name:"+s1[0]);
             System.out.println("Age:"+s1[1]);
             System.out.println("Dept:"+s1[2]);
         }
         else
         {
             System.out.println("Invalid input");
         }
      
    }

} 
