import lang.stride.*;
import java.util.*;

/**
 * 
 */
public class gym2
{
    /* a program for gym registration.*/
    protected String name;
    protected String date;
    protected String oon;
    protected String w;
    protected String h;
    protected String yes;
    protected String offer;
    protected int nor;
    protected int nor1;
    protected int age;
    protected int amt;
    protected static int y = 0;
    protected static int n = 0;

    /**
     * 
     */
    protected void names()
    {
        Scanner in =  new  Scanner(System.in);
        int j = 1;
        int l = 1;
        int u = 1;
        while (j == 1) {
            System.out.println("Enter the name:");
            name = in.nextLine();
            int e = 0;
            while (e < name.length()) {
                if (Character.isLetter(name.charAt(e)) || Character.isWhitespace(name.charAt(e))) {
                    j = 0;
                    l = 1;
                }
                else {
                    j = 1;
                    l = 0;
                    System.out.println("improper name: try again!!");
                    break;
                }
                e = e + 1;
            }
        }
    }

    /**
     * 
     */
    protected void oldornew()
    {
        Scanner in =  new  Scanner(System.in);
        int ow = 1;
        while (ow == 1) {
            System.out.println("Enter if you are new to our gym or old to our gym");
            oon = in.nextLine();
            int i = 0;
            while (i < oon.length()) {
                if (oon.charAt(i) == 'o' || oon.charAt(i) == 'O') {
                    if (oon.charAt(i + 1) == 'l' || oon.charAt(i + 1) == 'L') {
                        if (oon.charAt(i + 2) == 'd' || oon.charAt(i + 2) == 'D') {
                            nor = 1;
                            /* System.out.println("in i+2 if of old");*/
                            break;
                        }
                    }
                }
                else {
                    nor = 2;
                    /* System.out.println("in else of old");*/
                }
                i = i + 1;
            }
            i = 0;
            while (i < oon.length()) {
                if (oon.charAt(i) == 'n' || oon.charAt(i) == 'N') {
                    if (oon.charAt(i + 1) == 'e' || oon.charAt(i) == 'E') {
                        if (oon.charAt(i + 2) == 'w' || oon.charAt(i + 2) == 'W') {
                            nor1 = 1;
                            /* System.out.println("in i+2 if of new");*/
                            break;
                        }
                    }
                }
                else {
                    nor1 = 2;
                    /* System.out.println("in else of new");*/
                }
                i = i + 1;
            }
            if ((nor == 1 && nor1 == 1) || (nor == 2 && nor1 == 2)) {
                System.out.println("The input is not proper please tell either you are old or new!!");
                ow = 1;
                nor = 0;
                nor1 = 0;
                /* System.out.println("1 cycle and equal");*/
            }
            else {
                ow = 0;
                /* System.out.println("1 cycle and not equal");*/
            }
        }
        /* System.out.println(nor);*/
    }

    /**
     * 
     */
    protected void wh()
    {
        Scanner in =  new  Scanner(System.in);
        System.out.println("Enter the weight in kg only(DONOT MENTION THE UNITS)");
        w = in.nextLine();
        System.out.println("Enter the height in feet only(DONOT MENTION THE UNITS)");
        h = in.nextLine();
    }

    /**
     * 
     */
    protected void Date()
    {
        Scanner in =  new  Scanner(System.in);
        int q = 0;
        int k = 0;
        int y;
        int d;
        int m;
        while (q == 0) {
            System.out.println("Enter the birthday in dd/mm/yyyy formate only:");
            date = in.next();
            if (date.length() == 10) {
                for (int i = 0;i <= 9;i++) {
                    if (Character.isDigit(date.charAt(i))) {
                        k = k + 1;
                    }
                    else {
                        k = k * 10;
                    }
                }
                if (k == 224) {
                    k = 0;
                    d = Integer.valueOf(date.substring(0, 2));
                    if ((d >= 1 && d <= 31)) {
                        m = Integer.valueOf(date.substring(3, 5));
                        if (m >= 1 && m <= 12) {
                            y = Integer.valueOf(date.substring(6));
                            if (y <= 2026) {
                                age = (2026 - y) + ((8 - m) / 12) + (( - d) / 30);
                                /* change 8 into the month you are and 7 into the date you are.*/
                                q = 1;
                            }
                            else {
                                System.out.println("inappropriate year:try again!!");
                                q = 0;
                            }
                        }
                        else {
                            System.out.println("inapproriate month:try again!!");
                            q = 0;
                        }
                    }
                    else {
                        System.out.println("inapprorpriate date:try again!!");
                        q = 0;
                    }
                }
                else {
                    System.out.println("Inappropriate input:try again!!");
                    q = 0;
                }
            }
            else {
                System.out.println("Inappropriate input format:try again!!");
                q = 0;
            }
        }
    }

