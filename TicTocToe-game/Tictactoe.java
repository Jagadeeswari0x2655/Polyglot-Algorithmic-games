package Tictactoe;
import java.util.*;

//----class to entire Tictactoe game----
public class Tictactoe{
  
  Scanner scanner = new Scanner(System.in);
  //----all global used data in one class----
      public static char[][] grid = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
      };
      public static int[] used = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
      public static char p1Mark,p2Mark;//----Variable to store mark for player1 and player2----
  
  //----Function as Tictactoe function to start game----
  public void Tictactoe(){
      
      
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

          // ----Setup Players & Marks----
          if (mode == 1) {
                do {
                    System.out.print("Player 1, choose your mark (X or O): ");
                    String input = scanner.nextLine().trim();
                    c = input.isEmpty() ? ' ' : input.charAt(0); // Safely grab first character
                    if (c != 'X' && c != 'O') {
                        System.out.println("Invalid input! Please enter X or O.");
                    }
                } while (c != 'X' && c != 'O');
                p1Mark = c;
                p2Mark = (p1Mark == 'X') ? 'O' : 'X';
          } else {
              // ----set the turn----
              while (true) {
                    System.out.print("Do you want to be Player 1 (moves 1st) or Player 2 (moves 2nd)? (1/2): ");
                    if (scanner.hasNextInt()) {
                        userTurn = scanner.nextInt();
                        scanner.nextLine(); // ----Clear extra input buffer----
                        if (userTurn == 1 || userTurn == 2) {
                              break;
                        }
                    } else {
                        scanner.nextLine(); // ----Clear invalid text input from buffer----
                    }
                    System.out.println("Invalid input! Please enter 1 or 2.");
              }
              // ----set the usermark----
              do {
                    System.out.print("Choose your mark (X or O): ");
                    String input = scanner.nextLine().trim();
                    userMark = input.isEmpty() ? ' ' : Character.toUpperCase(input.charAt(0));

                    if (userMark != 'X' && userMark != 'O') {
                        System.out.println("Invalid input! Please enter X or O.");
                    }
              } while (userMark != 'X' && userMark != 'O');
              aiMark = (userMark == 'X') ? 'O' : 'X';
              // ----Assign marks to Player 1 and Player 2 slots based on user's turn choice----
              if (userTurn == 1) {
                  p1Mark = userMark;
                  p2Mark = aiMark;
              } else {
                  p1Mark = aiMark;
                  p2Mark = userMark;
              }
          }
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

    //----function to print instructions----
    private void printInstructions(int mode, int userTurn) {
        System.out.println("\n+-----------------------------------------+");
        System.out.println("| 📜 HOW TO PLAY |");
        System.out.println("+-----------------------------------------+");

        // 1. Dynamic Matchup & Symbol Info
        if (mode == 1) {
            System.out.println("• MODE: Player vs. Player (Local)");
            System.out.printf("• MARKS: Player 1 is [%c] | Player 2 is [%c]%n", p1Mark, p2Mark);
        } else {
            String difficulty = (mode == 2) ? "Easy 🌱" : (mode == 3) ? "Medium ⚡" : "Hard 🧠";
            System.out.printf("• MODE: Player vs. AI (%s)%n", difficulty);
            if (userTurn == 1) {
                System.out.printf("• PLAYER 1 (Moves 1st): You [%c]%n", p1Mark);
                System.out.printf("• PLAYER 2 (Moves 2nd): AI [%c]%n", p2Mark);
            } else {
                System.out.printf("• PLAYER 1 (Moves 1st): AI [%c]%n", p1Mark);
                System.out.printf("• PLAYER 2 (Moves 2nd): You [%c]%n", p2Mark);
            }
        }

        // 2. Core Rules & Input Guide
        System.out.println("• GOAL: Get 3 of your marks in a row");
        System.out.println(" (horizontal, vertical, or diagonal).");
        System.out.println("• CONTROLS: Enter a number (1-9) to place");
        System.out.println(" your mark on an empty square:\n");

        // 3. Numbered Reference Grid
        System.out.println(" 1 | 2 | 3 ");
        System.out.println(" ---+---+---");
        System.out.println(" 4 | 5 | 6 ");
        System.out.println(" ---+---+---");
        System.out.println(" 7 | 8 | 9 \n");

        // 4. Mode-Specific Tip
        if (mode == 2) {
            System.out.println("• TIP: Easy AI makes random moves.");
        } else if (mode == 3) {
            System.out.println("• TIP: Medium AI will block your wins!");
        } else if (mode == 4) {
            System.out.println("• TIP: Hard AI plays optimally. Good luck!");
        }
        System.out.println("+-----------------------------------------+\n");
    }
    
    //----printgrid functions----
    private void printGrid() {
        final String CYAN_BOLD = "\033[1;36m";
        final String YELLOW_BOLD = "\033[1;33m";
        final String WHITE = "\033[0;37m";
        final String RESET = "\033[0m";

        for (int i = 0; i < 3; i++) {
          for (int j = 0; j < 3; j++) {
              if (grid[i][j] == 'X') {
                  System.out.printf("%s%c%s", CYAN_BOLD, grid[i][j], RESET);
              } else if (grid[i][j] == 'O') {
                  System.out.printf("%s%c%s", YELLOW_BOLD, grid[i][j], RESET);
              } else {
                  System.out.printf("%s%c%s", WHITE, grid[i][j], RESET);
              }

              if (j < 2) {
                  System.out.print("|"); // Vertical divider between columns
              }
          }
          System.out.println(); // Move to the next row
          if (i < 2) {
              System.out.println("---+---+---"); // Horizontal divider between rows
          }
        }
     }
  
     // Method to change the value in grid to number (1-9)
     private void changeGridNumber(int choice) {
        switch (choice) {
          case 1: grid[0][0] = '1'; break;
          case 2: grid[0][1] = '2'; break;
          case 3: grid[0][2] = '3'; break;
          case 4: grid[1][0] = '4'; break;
          case 5: grid[1][1] = '5'; break;
          case 6: grid[1][2] = '6'; break;
          case 7: grid[2][0] = '7'; break;
          case 8: grid[2][1] = '8'; break;
          case 9: grid[2][2] = '9'; break;
        }
    }
    // Method to change the value in grid to symbol
    private void changeGridSymbol(int choice, char symbol) {
      switch (choice) {
        case 1: grid[0][0] = symbol; break;
        case 2: grid[0][1] = symbol; break;
        case 3: grid[0][2] = symbol; break;
        case 4: grid[1][0] = symbol; break;
        case 5: grid[1][1] = symbol; break;
        case 6: grid[1][2] = symbol; break;
        case 7: grid[2][0] = symbol; break;
        case 8: grid[2][1] = symbol; break;
        case 9: grid[2][2] = symbol; break;
      }
    }
}
