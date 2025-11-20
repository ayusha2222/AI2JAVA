package week3;


/**
 * Write a description of class CompoundInterest here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CompoundInterest
{
    public static void main(String[]arg)
    {
        int principle=500;
        int time=2;
        float rate=2.4f; 
        int SI=(int) (principle*time*rate)/1000;
        System.out.println("The simple interest is"+SI);
    }
        
    }