    /**
     * 
     */
    protected void cal()
    {
        Scanner in =  new  Scanner(System.in);
        int ow = 1;
        if (nor == 1) {
            amt = 1000;
            y = 1;
        }
        else if (nor == 2) {
            System.out.println("Welcome to classy GYM!!!!");
            System.out.println("we have got new offers for you:");
            System.out.println("1. Monthly offer 1000 only");
            System.out.println("2. Quaterly offer 2500 only");
            System.out.println("3. semi-annual offer 5000 only");
            System.out.println("4. Annual offer 9000 only");
            while (ow == 1) {
                System.out.println("Enter 'yes' if you would like to join our GYM");
                System.out.println("Enter 'no' if you did not like our offers and not willing to continue futher.");
                yes = in.nextLine();
                if (yes.length() == 2) {
                    yes = yes + " ";
                }
                int i = 0;
                while (i < yes.length()) {
                    if (yes.charAt(i) == 'n' || yes.charAt(i) == 'N') {
                        if (yes.charAt(i + 1) == 'o' || yes.charAt(i) == 'O') {
                            n = 1;
                            /* System.out.println("in i+2 if of new");*/
                            break;
                        }
                    }
                    else {
                        n = 2;
                        /* System.out.println("in else of new");*/
                    }
                    i = i + 1;
                }
                i = 0;
                while (i < yes.length()) {
                    if (yes.charAt(i) == 'y' || yes.charAt(i) == 'Y') {
                        if (yes.charAt(i + 1) == 'e' || yes.charAt(i + 1) == 'E') {
                            if (yes.charAt(i + 2) == 's' || yes.charAt(i + 2) == 'S') {
                                y = 1;
                                /* System.out.println("in i+2 if of old");*/
                                break;
                            }
                        }
                    }
                    else {
                        y = 2;
                        /* System.out.println("in else of old");*/
                    }
                    i = i + 1;
                }
                if ((y == 1 && n == 1) || (n == 2 && y == 2)) {
                    System.out.println("The input is not proper please tell yes or no!!");
                    ow = 1;
                    n = 0;
                    y = 0;
                    /* System.out.println("1 cycle and equal");*/
                }
                else {
                    ow = 0;
                    /* System.out.println("1 cycle and not equal");*/
                }
            }
            if (y == 1) {
                int q = 1;
                while (q == 1) {
                    System.out.println("Enter '1' if you want monthly offer");
                    System.out.println("Enter '2' if you want quaterly offer");
                    System.out.println("Enter '3' if you want semi-annual offer");
                    System.out.println("Enter '4' if you want annual offer");
                    offer = in.nextLine();
                    if (offer.indexOf('1') >= 0 && offer.indexOf('2') < 0 && offer.indexOf('3') < 0 && offer.indexOf('4') < 0) {
                        amt = 1000;
                        q = 0;
                    }
                    else if (offer.indexOf('1') < 0 && offer.indexOf('2') >= 0 && offer.indexOf('3') < 0 && offer.indexOf('4') < 0) {
                        amt = 2500;
                        q = 0;
                    }
                    else if (offer.indexOf('1') < 0 && offer.indexOf('2') < 0 && offer.indexOf('3') >= 0 && offer.indexOf('4') < 0) {
                        amt = 5000;
                        q = 0;
                    }
                    else if (offer.indexOf('1') < 0 && offer.indexOf('2') < 0 && offer.indexOf('3') < 0 && offer.indexOf('4') >= 0) {
                        amt = 9000;
                        q = 0;
                    }
                    else {
                        System.out.println("The input is not proper,try again!!");
                        q = 1;
                    }
                }
            }
            else {
                System.out.println("Thank you for your time, see you again!!");
            }
        }
        /* System.out.println(y);*/
    }

