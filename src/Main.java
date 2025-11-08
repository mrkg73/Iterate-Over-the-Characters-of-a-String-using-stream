import java.util.Scanner;

import java.util.stream.IntStream;


public class Main
{
    public static void main(String[] args)
    {
        //Taking input from user
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your string: ");
        String str =sc.nextLine();

        //Printing the characters using stream
        str.chars().forEach(s->System.out.print((char) s +" "));

    }
}
