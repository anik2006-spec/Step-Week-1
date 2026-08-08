import java.util.*;
class File
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String s;
        System.out.println("Enter the string:");
        s=sc.next();
        int l=s.length();
        int i;
        int in=s.lastIndexOf(".");
        String s1=s.substring(in+1);
        if(s1=="PDF")
        {
            System.out.println("File is PDF");
        }
        else if(s1.equals("DOC"))
        {
            System.out.println("File is DOC");
        }
        else if(s1.equals("TXT"))
        {
            System.out.println("File is TXT");
        }
        else
        {
            System.out.println("Invalid file");
        }
    }
}