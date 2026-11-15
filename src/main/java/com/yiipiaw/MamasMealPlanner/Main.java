package com.yiipiaw.MamasMealPlanner;

public class Main {

  // following is to clear the screen for the application running
  public static void clearWithANSICodes() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
  }// attained code from "https://www.baeldung.com/java-clear-console-screen"
  

  public static void main(String args[]){
    
    clearWithANSICodes(); // calling the func that clears the terminal screen for the application running

    System.out.println("Hello World!");
    System.out.println("Welcome to \"Mama's Meal Planner\"!");


  }// main






}// main class (run code from this class)

