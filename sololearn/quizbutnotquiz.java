import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner closet = new Scanner(System.in);
        System.out.println("Welcome to the closet! What do you want to put in the closet? ");
        String sClosetStraight = closet.nextLine();
        String[] sCloset = new String[5];
        System.out.println("Enter an item to put in the (1)closet: ");
        sCloset[0] = closet.nextLine();
        System.out.println("Enter an item to put in the (2)closet: ");
        sCloset[1] = closet.nextLine();
        System.out.println("Enter an item to put in the (3)closet: ");
        sCloset[2] = closet.nextLine();
        System.out.println("Enter an item to put in the (4)closet: ");
        sCloset[3] = closet.nextLine();
        System.out.println("Enter an item to put in the (5)closet: ");
        sCloset[4] = closet.nextLine();

        System.out.println("What do you want to take out of the closet asshole? there are " +
         sCloset.length + " items in the closet.");
        int sTakeOut = closet.nextInt();
        sCloset[sTakeOut] = "";

        System.out.println("You have taken out the item at index " + sTakeOut + " from the closet.");
        System.out.println("The closet now contains: "+String.join(",", sCloset));
    }
}