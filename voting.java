//A Program for Voting System
import java.util.*;
public class voting 
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String name,date;
        int d,m,y,x,k=0,j=0,g=0,q=0;
        while(g==0)
        {
         System.out.println("Enter the name of voter");
        name=in.nextLine();
    
        for(int e=0;e<name.length();e++)
        {
            if(Character.isLetter(name.charAt(e))||Character.isWhitespace(name.charAt(e)))
            {
            j=0;
        }
        else
            {
             j=1;
             break;
            }
        }
        if(j==0)
        {
            while(q==0)
        
        {
        System.out.println("Enter the birthday in dd/mm/yyyy formate only:");
        date=in.next();
                   if(date.length()==10)
              {
            for(int i=0;i<10;i++)
            {
                if(Character.isDigit(date.charAt(i)))
                k++;
                else
                k=k*10;
            }
            //System.out.println(k+""+date);
                 if(k==224)
                {
                    k=0;
                 d=Integer.valueOf(date.substring(0,2));
                 if ((d>=1&&d<=31))
                   {
               m=Integer.valueOf(date.substring(3,5));
             if(m>=1&&m<=12)
               {
        y=Integer.valueOf(date.substring(6));
        if(y<=2026)
        {
                 m=Math.abs((m*30)-(7*30));
                 d=Math.abs(d-11) ;     
     y=(2026-y)*365;
     
     x=d+m+y;
      //  System.out.println(x);
            if(x>=(18*365))
                System.out.println("CONGRATULATIONS!!! "+name+" Your age is "+(int)(x/365.5)+" and you are eligible for voting");
            else
               System.out.println("Sorry!! "+name+" Your age is "+(int)(x/365.5)+" and you are not eligible for voting");
        
            g=1;
            q=1;
               
        }
        else {
        System.out.println("inappropriate year:try again!!");
        q=0;
    
    }
        }
    else
    {
    System.out.println("inapproriate month:try again!!");
     q=0;
    
}
   }
   else
   {
    System.out.println("inapprorpriate date:try again!!");
     q=0;
    
     
}   
    }
    else {
    System.out.println("Inappropriate input:try again!!");
    q=0;
     
    
}    
    }
    else
    {
    System.out.println("Inappropriate input format:try again!!");
     q=0;
    
      
}
}
}
else
{
System.out.println("invalid name:try again!!");
 g=0;
} 
}
}
}
