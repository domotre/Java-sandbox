import java.util.Scanner;

public class AgentSelector {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Do you prefer attacking or defending?");
        String preference = input.nextLine();

        System.out.println("Do you like healing? (yes/no)");
        String healing = input.nextLine();

        if (preference.equalsIgnoreCase("attacking")) {
            if (healing.equalsIgnoreCase("yes")) {
                System.out.println("You should play as Phoenix");
            } else {
                System.out.println("You should play as Jett");
            }
        } else if (preference.equalsIgnoreCase("defending")) {
            if (healing.equalsIgnoreCase("yes")) {
                System.out.println("You should play as Sage");
            } else {
                System.out.println("You should play as Cypher");
            }
        } else {
            System.out.println("Invalid playstyle. Please try again.");
        }

        input.close();
    }
}