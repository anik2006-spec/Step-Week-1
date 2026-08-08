import java .util.*;
class articles
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String s;
        System.out.println("Enter the string:");
        s=sc.next();
        int l=s.length();
        int i;
        for(i=0;i<l;i++)
        {
            char ch=s.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            {
                System.out.println("Vowel:"+ch);
            }
            else
            {
                System.out.println("Consonant:"+ch);
            }
        }
    }
}