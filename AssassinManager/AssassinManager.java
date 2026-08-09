/*
 * AssassinManager.java
 *
 * TCSS 143 - Summer 2026
 * Assignment 6
 */
 
/**
 * Manages the game logic, kill ring, and graveyard for the Assassin game
 * using circular and linear linked list.
 *
 * @author Gavin Gray
 * @version 5 August 2026
 */
public class AssassinManager {
   
   /**
    * Inner class representing a node in the kill ring or graveyard list.
    */
   private static class Node {
      
      /**
       * The assassin's name.
       */
      private String myName;
      
      /**
       * The name of the assassin who killed this victim.
       */
      private String myKiller;
      
      /**
       * Reference to the next node in the list.
       */
      private Node myNext;
      
      /**
       * Constructs a new Node with the given name.
       *
       * @param theName The name of the assassin.
       */ 
      public Node(String theName) {
         myName = theName;
         myNext = null;
         myKiller = null;
      }
   }
   
   /**
    * The circular linked list representing the active kill ring.
    */
   private Node myKillRing;
   
   /**
    * The linear linked list representing the graveyard of victims.
    */
   private Node myGraveyard;
   
   /**
    * Initializes the kill ring with the given array of names.
    *
    * @param theNames The array of player names to build the kill ring.
    */
   public AssassinManager(final String[] theNames) {
      myKillRing = new Node(theNames[0]);
      
      Node curr = myKillRing;
      for (int i = 1; i < theNames.length; i++) {
         curr.myNext = new Node(theNames[i]);
         curr = curr.myNext;
      }
      
      // Point last node back to the first node.
      curr.myNext = myKillRing;
      
      myGraveyard = null;
   }
   
   /**
    * Displays current kill ring members and who each is targeting.
    */
   public void printKillRing() {
      Node curr = myKillRing;
      
      do {
         System.out.printf("\t\t  %s is targeting %s\n", 
                           curr.myName, curr.myNext.myName);
         
         curr = curr.myNext;
      } while (curr != myKillRing);
   }
   
   /**
    * Displays members in graveyard in reverse-kill order.
    */
   public void printGraveyard() {
      Node curr = myGraveyard;
      
      while (curr != null) {
         System.out.printf("\t\t  %s was killed by %s\n", 
                           curr.myName, curr.myKiller);
         
         curr = curr.myNext;
      }
   }
   
   /**
    * Checks if the given name is currently in the kill ring.
    *
    * @param theName The player name to search for.
    * @return True if player is in kill ring, false otherwise.
    */
   public boolean killRingContains(String theName) {
      boolean inRing = false;
      Node curr = myKillRing;
      
      do {
         if (curr.myName.equalsIgnoreCase(theName)) {
            inRing = true;
         }
         
         curr = curr.myNext;
      } while (curr != myKillRing && !inRing);
      
      return inRing;
   }
   
   /**
    * Checks if the given name is currently in the graveyard.
    *
    * @param theName The player name to search for.
    * @return True if player is in graveyard, false otherwise.
    */
   public boolean graveyardContains(String theName) {
      boolean inGraveyard = false;
      Node curr = myGraveyard;
      
      while (curr != null && !inGraveyard) {
         if (curr.myName.equalsIgnoreCase(theName)) {
            inGraveyard = true;
         }
         
         curr = curr.myNext;
      }
      
      return inGraveyard;
   }
   
   /**
    * Checks whether the game has ended.
    *
    * @return True if only one player remains, false otherwise.
    */
   public boolean isGameOver() {
      return myKillRing != null && myKillRing.myNext == myKillRing;
   }
   
   /**
    * Gets the name of the game's winner.
    *
    * @return Name of surviving player.
    * @throws IllegalStateException If game is not over.
    */
   public String getWinner() {
      String winnerName;
      
      if (isGameOver()) {
         winnerName = myKillRing.myName;
      } else {
         throw new IllegalStateException();
      }
      
      return winnerName;
   }
   
   /**
    * Kills the player with the given name, placing them in the graveyard.
    *
    * @param theName The player to be assassinated.
    * @throws IllegalArgumentException If name is not in kill ring.
    * @throws IllegalStateException If the game is already over.
    */
   public void kill(String theName) {
      if (isGameOver()) {
         throw new IllegalStateException();
      }
      
      if (!killRingContains(theName)) {
         throw new IllegalArgumentException();
      }
      
      Node curr = myKillRing;
      while (!curr.myNext.myName.equalsIgnoreCase(theName)) {
         curr = curr.myNext;
      }
         
      // Victim is the node after the curr Node;
      Node victim = curr.myNext;
      
      // If the victim is the first Node.
      if (victim == myKillRing) {
         myKillRing = myKillRing.myNext;
      }
         
      curr.myNext = victim.myNext;
      
      // Record killer and add vicitm to the front of the graveyard.
      victim.myKiller = curr.myName;
      victim.myNext = myGraveyard;
      myGraveyard = victim;
   }
}