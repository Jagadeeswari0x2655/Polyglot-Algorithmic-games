package Tictactoe;
import java.util.*;

//----all global used data in one class----
public class global_data {
  public static char[][] grid = {
        {'1', '2', '3'},
        {'4', '5', '6'},
        {'7', '8', '9'}
    };
    public static int[] used = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    public static char p1Mark,p2Mark;//----Variable to store mark for player1 and player2----
}


//----class to entire Tictactoe game----
public class Tictactoe{
  
  Scanner scanner = new Scanner(System.in);
  
  //----Function as Tictactoe function to start game----
  public Tictactoe(){
      
      char replayChoice;// ----Variable to store 'y' or 'n' to ask user they want to play again----
      int mode;//----Variable to store mode of the game----
      int userTurn = 1; //----Default: Player 1 is human----
      char userMark, aiMark;
      char c;
    
      // ----OUTER LOOP: Controls the entire game session----
      do{
          // ----Display the clean menu to the user----
          System.out.println("=================================");
          System.out.println("       ❌⭕ Tic-Tac-Toe");
          System.out.println("=================================");
      
         // 1. Display Game Mode Menu 
          System.out.println("+-----------------------------------------+");
          System.out.println("|   ❌⭕TIC-TAC-TOE: SELECT GAME MODE     |");
          System.out.println("+-----------------------------------------+");
          System.out.println("|  👤🆚👤  [1] Player vs. Player (Local)  |");
          System.out.println("|  🤖 🌱   [2] Player vs. AI (Easy)       |");
          System.out.println("|  🤖 ⚡   [3] Player vs. AI (Medium)     |");
          System.out.println("|  🤖 🧠   [4] Player vs. AI (Hard)       |");
          System.out.println("+-----------------------------------------+");

          // ----Keep looping until the user gives a valid choice----
          do {
              System.out.print("Enter your choice (1, 2, 3, or 4): ");

              // ----check if user entered anything other than a number----
              if (!scanner.hasNextInt()) {
                  System.out.println("❌Invalid input! Please enter a number.");
                  scanner.nextLine(); // Clear bad text input
                  mode = 0; // Force loop to repeat
                  continue;
              }
              mode = scanner.nextInt();
              scanner.nextLine(); // Remove leftover newline (replaces while (getchar() != '\n'))

              // ----Check if the choice is invalid to print a warning----
              if (mode < 1 || mode > 4) {
                  System.out.printf("%n[ERROR❌] '%d' is invalid! YOUR CHOICE is (1, 2, 3, or 4). Please try again.%n%n", mode);
              }
          } while (mode < 1 || mode > 4); // ----The loop repeats as long as the condition is TRUE----
          
          // ----Ask the user if they want to play again----
          System.out.println("\nDo you want to play again? (y/n): ");
        
          // ----🧹 The Java Broom: Sweeps the full line out of the way instantly----
          replayChoice = scanner.next().trim().charAt(0);
          scanner.nextLine(); // ----Clears out extra input and the Enter key----
          System.out.println();
      }while(replayChoice == 'y' || replayChoice == 'Y');
    
      System.out.println("Thank you for playing the Padlock Game! Goodbye👋.");
      System.out.println();
    }
}
