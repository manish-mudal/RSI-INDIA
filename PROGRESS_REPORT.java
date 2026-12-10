
//A Program for PROGRESS REPORT
import java.util.*;
 class PROGRESS_REPORT
{
    String names,namef,namem;
    int ie1,ee1,ee2,ie2,ip,ep,ic,ec,im,em,ibc,ebc;
    String date;
    long nm;
   void names()
   {
          Scanner in = new Scanner(System.in);
          int j=1,l=1,u=1;
          while(j==1)
          {
          System.out.println("Enter the name of the student:");
          names=in.nextLine();
         for(int e=0;e<names.length();e++)
        {
            if(Character.isLetter(names.charAt(e))||Character.isWhitespace(names.charAt(e)))
            {
            j=0;l=1;
        }
        else
            {
             j=1;l=0;
               System.out.println("improper name: try again!!");
             break;
            }
        }
          while(l==1)
        {
           System.out.println("Enter the name of the student's Father:");
          namef=in.nextLine();
         for(int e=0;e<namef.length();e++)
        {
            if(Character.isLetter(namef.charAt(e))||Character.isWhitespace(namef.charAt(e)))
            {
            l=0;u=1;
        }
        else
            {
             l=1;u=0;
             System.out.println("improper name: try again!!");
             break;
            }
        }
          while(u==1)
          {
           System.out.println("Enter the name of the student's Mother:");
          namem=in.nextLine();
           
           
         for(int e=0;e<namem.length();e++)
        {
            if(Character.isLetter(namem.charAt(e))||Character.isWhitespace(namem.charAt(e)))
            {
            u=0;
        }
        else
            {
             u=1;
               System.out.println("improper name: try again!!");
             break;
            }
    }
   }
}
    }
}
void Date()
{
    Scanner in =new Scanner(System.in);
    int q=0,k=0,y,d,m;
    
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



void input_marks()
{
    Scanner in = new Scanner (System.in);
    int j=0,w=0,m=0,n=0,b=0,v=0,c=0,x=0,z=0,l=0,i=0,a=0;
    System.out.println("Enter the  marks of the student(x out of the total marks):");
    while(j==0)
    {
    System.out.println("Enter the external marks obtained in English Language(x/80):");
    ee1=in.nextInt();
    if(ee1<=80&&ee1>=0)
    {
    j=1;w=0;
}
else
{
j=0;w=1;
System.out.println("inappropriate marks:Try again(x/80)");

}
while(w==0)
{
    System.out.println("Enter the internal marks obtained in English Language(x/20):");
     ie1=in.nextInt();
     if(ie1<=20&&ie1>=0)
    {
    w=1;z=0;
}
else
{
z=1;w=0;
System.out.println("inappropriate marks:Try again(x/20)");

}
while(z==0)
{
    System.out.println("Enter the external marks obtained in English literature(x/80):");
     ee2=in.nextInt();
       if(ee2<=80&&ee2>=0)
    {
    z=1;x=0;
}
else
{
x=1;z=0;
System.out.println("inappropriate marks:Try again(x/80)");

}
 while(x==0)
{
    System.out.println("Enter the internal marks obtained in English litrature(x/20):");
     ie2=in.nextInt();
       if(ie2<=20&&ie2>=0)
    {
    c=0;x=1;
}
else
{
c=1;x=0;
System.out.println("inappropriate marks:Try again(x/20)");

}
     while(c==0)
{
    System.out.println("Enter the external marks obtained in Physics(x/70):");
     ep=in.nextInt();
       if(ep<=80&&ep>=0)
    {
    c=1;v=0;
}
else
{
v=1;c=0;
System.out.println("inappropriate marks(x/70):Try again");

}
     while(v==0)
{
    System.out.println("Enter the internal marks obtained in Physics(x/30):");
     ip=in.nextInt();
       if(ip<=30&&ip>=0)
    {
    v=1;b=0;
}
else
{
b=1;v=0;
System.out.println("inappropriate marks:Try again(x/30)");

}
     while(b==0)
{
    System.out.println("Enter the external marks obtained in Mathematics(x/80):");
     em=in.nextInt();
       if(em<=80&&em>=0)
    {
    b=1;n=0;
}
else
{
n=1;b=0;
System.out.println("inappropriate marks:Try again(x/80)");

}
     while(n==0)
{
    System.out.println("Enter the internal marks obtained in Matematics(x/20):");
     im=in.nextInt();
       if(im<=30&&im>=0)
    {
    n=1;m=0;
}
else
{
m=1;n=0;
System.out.println("inappropriate marks:Try again(x/20)");
}
     while(m==0)
{
    System.out.println("Enter the external marks obtained in Chemistry(x/70):");
     ec=in.nextInt();
       if(ec<=80&&ec>=0)
    {
    m=1;l=0;
}
else
{
l=1;m=0;
System.out.println("inappropriate marks:Try again(x/70)");

}
     while(l==0)
{
    System.out.println("Enter the internal marks obtained in Chemistry(x/30):");
     ic=in.nextInt();
       if(ic<=30&&ic>=0)
    {
    l=1;i=0;
}
else
{
i=1;l=0;
System.out.println("inappropriate marks:Try again(x/30)");
}
     while(i==0)
{
    System.out.println("Enter the external marks obtained in Biology/Computer science(x/70):");
     ebc=in.nextInt();
       if(ebc<=70&&ebc>=0)
    {
    i=1;a=0;
}
else
{
a=1;i=0;
System.out.println("inappropriate marks:Try again(x/70)");
}
     while(a==0)
{
    System.out.println("Enter the internal marks obtained in Biology/Computer science(x/30):");
     ibc=in.nextInt();
       if(ibc<=30&&ibc>=0)
    {
    a=1;
}
else
{
a=0;
System.out.println("inappropriate marks:Try again(x/30)");
}
}
}
}
}
}
}
}
}
}
}
}
}
}
   void calculation()
   {
       Scanner in =new Scanner(System.in);
       char a[]= new char[6];
       String r[]=new String[6];
       int et,pt,ct,mt,bct,t;
       et=(int)(ee1+(ie1)+(ee2)+(ie2))/2;
       if(et>=90)
       {
       a[0]='1';
       r[0]="pass";
    }
       else if(et>=80&&et<90)
       {
       a[0]='2';
       r[0]="pass";
    }
       else if(et>=70&&et<80)
       {
       a[0]='3';
       r[0]="pass";
    }
       else if(et>=60&&et<70)
       {
       a[0]='4';
       r[0]="pass";
    }
       else if(et>=50&&et<60)
       {
       a[0]='5';
       r[0]="pass";
    }
       else if(et>=40&&et<50)
       {
       a[0]='6';
       r[0]="pass";
    }
       else
       {
       a[0]='7';
       r[0]="fail";
    }
     
       pt=ep+(ip);//..............................................................
        if(pt>=90)
       {
       a[1]='1';
       r[1]="pass";
    }
       else if(pt>=80&&pt<90)
       {
       a[1]='2';r[1]="pass";
    }
       else if(pt>=70&&pt<80)
       {
       a[1]='3';r[1]="pass";
    }
       else if(pt>=60&&pt<70)
       {
       a[01]='4';
       r[1]="pass";
    }
       else if(pt>=50&&pt<60)
       {
       a[01]='5';
       r[1]="pass";
    }
       else if(pt>=40&&pt<50)
       {
       a[01]='6';
       r[1]="pass";
    }
       else
       {
       a[01]='7';
       r[1]="fail";
    }
       ct=ic+(ec);//.....................................................................................
 if(ct>=90)
       {
       a[02]='1';
       r[02]="pass";
    }
       else if(ct>=80&&ct<90)
       {
       a[02]='2';
       r[02]="pass";
    }
       else if(ct>=70&&ct<80)
       {
       a[02]='3';
       r[02]="pass";
    }
       else if(ct>=60&&ct<70)
       {
       a[02]='4';
       r[02]="pass";
    }
       else if(ct>=50&&ct<60)
       {
       a[02]='5';
       r[02]="pass";
    }
       else if(ct>=40&&ct<50)
       {
       a[02]='6';
       r[02]="pass";
    }
       else
       {
       a[02]='7';
       r[02]="fail";
    }
       mt=im+(em);//.......................................................................................
       if(mt>=90)
       {
       a[03]='1';
       r[03]="pass";
    }
       else if(mt>=80&&mt<90)
       {
       a[03]='2';
       r[03]="pass";
    }
       else if(mt>=70&&mt<80)
       {
       a[03]='3';
       r[03]="pass";
    }
       else if(mt>=60&&mt<70)
       {
       a[03]='4';r[03]="pass";
    }
       else if(mt>=50&&mt<60)
       {
       a[03]='5';
       r[03]="pass";
    }
       else if(mt>=40&&mt<50)
       {
       a[03]='6';
       r[03]="pass";
    }
       else
       {
       a[03]='7';
       r[03]="fail";
    }
       bct=ebc+(ibc);//...................................................................................................................
       if(bct>=90)
       {
       a[04]='1';r[04]="pass";
    }
       else if(bct>=80&&bct<90)
       {
       a[04]='2';
       r[04]="pass";
    }
       else if(bct>=70&&bct<80)
       {
       a[04]='3';
       r[04]="pass";
    }
       else if(bct>=60&&bct<70)
       {
       a[04]='4';
       r[04]="pass";
    }
       else if(bct>=50&&bct<60)
       {
       a[04]='5';
       r[04]="pass";
    }
       else if(bct>=40&&bct<50)
       {
       a[04]='6';
       r[04]="pass";
    }
       else
       {
       a[4]='7';
       r[4]="fail";
    }
       t=et+pt+ct+mt+bct;//.............................................................................................................................
       if(t>=450)
       {
       a[5]='1';
    }
       else if(t>=400&&t<450)
       {
       a[5]='2';
    }
       else if(t>=350&&t<400)
       {
       a[5]='3';
    }
       else if(t>=300&&t<350)
       {
       a[5]='4';
    }
       else if(t>=250&&t<300)
       {
       a[5]='5';
    }
       else if(t>=200&&t<250)
       {
       a[5]='6';
    }
       else
       {
       a[5]='7';
    }
    if((r[0].equals(r[1])==(r[1]).equals(r[2]))&&((r[1]).equals(r[2])==(r[2]).equals(r[3]))&&((r[2]).equals(r[3])==(r[3]).equals(r[4])))
    r[5]="pass";
    else
    r[5]="fail";
    System.out.println("ENTER THE NAME OF THE EXAMINATION: SERIES(1,2,etc)  TYPE(MONTHLY/PREPARATORY/FINAL)  YEAR(20**-20**)");
    String type= in.nextLine();
       double per=(double)(t/500)*100;
       System.out.println("*************************************************************************************");
       System.out.println("                         KADAMBA INTERNATIONAL SCHOOL                                ");
       System.out.println("                   (Administered by SLG Educational Trust)");
       System.out.println("       Affiliated to CISCE(ICSE,ISC Board), New Delhi.School Code-KA421");
       System.out.println("                  Bukkapattana Road,Sira-572137,Tumkur Dist.");
       System.out.println();
       System.out.println("                           STATEMENT OF MARKS");
       System.out.println("                  "+type);
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("Name of student: "+names);
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("Name of student's father: "+namef);
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("Name of student's mother: "+namem);
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("Class  : IX");
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("D.O.B. :"+date);
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("subject                        marks          grade          result  : ");
        System.out.println("-------------------------------------------------------------------------------------");
       System.out.println("English language              "+(ee1+ie1)+"                                  ");
       System.out.println("                                             "+a[0]+"               "+r[0]+"");
       System.out.println("English litrature             "+(ee2+ie2)+"                                  ");
       System.out.println("-------------------------------------------------------------------------------------");
       System.out.println("Physics                       "+pt+"           "+a[1]+"                 "+r[1]+""  );
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("chemistry                     "+ct+"           "+a[2]+"                 "+r[2]+""  );
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("mathematics                   "+mt+"           "+a[3]+"                 "+r[3]+""  );
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("computer science/biology      "+bct+"           "+a[4]+"                 "+r[4]+""  );
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("Grand Total                   "+t+"          "+a[5]+"                 "+r[5]+""  );
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("---------------------------------------------------------------------------------------");
       System.out.println("PERCENTAGE                    "+(double)(t/5));
       System.out.println("*****************************************************************************************"  );       
   }
    
    
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
       PROGRESS_REPORT ob= new PROGRESS_REPORT();
       ob.names();
       ob.Date();
        ob.input_marks();
         ob.calculation();
}
}
