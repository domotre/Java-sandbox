import java.util.Scanner;

public class AgentSelector {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("What is more of your playstyle?");

        System.out.println("A. Aggressive");
        System.out.println("B. Patient");
        System.out.println("C. Supportive");
        System.out.println("D. Strategic");
        System.out.println("E. Flexible");

        System.out.println("Enter your choice");
        String playstyle = input.nextLine();

        while (!playstyle.equalsIgnoreCase("A") && !playstyle.equalsIgnoreCase("B")
                && !playstyle.equalsIgnoreCase("C") && !playstyle.equalsIgnoreCase("D")
                && !playstyle.equalsIgnoreCase("E")) {

            System.out.println("Try again");
            playstyle = input.nextLine();
        }
       
        input.close();
    }
} 