/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package algorithmconstructs.github.ca1;

import java.util.Scanner; // Reads input from the keyboard
import java.time.LocalDate;  //Stores dates
import java.time.LocalDateTime;   //Stores date and time

// Parent Class for all food types
    class Food {
        String name;
        double weight;
        LocalDate bestBefore;
        LocalDateTime timeAdded;
    
        // Constructor for creating a Food object
        Food(String name, double weight, LocalDate bestBefore){
            this.name = name;
            this.weight = weight;
            this.bestBefore = bestBefore;
            this.timeAdded = LocalDateTime.now();  //Automatically Records when the "food" is created
        }
    }

// ===== Subclasses =====
    // Each subclass represents a different food type
    class Burger extends Food{
        Burger(double weight, LocalDate bestBefore) { super ("Burger", weight, bestBefore);}
    }
    class Pizza extends Food{
        Pizza(double weight, LocalDate bestBefore) { super ("Pizza", weight, bestBefore);}
    }
    class Fries extends Food{
        Fries(double weight, LocalDate bestBefore) { super ("Fries", weight, bestBefore);}
    }
    class Sandwich extends Food{
        Sandwich(double weight, LocalDate bestBefore) { super ("Sandwich", weight, bestBefore);}
    }
    class Hotdog extends Food{
        Hotdog(double weight, LocalDate bestBefore) { super ("Hotdog", weight, bestBefore);}
    }
    

