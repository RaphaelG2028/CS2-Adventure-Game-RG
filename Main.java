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

      // SCENE 2LOBBY 
      System.out.println("\nYou walk into the lobby. Your class is on the 6th floor.");
      System.out.println("The elevator operator is holding the elevator door open.");
      System.out.println("The stairwell is around the corner.");

      command = getCommand("Do you take the ELEVATOR (e) or the STAIRS (s)?");

      if (command.equals("e"))
      {
         System.out.println("You step up to the elevator. The operator keeps all the elevator");
         System.out.println("passes in a folder inside the elevator. He flips through it.");

         command = getCommand("Is there an elevator pass with your name on it? (y/n)");
   }
   
}