    /**
     * 
     */
    protected void fina()
    {
        System.out.println("*************************************************************************************************");
        System.out.println("                                  GYM CHALLAN");
        System.out.println("*************************************************************************************************");
        System.out.println("*************************************************************************************************");
        System.out.println("Name :" + name +"                                                   Date of Birth:" + date);
        System.out.println("--------------------------------------------------------------------------------------------------");
        System.out.println("Weigth of the customer:" + w + "Kg");
        System.out.println("--------------------------------------------------------------------------------------------------");
        System.out.println("Height of the customer:" + h + "Feet");
        System.out.println("*************************************************************************************************");
        if (nor == 1) {
            System.out.println("old customer");
            System.out.println("Gym fee =" + amt + "");
            System.out.println("Gst rate = 18%");
            System.out.println("Gst amount=" + (0.18 * amt));
            System.out.println("Total payable amount=" + (amt + (0.18 * amt)));
        }
        else if (nor == 2) {
            System.out.println("new customer");
            System.out.println("--------------------------------------------------------------------------------------------------");
            if (offer.indexOf('1') >= 0 && offer.indexOf('2') < 0 && offer.indexOf('3') < 0 && offer.indexOf('4') < 0) {
                System.out.println("You have unlocked 'The Monthly Offer':");
                System.out.println("--------------------------------------------------------------------------------------------------");
            }
            else if (offer.indexOf('1') < 0 && offer.indexOf('2') >= 0 && offer.indexOf('3') < 0 && offer.indexOf('4') < 0) {
                System.out.println("You have unlocked 'The Quaterly Offer':");
                System.out.println("--------------------------------------------------------------------------------------------------");
            }
            else if (offer.indexOf('1') < 0 && offer.indexOf('2') < 0 && offer.indexOf('3') >= 0 && offer.indexOf('4') < 0) {
                System.out.println("You have unlocked 'The Semi-annual Offer':");
                System.out.println("--------------------------------------------------------------------------------------------------");
            }
            else if (offer.indexOf('1') < 0 && offer.indexOf('2') < 0 && offer.indexOf('3') < 0 && offer.indexOf('4') >= 0) {
                System.out.println("You have unlocked 'The annual Offer':");
                System.out.println("--------------------------------------------------------------------------------------------------");
            }
            System.out.println("*************************************************************************************************");
            System.out.println("Gym fee =" + amt + "");
            System.out.println("Gst rate(INCLUDES NATIONAL AND STATE) = 18%");
            System.out.println("*************************************************************************************************");
            System.out.println("Gst amount=" + (0.18 * amt));
            System.out.println("*************************************************************************************************");
            System.out.println("Total payable amount=" + (amt + (0.18 * amt)));
            System.out.println("*************************************************************************************************");
        }
        System.out.println(" Signatue of customer:                                         Signature of manager:");
        System.out.println("*************************************************************************************************");
        System.out.println("*************************************************************************************************");
    }

    /**
     * 
     */
    static public void main(String[] args)
    {
        Scanner in =  new  Scanner(System.in);
        gym2 ob =  new  gym2();
        ob.oldornew();
        ob.cal();
        if (y == 1) {
            ob.names();
            ob.wh();
            ob.Date();
            ob.fina();
            System.out.println("GYM GUIDEANCE:");
            System.out.println("i.Always be regular to gym.");
            System.out.println("ii.Always start gym with warm up.");
            System.out.println("iii.Never eat fast food.");
            System.out.println("iv.Avoid sugar content consumption.");
            System.out.println("v.Avoid carbonated sugar drinks.");
            System.out.println("vi.Avoide oil items.");
            System.out.println("vii.Drink protien shake everyday during morning and evening.");
            System.out.println("viii.Drink milk and eat eggs everyday.");
            System.out.println("xi.Never miss exersice even if miss gym sometimes.");
        }
    }
}
