/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package algorithmconstructs.github.ca1;
import java.util.*;
import java.time.*;

// Creates the father Class
class Food {
    String name;
    double weight;
    LocalDate bestBefore;
    
    Food(String name, double weight, LocalDate bestBefore){
        this.name = name;
        this.weight = weight;
        this.bestBefore = bestBefore;
    }
}


// Creates Storage -------
class Storage{
  Food[] storage; 
  int front; //First element
  int rear;   //Last element
  int capacity;   //Capacity of storage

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
      
  }
  
  void remove(){
      
  }
  
  void peek (){
      
  }
  
  void display(){
      
  }
  
  void search (){
      
  }
  
  void toggleMode(){
      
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
        
    }
    
    static void executeOption(String option){
        
        try{
            switch (option){
                case "1" -> {
                    add();
                    break;
                }
                case "2" -> {
                    remove();
                    break;
                }
                case "3" -> {
                    peek();
                    break;
                }
                case "4" -> {
                    display();
                    break;
                }
                case "5" -> {
                    search();
                    break;
                }
                case "6" -> {
                    toggleMode();
                    break;
                }
                case "7" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> {
                    System.out.println("Invalid option.");
                    System.out.print("Must select an option from 1 to 7: ");
                    break;
                }
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Goodbye!");
            return;
        }
    }
}
