import java.util.Scanner;
public class Game {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("you stand at a crossroad.");
        System.out.print("choose a direction (north/south/east/west): ");
        char choice = input.next().toUpperCase().charAt(0);
        switch (choice) {
            case 'N':
                System.out.println("you head towards a mountain.");break;
            case 'S':
                System.out.println("you walk into a forest."); break;
            case 'E':
                System.out.println("you walked towards a city."); break;
            case 'W':
                System.out.println("you are in a desert."); break;
            default:
                System.out.println("you walked into a wall.");
        }
    }
}