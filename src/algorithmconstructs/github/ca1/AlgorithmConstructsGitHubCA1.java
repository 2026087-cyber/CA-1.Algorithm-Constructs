/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package algorithmconstructs.github.ca1;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalDateTime;

// Creates the father Class
    class Food {
        String name;
        double weight;
        LocalDate bestBefore;
        LocalDateTime timeAdded;
    
        Food(String name, double weight, LocalDate bestBefore){
            this.name = name;
            this.weight = weight;
            this.bestBefore = bestBefore;
            this.timeAdded = LocalDateTime.now();
        }
    }

// ===== Subclasses =====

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
    

// ===== Creates Storage -------
    class Storage{
        Food[] storage; 
        int front; //First element
        int rear;   //Last element
        int capacity;   //Capacity of storage
        boolean fifo = true;
        Scanner myScan = new Scanner(System.in);

        Storage (int capacity) {
            this.capacity = capacity;
            this.storage = new Food[capacity];
            this.front = -1;
            this.rear = -1;
        }
  
        boolean IsEmpty(){
            if (front == -1 && rear == -1){
                return true;
            } else {
                return false;
            }
        }
  
        boolean IsFull(){
            if ((rear + 1) % capacity == front){    
                return true;
            } else {
                return false;
            }
        }
  
  
        void add (){
            if (IsFull()){
                System.out.println("\nStorage is Full.");
                return;
            }
      
        //Select food
        String name;
      
        while (true){
            System.out.println("\nMenu: ");
            System.out.println("-Burger");
            System.out.println("-Pizza");
            System.out.println("-Fries");
            System.out.println("-Sandwich");
            System.out.println("-Hotdog");
            System.out.println("\nSelect your option: ");
            name = myScan.nextLine().trim().toLowerCase();

          //Validate type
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
      
        //Type weight
        double weight;
      
        while (true) {
            try {
                System.out.println("\nWeight (gr): ");
                weight = Double.parseDouble(myScan.nextLine());
                if (weight <= 0){
                    System.out.println("\nWeight must be higher than '0'.");
                    System.out.println("Try again.");
                    continue;
                } break;
            } catch (NumberFormatException e){
                System.out.println("\nInvalid Weight.");
                System.out.println("Please enter a number.");
            }
        }
          
      
      //Enter BestBefore date
        LocalDate bestBefore;
        LocalDate today;
      
        while (true){
            try {
                System.out.print("Best Before (YYYY-MM-DD): ");
                bestBefore = LocalDate.parse(myScan.nextLine());
                today = LocalDate.now();
                
            }catch (Exception e) {
                System.out.println("Invalid date.");
                System.out.println("Please use YYYY-MM-DD.");
                continue;
            }
            
            if (bestBefore.isBefore(today) || bestBefore.isAfter(today.plusWeeks(2))){
                System.out.println("Date must be between today and 2 week ahead.");
                continue;
            } break;
        }
        
        // ====Create Food ====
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
        
        
        // Add Food to Storage
            if (IsEmpty()){
                front = rear = 0;
            } else {
                rear = (rear + 1) % capacity;
            } 
        
            storage[rear] = food;
            System.out.println("\n" + food.name + " added to the storage.");
            
        }
    
    
        void removeFirst(){
            if (IsEmpty()) {
                System.out.println("\nStorage is empty.");
            } else {
                System.out.println("\nThe first element was removed: " + 
                    storage[front].name);
            
                if (front == rear) {
                    front = rear = -1;
                } else {
                    front = (front + 1) % capacity;
                }
            }
        }
  
        void removeLast(){
            if (IsEmpty()) {
                System.out.println("\nStorage is empty.");
            } else {
                System.out.println("\nThe last element was removed: " + 
                    storage[rear].name);
            
                if (front == rear) {
                    front = rear = -1;
                } else if (rear == 0) {
                    rear = capacity - 1;
                } else {
                    rear--;
                }
            }
        }
  
        void peek (){
            if (IsEmpty()) {
                System.out.println("\nStorage is empty.");
                return;
            }
      
            if (fifo){
                System.out.println("\nFirst product: " + storage[front].name);
                System.out.println("Weight: " + storage[front].weight);
                System.out.println("BestBefore: " + storage[front].bestBefore);
            } else {
                System.out.println("\nLast product: " + storage[rear].name);
                System.out.println("Weight: " + storage[rear].weight);
                System.out.println("BestBefore: " + storage[rear].bestBefore);
            }
        }
      
  
        void display(){
            if (IsEmpty()) {
                System.out.println("\nStorage is empty.");
                return;
            }
      
            int i = front;
      
            while (true) {
                System.out.println("\n" +
                        storage[i].name + " - " +
                        storage[i].weight + " - " +
                        storage[i].bestBefore + " - " +
                        storage[i].timeAdded);

                if (i == rear){
                    break;
                }
          
                i = (i + 1) % capacity;
            }
        }
  
        void search (){
            
            if (IsEmpty()) {
                System.out.println("\nStorage is empty.");
                return;
            }
            
            System.out.println("\nEnter food name: ");
            String name = myScan.nextLine().trim();
            
            int i = front;
            int count = 0;
            System.out.println("\nName  |  Weight  |  Best Before");
            
            while (true) {
                if (storage[i].name.equalsIgnoreCase(name)){
                    System.out.println(storage[i].name + " | " + 
                            storage[i].weight + " | " +
                            storage[i].bestBefore);
                    count++;
                }
                
                if (i == rear){
                    break;
                }
                
                i = (i + 1) % capacity;
            }
            if (count == 0){
                System.out.println("\nFood not found.");
            } else {
                System.out.println("\nNumber of products: " + count);
            }
        }
  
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

    static Scanner myScan = new Scanner(System.in);
    static Storage storage = new Storage(10);
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String option;
        do {          //Repeats the menu until the user chooses option 7
            showMenu();   //Menu method
            option = myScan.nextLine().trim();
            executeOption(option);    //Execute queries chosen method
        } while (!option.equals("7"));
    }
    
    static void showMenu(){
        System.out.println("\nWelcome to the Storage");
        System.out.println("===================================");
        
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
    
    static void executeOption(String option){
        
        try{
            switch (option){
                case "1" -> {
                    storage.add();
                    break;
                }
                
                case "2" -> {
                    if (storage.fifo){
                        storage.removeFirst();
                    } else {
                        storage.removeLast();
                    }
                    break;
                }
                
                case "3" -> {
                    storage.peek();
                    break;
                }
                
                case "4" -> {
                    storage.display();
                    break;
                }
                
                case "5" -> {
                    storage.search();
                    break;
                }
                
                case "6" -> {
                    storage.toggleMode();
                    break;
                }
                
                case "7" -> {
                    System.out.println("\nGoodbye!");
                    return;
                }
                
                default -> {
                    System.out.println("\nInvalid option.");
                    System.out.print("Must select an option from 1 to 7: ");
                    break;
                }
            }
            
        } catch (Exception e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }
}
