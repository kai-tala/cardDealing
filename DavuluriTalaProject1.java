/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package davuluritalaproject1;



import java.util.Random;

/**

 * Class: 44-241 Computer Programming II

 * Author: Lakshmi Tejaswini Davuluri, Kai Tala.

 * Description: It is a group project with cards shuffling and dealing  a deck of cards.

  * Due:03-04-2025

  * I pledge that I have completed the programming assignment independently.

  * I have not copied the code from a student or any source.

  * I have not given my code to any other student and will not share this code with anyone under any circumstances.

 */
public class DavuluriTalaProject1 {
    public static String[] newDeck(){
        //declares array and assigns it a length of 52
        String[] deck = new String[52];
        
        
        //assigns every index in the array to a suit of cards
       int i = 0;
        while (i < 52) {
            if(i >= 0 && i<=9 || i >=40 && i <=42){
                deck[i] = "Clubs";
            }
            else if(i >= 10 && i <= 19 || i >= 43 && i <= 45){
                deck[i] = "Diamonds";
            }
            else if(i >= 20 && i <= 29 || i >= 46 && i <= 48){
                deck[i] = "Hearts";
            }
            else if(i >= 30 && i <= 39 || i >= 49 && i <= 51){
                deck[i] = "Spades";
            }
            
           i++;   
        }
        return deck;
    }
    
    public static String draw(String[] array, int index){
        //initialize card variable
        String card;
        
        //assign a number/letter to card variable depending on its index
        if(index == 0 || index == 10 || index == 20 || index == 30){
            card = "A of ".concat(array[index]);
        }
        else if(index == 40 || index == 43 || index == 46 || index == 49){
            card = "J of ".concat(array[index]);
        }
        else if(index == 41 || index == 44 || index == 47 || index == 50){
            card = "Q of ".concat(array[index]);
        }
        else if(index == 42 || index == 45 || index == 48 || index == 51){
            card = "K of ".concat(array[index]);
        }
        else{
            int num = (index % 10) + 1;
            String numString = String.valueOf(num);
            card = numString + " of ".concat(array[index]);
        }
        //sets current index as used for future use
        array[index] = "used";
        
        return card;
    }
// method 3 print a single card from deck
 public static void printCard(String[] deck, int index){
        System.out.print(draw(deck,index));
        
    }
   // method 4 print the whole deck of cards 
    public static void printDeck (String[] deck){
        for(int i=0;i<52;i++){
            System.out.println(draw(deck,i));
        }
    }
    // method -5 deal a random card that hasn't been used 
    public static int deal  (String[] deck){
        Random rand = new Random();
        int randomIndex = rand.nextInt(52);
        while("used".equals(deck[randomIndex])){
            randomIndex = rand.nextInt(52);
        }
        return randomIndex;
    }
    
    // new deck for output
    public static void main(String[] args) {
        // Creating and printing a new deck
        String[] deck = newDeck();
        System.out.println("Orginal Order of Deck ");
        printDeck(deck);
        // shuffle deck 1 Randomly deal all 52 cards
        System.out.println("\nShuffle 1 :");
        deck = newDeck();
        for(int i=0;i<52;i++){
            System.out.println(draw(deck,deal(deck)));
        }
       // shuffle deck 2 using print card method 
        System.out.println("\nShuffle 2 :");
        deck = newDeck();
        for(int i=0;i<52;i++){
            printCard(deck,deal(deck));
            System.out.println("");
        }
       // Dealing and printing hands
        deck = newDeck();
        System.out.println(" ");
       int i = 0; 
         while (i < 5) {
         System.out.print("Hand " + (i + 1) + ":");
         int j = 0;
         while (j < 5) {
         printCard(deck, deal(deck));
         j++;
        if(j<5){
           System.out.print(",");
        }
     }
             System.out.println();
      i++;
}
    }
      
}

   
