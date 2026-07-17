/********************************************
*	AUTHORS:	Katelyn Ho
*	LAST MODIFIED:	7/16/2026
********************************************/

/********************************************
*	<Unit Deliverable 2 - Informational Program about Giraffes>
*********************************************
*	PROGRAM DESCRIPTION:
*	The Giraffe Research Program is an application designed to educate users on the giraffe species and populations.
 *	It contains an assortment of facts and statistics, as well as functionality to make relevant calculations and averages.
*********************************************
*	ALGORITHM:
* variables are declared and initialized;
 * print(Welcome);
 * update userInput;
 * while (userInput = Y) {program runs and userInput is updated};
 * print(Farewell);
 * static methods are declared and defined;
*********************************************
*	STATIC METHODS:
* + endangeredStatus()
 * + anatomicalFacts()
 * + funFacts()
 * + scientificNames()
 * + calculateGrowth()
 * + calculateDecline()
 * + diet()
*********************************************/


import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    // DIET (percent)
    boolean herbivore = true;
    //String consumes = "herbs, climbers, vines, flowers, fruits, and grass";
    int feedingTime = 75;
    //HABITAT
    String continent = "Africa";
    String[] consumes = {"herbs", "climbers", "vines", "flowers", "fruits", "grass"};
    // TOTAL NUMBERS
    int totalPopulation = 140000;
    int speciesAmount = 4;
    int africanCountriesExtinctIn = 7;
    //POPULATIONS
    int northernPopulation = 7037;
    int reticulatedPopulation = 20901;
    int southernPopulation = 68837;
    int masaiPopulation = 43926;
    //PRIOR POPULATION
    int popIn1980s = 155000;
    int popIn2016 = 100000;
    int popIn2026 = totalPopulation;


    //PROGRAM START


    System.out.println("Welcome! Would you like to learn more about giraffes? (Y/N)");
    Scanner scanner= new Scanner(System.in);
    String response = scanner.nextLine();
      while (response.equals("Y")){
        System.out.println("Please type in a number to learn more about the following topics:\n" +
                "1. Endangered Status\n2. Anatomical Facts\n3. Fun Facts\n4. Scientific Names\n" +
                "5. Projected Population Growth\n6. Projected Population Decline\n7. Diet");
        response = scanner.nextLine();
        switch (response){
          case "1":
            endangeredStatus();
            break;
          case "2":
            anatomicalFacts();
            break;
          case "3":
            funFacts();
            break;
          case "4":
            scientificNames();
            break;
          case "5":
            System.out.println("How many years ahead would you like to calculate for?");
            response = scanner.nextLine();
            int years = Integer.parseInt(response);
            calculateGrowth(popIn2026, years);
            break;
          case "6":
            calculateDecline(popIn1980s, popIn2026);
            break;
          case "7":
            diet(consumes);
            break;
          default:
            System.out.println("Please enter a valid number 1-6.");
            break;
        }
        System.out.println("" + "\nWould you like to continue? (Y/N)");
        response = scanner.nextLine();
      }
    System.out.println("See you next time!");

  }

  /** Description: Prints the endangered status of various giraffe types.
   * Pre-condition: None
   * Post-condition: The endangered status of 4 diferent giraffe species are printed and the program continues if the user decides to.
   **/
  public static void endangeredStatus() {
    //STATUS
    String northernStatus = "Critically Endangered";
    String reticulatedStatus = "Endangered";
    String southernStatus = "Vulnerable";
    String masaiStatus = "Endangered";

    System.out.printf("The endangered statuses of giraffes are as follows:%n" +
            "Northern Giraffe status: %s%n" +
            "Southern Giraffe status: %s%n" +
            "Reticulated Giraffe status: %s%n" +
            "Masai Giraffe status: %s%n", northernStatus, southernStatus, reticulatedStatus, masaiStatus);
  }

  /** Description: Prints anatomical facts about giraffes.
   * Pre-condition: None
   * Post-condition: 4 different anatomical facts about giraffes are printed and the program continues if the user decides to.
   **/
  public static void anatomicalFacts() {
    // ANATOMICAL FACTS (meters)
    double largestPossibleNeckLength = 1.8;
    double largestPossibleLegLength = 1.8;
    double largestPossibleFemaleHeight = 4.2672;
    double largestPossibleMaleHeight = 5.4864;
    double heartSize = 0.6096;

    System.out.printf("Here are some anatomical facts!%n" +
            "Largest possible neck length: %fm%n" +
            "Largest possible leg length: %fm%n" +
            "Largest possible male height: %fm%n" +
            "Largest possible female height: %fm%n" +
            "Heart size: %fm%n", largestPossibleNeckLength, largestPossibleLegLength, largestPossibleMaleHeight, largestPossibleFemaleHeight, heartSize);
  }

   /** Description: Prints fun facts about giraffes
   * Pre-condition: None
   * Post-condition: 4 interesting facts about giraffes are printed and the program continues if the user decides to.
   **/
  public static void funFacts(){
    boolean matriarchal = true;
    int avgLifeSpan = 13;
    double recordSpeed = 34.7;
    String eyeballSize = "golf balls";

    System.out.println("Did you know that it is " + matriarchal + " that giraffes are matriarchal?");
    System.out.println("Their average life span is " + avgLifeSpan + " years!");
    System.out.println("The fastest recorded speed of giraffes is " + recordSpeed + " miles per hour. Pretty fast, right?");
    System.out.println("You will never believe this, but giraffes have eyeballs the size of " + eyeballSize + "!");
  }


  /** Description: Prints the scientific names of different species of giraffes
   * Pre-condition: None
   * Post-condition: Scientific names of 4 different giraffe species are printed and the program continues if the user decides to.
   **/
  public static void scientificNames(){
    String northernScientificName = "Giraffa camelopardalis";
    String southernScientificName = "Giraffa giraffa";
    String masaiScientificName = "Giraffa tippelskirchi";
    String reticulatediScientificName = "Giraffa reticulata";

    System.out.println("Here are the scientific names of these giraffes!");
    System.out.printf("Northern giraffes: %s%nSouthern giraffes: %s%nMasai giraffes: %s%nReticulated giraffes: %s",
            northernScientificName, southernScientificName, masaiScientificName,reticulatediScientificName);
  }


  /** Description: Calculates and prints projected population growth of giraffes
   * Pre-condition: User input of desired years must be a positive integer
   * Post-condition: The projected population growth using the user input of desired years is printed and the program continues if the user decides to.
   **/
  //It won't grow 2100 for EVERY species, but it's a general estimate
  public static void calculateGrowth(int currentPop, int years){
    int projectedPop = currentPop + (2100 * years);
    System.out.println("In " + years + " years, the projected population grows to: " + projectedPop);
  }


  /** Description: Calculates and prints population decline of giraffes
   * Pre-condition: None
   * Post-condition: The calculated population decline is printed and the program continues if the user decides to.
   **/
  public static void calculateDecline(int pastPop, int currentPop){
    int loss = pastPop - currentPop;
    double percentLoss = ((double) loss / pastPop) * 100; System.out.println("\n--- Population Decline ---");
    System.out.println("Population drop since 1980s: " + loss + " giraffes.");
    System.out.printf("Percentage Decline: %.2f%% decrease%n", percentLoss);
  }


  /** Description: Prints dietary facts about giraffes.
   * Pre-condition: None
   * Post-condition: Each element in an array containing the things giraffes eat are printed individually and the program continues if the user decides to.
   **/
  public static void diet(String[] consumes){
    System.out.println("The diet of a giraffe typically consists of: ");
    for (int i = 0; i < consumes.length; i++){
      if(i == consumes.length - 1){
        System.out.printf("-----------%n|%-10s|%n-----------", consumes[i]);
      }
      else{
        System.out.printf("-----------%n|%-10s|%n", consumes[i]);
      }
    }
  }
}

