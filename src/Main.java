import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        char choice;
        String result;


        System.out.println(" Party affiliations menu");
        System.out.println("D = Democrat");
        System.out.println("R = Republic");
        System.out.println("I = Independent");
        System.out.println("Enter your choice (D, R, or I: ");
        choice = input.next().charAt(0);

            if (choice == 'D')
            {
            result = " You get a Democratic Donkey";
            }
            else if ( choice == 'R')
            {
                result = "You get a republican Elephant. ";}
           else if ( choice == 'I') {
            result = "You get a Independent Person. ";}
          else {
              result = "You get other";
            }
          System.out.print( result);

    }
}

