import java.util.Scanner;
public class Thermostat {
    public static void main(String[] args) { Scanner input = new Scanner(System.in);
        System.out.print("enter temperature: ");
        int temp = input.nextInt();
        System.out.print("is the window open. (yes/no): ");
        boolean isWindowOpen = input.nextBoolean();
        if (isWindowOpen) { System.out.println("ERROR: close window before adjusting climate");
        } else if (temp < 18) { System.out.println("heating ON.");
        } else if (temp <= 25) { System.out.println("systems idle (saving Energy).");
        } else { System.out.println("ac on.");
        }
    }
}
