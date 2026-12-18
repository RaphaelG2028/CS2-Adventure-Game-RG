import java.util.Scanner;
public class Main {

   public static void main(String []args) {
      System.out.println("Starting a new adventure...\n");
      String command = ""; 
      boolean hasID = false; 
      boolean isLate = false; 

      //  SCENE 1 etnering 
      System.out.println("It's 8:02 AM. You walk through the front doors of school.");
      System.out.println("Students are holding up the QR codes on their IDs to the scanners by the door.");
      System.out.println("The security guard is watching closely.");

      command = getCommand("Do you have your student ID with you? (y/n)");

      if (command.equals("y"))
      {
         hasID = true;
         System.out.println("You hold your ID up to the scanner. It reads the QR code. *BEEP* The light turns green.");
         System.out.println("You're in, and your free periods are safe.");
      }
      else if (command.equals("n"))
      {
         hasID = false;
         System.out.println("You pat your pockets... no ID.");
         System.out.println("The guard points to the clipboard. \"Sign-in sheet. You know the rule.\"");
         System.out.println("You write your name and the time.");
         System.out.println("No ID means no free periods for the rest of the day.");
      }
      else
      {
         System.out.println("Bad input. Press RUN to restart!");
         return; // ends early
      }

      // SCENE 2LOBY 
      System.out.println("\nYou walk into the lobby. Your class is on the 6th floor.");
      System.out.println("The elevator operator is holding the elevator door open.");
      System.out.println("The stairwell is around the corner.");

      command = getCommand("Do you take the ELEVATOR (e) or the STAIRS (s)?");

            if (command.equals("e"))
      {
         System.out.println("You step up to the elevator. The operator keeps all the elevator");
         System.out.println("passes in a folder inside the elevator. He flips through it.");

         command = getCommand("Is there an elevator pass with your name on it? (y/n)");

         if (command.equals("y"))
         {
            System.out.println("\"Here you are,\" he says, and lets you on. He pulls the lever.");
            System.out.println("But the elevator is packed, and it stops on EVERY floor.");
            System.out.println("2... 3... 4... The clock is about to change.");

            command = getCommand("Do you STAY on the elevator (w) or get off and take the STAIRS (s)?");

            if (command.equals("w"))
            {
               isLate = true;
               System.out.println("The doors finally open on 6... right after the bell rings.");
               System.out.println("You're late.");
            }
            else if (command.equals("s"))
            {
               System.out.println("You squeeze off on 4 and run up two flights.");
               System.out.println("You make it to the 6th floor right as the bell rings.");
            }
            else
            {
               System.out.println("Bad input. Press RUN to restart!");
               return;
            }
         }
         else if (command.equals("n"))
         {
            System.out.println("\"No pass, no ride,\" the operator says.");
            System.out.println("Just then, Ms. Dinko and a group of teachers crowd onto the elevator.");
            // fin THE STAIRS / SNEAK BEHIND mS.DINKO CHOICE HERE
         }
         else
         {
            System.out.println("Bad input. Press RUN to restart!");
            return;
         }
      } // END OF ELEVATOR 
      else if (command.equals("s"))
      {
         System.out.println("You take the stairs. Six flights. Your legs burn.");
         System.out.println("You make it to the 6th floor right as the bell rings, out of breath.");
      }
      else
      {
         System.out.println("Bad input. Press RUN to restart!");
         return;
      }
System.out.println("\nYou walk into the lobby. Your class is on the 6th floor.");
      System.out.println("The elevator operator is holding the elevator door open.");
      System.out.println("The stairwell is around the corner.");

      command = getCommand("Do you take the ELEVATOR (e) or the STAIRS (s)?");

      if (command.equals("e"))
      {
         System.out.println("You step up to the elevator. The operator keeps all the elevator");
         System.out.println("passes in a folder inside the elevator. He flips through it.");

         command = getCommand("Is there an elevator pass with your name on it? (y/n)");

         if (command.equals("y"))
         {
            System.out.println("\"Here you are,\" he says, and lets you on. He pulls the lever.");
            System.out.println("But the elevator is packed, and it stops on EVERY floor.");
            System.out.println("2... 3... 4... The clock is about to change.");

            command = getCommand("Do you STAY on the elevator (w) or get off and take the STAIRS (s)?");

            if (command.equals("w"))
            {
               isLate = true;
               System.out.println("The doors finally open on 6... right after the bell rings.");
               System.out.println("You're late.");
            }
            else if (command.equals("s"))
            {
               System.out.println("You squeeze off on 4 and run up two flights.");
               System.out.println("You make it to the 6th floor right as the bell rings.");
            }
            else
            {
               System.out.println("Bad input. Press RUN to restart!");
               return;
            }
         }
         else if (command.equals("n"))
         {
            System.out.println("\"No pass, no ride,\" the operator says.");
            System.out.println("Just then, Ms. Dinko and a group of teachers crowd onto the elevator.");

   } 
   private static Scanner scan = new Scanner(System.in);

   public static String getCommand(String prompt)
   {
      System.out.println("\n▶︎▶︎▶︎ " + prompt);
      String command = scan.nextLine().toLowerCase().trim();
      return command;
   } 
} 