// ===== Storage -------
    // Storage uses a circular Food array
    class Storage{
        Food[] storage; 
        
        int front; // Position of the first element
        int rear;   // Position of the last element
        int capacity;   // Maximum storage capacity
        boolean fifo = true; // Starts in "FIFO mode"
        Scanner myScan = new Scanner(System.in);  //Reads user input

        // Creates the storage with the selected capacity
        Storage (int capacity) {
            this.capacity = capacity;
            this.storage = new Food[capacity];
            // -1 means that the storage is empty
            this.front = -1;
            this.rear = -1;
        }
        
        //Checks if the storage is empty
        boolean IsEmpty(){
            if (front == -1 && rear == -1){
                return true;
            } else {
                return false;
            }
        }
        
//Checks if the storage is full
        boolean IsFull(){
            if ((rear + 1) % capacity == front){    
                return true;
            } else {
                return false;
            }
        }
  
        //Adds a new food item to the storage
        void add (){
            if (IsFull()){          // Stop if there is no available space
                System.out.println("\nStorage is Full.");
                return;
            }
      
        //Ask the user to select a food type
        String name;
      
        while (true){
            // Display the available food type
            System.out.println("\nMenu: ");
            System.out.println("-Burger");
            System.out.println("-Pizza");
            System.out.println("-Fries");
            System.out.println("-Sandwich");
            System.out.println("-Hotdog");
            System.out.print("\nSelect your option: ");
            name = myScan.nextLine().trim().toLowerCase(); //Reads the user input

          //Validate the selected food type
          if (!name.equalsIgnoreCase("burger") &&
                !name.equalsIgnoreCase("pizza") &&
                !name.equalsIgnoreCase("fries") &&
                !name.equalsIgnoreCase("sandwich") &&
                !name.equalsIgnoreCase("hotdog")){
            System.out.println("\nWrong food type.");
            System.out.println("Try again!");
            continue;
          
          } break;
        }
      
        //Ask the user for the food weight
        double weight;
      
        while (true) {
            try {
                System.out.print("\nWeight (gr): ");
                //Convert the input from String to double
                weight = Double.parseDouble(myScan.nextLine());
                // Weight must be greater than zero
                if (weight <= 0){
                    System.out.println("\nWeight must be higher than '0'.");
                    System.out.println("Try again.");
                    continue;
                } break;
            } catch (NumberFormatException e){  // Handles input that is not a number 
                System.out.println("\nInvalid Weight.");
                System.out.println("Please enter a number.");
            }
        }
          
      
      //Ask the user for the Best-Before date
        LocalDate bestBefore;
        LocalDate today;
      
        while (true){
            try {
                System.out.print("Best Before (YYYY-MM-DD): ");
                // Convert the input into a LocalDate
                bestBefore = LocalDate.parse(myScan.nextLine());
                // Gets today's date
                today = LocalDate.now();
                
            }catch (Exception e) {   // Handles an invalid date
                System.out.println("\nInvalid date.");
                System.out.println("Please use YYYY-MM-DD.");
                continue;
            }
            
            //Date must be between "today" and 2 weeks from "today"
            if (bestBefore.isBefore(today) || bestBefore.isAfter(today.plusWeeks(2))){
                System.out.println("Date must be between today and 2 week ahead.");
                continue;
            } break;
        }
        
        // ==== Create Food ====
            //Create the correct food subclass
            Food food;
            if (name.equalsIgnoreCase("burger")) {
                food = new Burger(weight, bestBefore);
            } else if (name.equalsIgnoreCase("pizza")) {
                food = new Pizza(weight, bestBefore);
            } else if (name.equalsIgnoreCase("fries")) {
                food = new Fries(weight, bestBefore);
            } else if (name.equalsIgnoreCase("sandwich")) {
                food = new Sandwich(weight, bestBefore);
            } else {
                food = new Hotdog(weight, bestBefore);
            }
        
        
        // Add Food to the "rear" of the array
            if (IsEmpty()){      
                front = rear = 0;      // First food goes into position 0
            } else {                   // Move rear to the next position
                rear = (rear + 1) % capacity;
            } 
            //Store the food object
            storage[rear] = food;
            System.out.println("\n" + food.name + " added to the storage.");
            
        }
    
        // Removes the first element from the storage
        void removeFirst(){
            if (IsEmpty()) {   //Cannot remove if storage is empty
                System.out.println("\nStorage is empty.");
            } else {    
                System.out.println("\nThe first element was removed: " + 
                    storage[front].name);
            
                if (front == rear) {   // If there is only one element, storage becomes empty
                    front = rear = -1;
                } else {    //Moves "front" to the next position
                    front = (front + 1) % capacity;
                }
            }
        }
        // Remove the last element from the storage
        void removeLast(){
            if (IsEmpty()) {     // Cannot remove if storage is empty
                System.out.println("\nStorage is empty.");
            } else {
                System.out.println("\nThe last element was removed: " + 
                    storage[rear].name);
            
                if (front == rear) {   //If there is only one element, storage becomes empty
                    front = rear = -1;
                } else if (rear == 0) {  // If "rear" is at position 0, move it to the end
                    rear = capacity - 1;
                } else {     // Otherwise move rear one position backwards
                    rear--;
                }
            }
        }
        // Shows the next element that would be removed without removing it
        void peek (){
            if (IsEmpty()) { 
                System.out.println("\nStorage is empty.");
                return;
            }
            // FIFO removes from "front"
            if (fifo){ 
                System.out.println("\nFirst product: " + storage[front].name);
                System.out.println("Weight: " + storage[front].weight);
                System.out.println("BestBefore: " + storage[front].bestBefore);
            // LIFO removes from "rear"
            } else {
                System.out.println("\nLast product: " + storage[rear].name);
                System.out.println("Weight: " + storage[rear].weight);
                System.out.println("BestBefore: " + storage[rear].bestBefore);
            }
        }
      
        //Displays all elements currently in the storage
        void display(){
            if (IsEmpty()) {
                System.out.println("\nStorage is empty.");
                return;
            }
            //Start from the first food (front)
            int i = front;
            System.out.println("\n Name  |  Weight  |   Best Before   |   Day entered");
            System.out.println("===========================================================");
            
            //Move through the storage (array)
            while (true) {
                //Display "Food information"
                System.out.println(
                        storage[i].name + " | " +
                        storage[i].weight + " | " +
                        storage[i].bestBefore + " | " +
                        storage[i].timeAdded);
                //Stop when we reach the last element (rear)
                if (i == rear){
                    break;
                }
                // Move to the next position
                i = (i + 1) % capacity;
            }
        }
        //Searches for all food items with a specific name
        void search (){
            if (IsEmpty()) {
                System.out.println("\nStorage is empty.");
                return;
            }
            //Ask the user which food to search for
            System.out.print("\nEnter food name: ");
            String name = myScan.nextLine().trim();
            
            int i = front;
            int count = 0;
            System.out.println("\nName  |  Weight  |  Best Before");
            //Check every stored element
            while (true) {
                if (storage[i].name.equalsIgnoreCase(name)){
                    //Display matching element
                    System.out.println(storage[i].name + " | " + 
                            storage[i].weight + " | " +
                            storage[i].bestBefore);
                    count++;
                }
                //Stop when the "rear" is reached
                if (i == rear){
                    break;
                }
                // Move to the next position
                i = (i + 1) % capacity;
            }
            //Display search result
            if (count == 0){
                System.out.println("\nFood not found.");
            } else {
                System.out.println("\nNumber of products: " + count);
            }
        }
        // Changes between FIFO and LIFO mode
        void toggleMode(){
            if (fifo == true){
                fifo = false;
                System.out.println("\nMode changed to LIFO");
            } else {
                fifo = true;
                System.out.println("\nMode changed to FIFO");
            }
        }
    }


