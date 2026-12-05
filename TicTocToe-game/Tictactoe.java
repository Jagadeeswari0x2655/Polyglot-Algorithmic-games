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
}


//----class to entire Tictactoe game----
public class Tictactoe{
  
  Scanner scanner = new Scanner(System.in);
  
  //----Function as Tictactoe function to start game----
  public Tictactoe(){
      
      char replayChoice;// ----Variable to store 'y' or 'n' to ask user they want to play again----
    
      // ----OUTER LOOP: Controls the entire game session----
      do{
        
         
          
          // ----Ask the user if they want to play again----
          System.out.printf("\nDo you want to play again? (y/n): ");
        
          // ----🧹 The Java Broom: Sweeps the full line out of the way instantly----
          replayChoice = scanner.next().trim().charAt(0);
          scanner.nextLine(); // ----Clears out extra input and the Enter key----
          System.out.println();
      }while(replayChoice == 'y' || replayChoice == 'Y');
    
      System.out.printf("Thank you for playing the Padlock Game! Goodbye👋.\n\n");
    }
}
