import java.util.Scanner;
    public class TicketSeller {
        public static void main(String[] args) {Scanner input = new Scanner(System.in);
            int tickets = 20; while (tickets > 0) {
                System.out.println("tickets left: " + tickets);
                System.out.print("how many tickets do you want "); int amount = input.nextInt();
                if (amount > tickets) { System.out.println("sorry, only " + tickets + " are left!");
                } else {
                    tickets -= amount;
                    System.out.println("you have " + amount + " ticket(s)");
                }
                System.out.println();
            }
            System.out.println("all tickets are sold out.");
        }
    }