/**
 *
 * @author alvar
 */
public class AlgorithmConstructsGitHubCA1 {

    static Scanner myScan = new Scanner(System.in); //Scanner used by the main menu
    static Storage storage = new Storage(10); //Creates storage with a maximum capacity "10"
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String option;
        //Keep showing the "menu" until the user chooses "7"
        do {          
            showMenu();   //Menu method
            option = myScan.nextLine().trim();  //Read the user's menu option
            executeOption(option);    //Execute the selected option
        } while (!option.equals("7"));
    }
    //Display the main menu
    static void showMenu(){
        System.out.println("\nWelcome to the Storage");
        System.out.println("===================================");
        //Show the current storage mode
        if (storage.fifo){
            System.out.println("Current mode: FIFO");
        } else {
            System.out.println("Current mode: LIFO");
        }
        
        System.out.println("===================================");
        System.out.println("1.Add");
        System.out.println("2.Remove");
        System.out.println("3.Peek");
        System.out.println("4.Display");
        System.out.println("5.Search");
        System.out.println("6.ToggleMode");
        System.out.println("7.Exit");
        System.out.println("====================================");
        System.out.print("Select an option from 1 to 7: ");
        
    }
    // Executes the operation selected by the user
    static void executeOption(String option){
        
        try{
            switch (option){
                //Add a new food element
                case "1" -> {
                    storage.add();
                    break;
                }
                //Remove element according to the current mode
                case "2" -> {
                    if (storage.fifo){
                        storage.removeFirst();
                    } else {
                        storage.removeLast();
                    }
                    break;
                }
                //Show the first or last element depending on the current mode (FIFO/LIFO)
                case "3" -> {
                    storage.peek();
                    break;
                }
                //Display all stored element
                case "4" -> {
                    storage.display();
                    break;
                }
                //Search for a specific element into the storage
                case "5" -> {
                    storage.search();
                    break;
                }
                //Change between FIFO and LIFO mode
                case "6" -> {
                    storage.toggleMode();
                    break;
                }
                //Exit the program
                case "7" -> {
                    System.out.println("\nGoodbye!");
                    return;
                }
                //Handle an invalid menu option
                default -> {
                    System.out.println("\nInvalid option.");
                    System.out.print("Must select an option from 1 to 7: ");
                    break;
                }
            }
            
        } catch (Exception e) {
            //Display an error instead of crashing the program
            System.out.println("\nError: " + e.getMessage());
        }
    }
}
