import java.util.Scanner;
    public class Password {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("enter word: ");
            String word = input.nextLine();
            for (int i = 0; i < word.length(); i++) { System.out.print("*");
            }
        }
    }
