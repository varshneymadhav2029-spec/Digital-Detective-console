
import java.util.Scanner;

public class mystery_problem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("-------------------");
        System.out.println(" Digital Detective");
        System.out.println("-------------------");
        System.out.println("1.Start Investigation");
        System.out.println("2.How to Play");
        System.out.println("3.Exit");
        System.out.print("Enter your choice:");

        int option1 = sc.nextInt();

        switch(option1) {

            case 1:

                System.out.println("1.The Missing Diamond");
                System.out.println("2.The Library Mystery");
                System.out.println("3.The Forgotten Letter");
                System.out.println("Enter a choice:");

                int opt1_1 = sc.nextInt();

                boolean var = true;

                switch(opt1_1) {

                    // CASE 001
                    case 1:

                        System.out.println("========================================");
                        System.out.println("            CASE 001");
                        System.out.println("       THE MISSING DIAMOND");
                        System.out.println("========================================");

                        System.out.println("DIFFICULTY: EASY");
                        System.out.println("CASE DESCRIPTION:");
                        System.out.println("A valuable diamond has disappeared from a mansion.");
                        System.out.println("Three people were present in the mansion when it disappeared.");
                        System.out.println("Your task is to investigate the suspects and identify the culprit.");
                        System.out.println("Can You Solve The Mystery?");

                        while(var) {

                            System.out.println("\n1. Read Full Case Story");
                            System.out.println("2. View Suspects");
                            System.out.println("3. Start Investigation");
                            System.out.println("4. Answer the Mystery");
                            
                            System.out.println("Enter choice:");
                            int opt1_1_1 = sc.nextInt();

                            switch(opt1_1_1) {

                                case 1:

                                    System.out.println("========================================");
                                    System.out.println("       CASE 001: THE MISSING DIAMOND");
                                    System.out.println("========================================");

                                    System.out.println("Blackwood Mansion was one of the oldest and wealthiest properties in the city.");
                                    System.out.println("It was famous for its antique collections and expensive jewellery.");
                                    System.out.println("Among its most valuable possessions was the Royal Blue Diamond,");
                                    System.out.println("a rare gemstone that had belonged to the Blackwood family for generations.");
                                    System.out.println("The diamond was usually kept inside a locked glass cabinet");
                                    System.out.println("in the mansion's private study.");
                                    System.out.println("On Monday evening, Mr. Blackwood decided to display the diamond");
                                    System.out.println("to a special guest who was expected to visit the following morning.");
                                    System.out.println("At approximately 6:00 PM, he checked the diamond and placed it");
                                    System.out.println("inside the glass cabinet before locking it.");
                                    System.out.println("He then left the study.");
                                    System.out.println("At around 7:00 PM, Mr. Blackwood returned to the study");
                                    System.out.println("to check the arrangement.");
                                    System.out.println("To his surprise, the Royal Blue Diamond was missing.");
                                    System.out.println("The glass cabinet was still locked.");
                                    System.out.println("Its surface appeared undamaged, and there were no obvious");
                                    System.out.println("signs of forced entry.");
                                    System.out.println("Mr. Blackwood immediately informed the authorities");
                                    System.out.println("and requested a detailed investigation.");
                                    System.out.println("The initial examination revealed that the diamond");
                                    System.out.println("had disappeared under mysterious circumstances.");
                                    System.out.println("Several questions remained unanswered:");
                                    System.out.println("How did the diamond disappear from a locked cabinet?");
                                    System.out.println("Was someone familiar with the cabinet's security?");
                                    System.out.println("Was the disappearance planned in advance?");
                                    System.out.println("Your task is to investigate the incident,");
                                    System.out.println("examine the available evidence,");
                                    System.out.println("compare the statements and uncover the truth.");
                                    System.out.println("========================================");
                                    System.out.println("       CAN YOU SOLVE THE MYSTERY?");
                                    System.out.println("========================================");

                                    break;

                                case 2:

                                    System.out.println("========================================");
                                    System.out.println("             CASE 001");
                                    System.out.println("          SUSPECT DETAILS");
                                    System.out.println("========================================");

                                    System.out.println("SUSPECT 1: ALEX");
                                    System.out.println("ROLE: MANSION MANAGER");
                                    System.out.println("STATEMENT:");
                                    System.out.println("I was checking the household records in my office.");
                                    System.out.println("I did not enter the private study during that time.");
                                    System.out.println("I only learned about the missing diamond when Mr. Blackwood informed me.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("SUSPECT 2: ROBERT");
                                    System.out.println("ROLE: SECURITY GUARD");
                                    System.out.println("STATEMENT:");
                                    System.out.println("I was monitoring the main entrance and checking the security cameras.");
                                    System.out.println("I did not notice anyone carrying anything suspicious.");
                                    System.out.println("I was not aware that the diamond had disappeared until I was informed.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("SUSPECT 3: SARAH");
                                    System.out.println("ROLE: HOUSEKEEPER");
                                    System.out.println("STATEMENT:");
                                    System.out.println("I was cleaning the dining area and arranging things for the next morning.");
                                    System.out.println("I had finished cleaning the study earlier that evening.");
                                    System.out.println("I did not touch the glass cabinet or the diamond.");

                                    System.out.println("========================================");
                                    System.out.println("       END OF SUSPECT DETAILS");
                                    System.out.println("========================================");

                                    break;

                                case 3:

                                    System.out.println("========================================");
                                    System.out.println("       PHYSICAL EVIDENCE");
                                    System.out.println("========================================");

                                    System.out.println("EVIDENCE 1: THE SECURITY REGISTER");
                                    System.out.println("An unusual entry was found in the security register.");
                                    System.out.println("The entry indicates that the study room was accessed");
                                    System.out.println("at a time when no official visit was recorded.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("EVIDENCE 2: THE CLEANING RECORD");
                                    System.out.println("The cleaning record shows that the private study");
                                    System.out.println("was cleaned earlier than its usual schedule.");
                                    System.out.println("However, the record does not mention who requested");
                                    System.out.println("the change.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("EVIDENCE 3: THE CABINET RECORD");
                                    System.out.println("The mansion's inventory record confirms that the");
                                    System.out.println("diamond was present at 6:00 PM.");
                                    System.out.println("However, the next inspection at 7:00 PM confirmed");
                                    System.out.println("that the diamond was missing.");

                                    System.out.println("========================================");
                                    System.out.println("       END OF EVIDENCE");
                                    System.out.println("========================================");

                                    break;

                                case 4:

                                    System.out.println("Who is the Culprit?");
                                    String ansM1 = sc.next();

                                    String correctAnswer = "Alex";

                                    if(ansM1.equalsIgnoreCase(correctAnswer)) {

                                        System.out.println("Congratulations! You have Solved The Mystery");
                                        var = false;

                                    } else {

                                        System.out.println("Incorrect Answer");
                                        System.out.println("Try Again!");
                                    }

                                    break;

                                default:

                                    System.out.println("Invalid Choice");
                            }
                        }

                        break;


                    // CASE 002
                    case 2:

                        System.out.println("========================================");
                        System.out.println("             CASE 002");
                        System.out.println("        THE LIBRARY MYSTERY");
                        System.out.println("========================================");

                        System.out.println("DIFFICULTY: MEDIUM");
                        System.out.println("A rare historical manuscript named The Lost Kingdom");
                        System.out.println("has mysteriously disappeared from Greenwood Public Library.");
                        System.out.println("The manuscript was last seen inside a locked glass cabinet at 5:00 PM.");
                        System.out.println("However, when the library manager checked the cabinet at 6:00 PM,");
                        System.out.println("the manuscript was missing.");
                        System.out.println("Interestingly, the cabinet lock was undamaged,");
                        System.out.println("and there were no signs of forced entry.");
                        System.out.println("Your task is to investigate the suspects and discover the culprit.");

                        var = true;

                        while(var) {

                            System.out.println("\n1. Read Full Case Story");
                            System.out.println("2. View Suspects");
                            System.out.println("3. Start Investigation");
                            System.out.println("4. Answer the Mystery");
                            System.out.println("5. Return to Case Selection");

                            System.out.println("Enter choice:");
                            int opt1_1_2 = sc.nextInt();

                            switch(opt1_1_2) {

                                case 1:

                                    System.out.println("========================================");
                                    System.out.println("       CASE 002: THE LIBRARY MYSTERY");
                                    System.out.println("========================================");

                                    System.out.println("Greenwood Public Library was one of the oldest");
                                    System.out.println("and most respected libraries in the city.");
                                    System.out.println("It contained thousands of rare books, historical");
                                    System.out.println("documents and valuable manuscripts.");
                                    System.out.println("Among its most treasured collections was a rare");
                                    System.out.println("historical manuscript named 'The Lost Kingdom'.");
                                    System.out.println("The manuscript contained valuable historical");
                                    System.out.println("information about an ancient civilization.");
                                    System.out.println("It was considered irreplaceable because only");
                                    System.out.println("a few original copies existed in the world.");
                                    System.out.println("For security reasons, the manuscript was kept");
                                    System.out.println("inside a locked glass cabinet in the special");
                                    System.out.println("collection room of the library.");
                                    System.out.println("On Wednesday evening, the library manager");
                                    System.out.println("personally checked the manuscript at 5:00 PM.");
                                    System.out.println("It was safely present inside the glass cabinet.");
                                    System.out.println("After completing his inspection, the manager");
                                    System.out.println("left the collection room.");
                                    System.out.println("At approximately 6:00 PM, the manager returned");
                                    System.out.println("to check the collection once again.");
                                    System.out.println("To his shock, the manuscript had disappeared.");
                                    System.out.println("The glass cabinet was still locked.");
                                    System.out.println("There were no visible signs of damage.");
                                    System.out.println("The room also appeared completely undisturbed.");
                                    System.out.println("The library manager immediately stopped access");
                                    System.out.println("to the special collection room and informed");
                                    System.out.println("the authorities about the incident.");
                                    System.out.println("During the initial investigation, it was");
                                    System.out.println("discovered that several people had access");
                                    System.out.println("to the collection room that evening.");
                                    System.out.println("However, nobody accepted responsibility");
                                    System.out.println("for the disappearance of the manuscript.");
                                    System.out.println("The security records, library registers");
                                    System.out.println("and other available documents were collected");
                                    System.out.println("for further examination.");
                                    System.out.println("Several questions remained unanswered:");
                                    System.out.println("How did the manuscript disappear from");
                                    System.out.println("a locked glass cabinet?");
                                    System.out.println("Was someone familiar with the library's");
                                    System.out.println("security arrangements?");
                                    System.out.println("Did someone enter the collection room");
                                    System.out.println("without leaving any obvious signs?");
                                    System.out.println("Was the disappearance planned in advance?");
                                    System.out.println("You have been assigned to investigate");
                                    System.out.println("the mysterious disappearance of the manuscript.");
                                    System.out.println("Your task is to examine the available evidence,");
                                    System.out.println("investigate the individuals involved,");
                                    System.out.println("compare their statements and identify");
                                    System.out.println("the person responsible for the incident.");
                                    System.out.println("========================================");
                                    System.out.println("       CAN YOU SOLVE THE MYSTERY?");
                                    System.out.println("========================================");

                                    break;

                                case 2:

                                    System.out.println("========================================");
                                    System.out.println("             CASE 002");
                                    System.out.println("          SUSPECT DETAILS");
                                    System.out.println("========================================");

                                    System.out.println("SUSPECT 1: DANIEL");
                                    System.out.println("ROLE: LIBRARIAN");
                                    System.out.println("STATEMENT:");
                                    System.out.println("I was arranging newly returned books in the");
                                    System.out.println("main library section.");
                                    System.out.println("I did not enter the special collection room");
                                    System.out.println("after the manuscript was checked at 5:00 PM.");
                                    System.out.println("I had no reason to touch the manuscript.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("SUSPECT 2: OLIVER");
                                    System.out.println("ROLE: SECURITY GUARD");
                                    System.out.println("STATEMENT:");
                                    System.out.println("I was monitoring the library entrance and");
                                    System.out.println("checking the security cameras.");
                                    System.out.println("I did not notice anyone carrying a manuscript");
                                    System.out.println("or behaving suspiciously.");
                                    System.out.println("I was informed about the disappearance at 6:00 PM.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("SUSPECT 3: SOPHIA");
                                    System.out.println("ROLE: RESEARCH SCHOLAR");
                                    System.out.println("STATEMENT:");
                                    System.out.println("I was studying historical documents in the");
                                    System.out.println("reading section.");
                                    System.out.println("I had requested permission to examine");
                                    System.out.println("The Lost Kingdom manuscript earlier.");
                                    System.out.println("However, I claim that I never touched it.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("SUSPECT 4: ETHAN");
                                    System.out.println("ROLE: LIBRARY ASSISTANT");
                                    System.out.println("STATEMENT:");
                                    System.out.println("I was helping arrange books and maintain");
                                    System.out.println("the special collection room.");
                                    System.out.println("I had access to the collection room as part");
                                    System.out.println("of my daily responsibilities.");
                                    System.out.println("I did not remove or move the manuscript.");

                                    System.out.println("========================================");
                                    System.out.println("       END OF SUSPECT DETAILS");
                                    System.out.println("========================================");

                                    break;

                                case 3:

                                    System.out.println("========================================");
                                    System.out.println("          PHYSICAL EVIDENCE");
                                    System.out.println("========================================");

                                    System.out.println("EVIDENCE 1: THE VISITOR REGISTER");
                                    System.out.println("The library visitor register shows that");
                                    System.out.println("Sophia entered the special collection area");
                                    System.out.println("at 5:20 PM, although she had earlier stated");
                                    System.out.println("that she remained in the reading section.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("EVIDENCE 2: THE SECURITY LOG");
                                    System.out.println("The security records show that the collection");
                                    System.out.println("room was accessed at 5:35 PM using an");
                                    System.out.println("authorised staff access card.");
                                    System.out.println("However, the record does not initially");
                                    System.out.println("identify who used the card.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("EVIDENCE 3: THE MANUSCRIPT RECORD");
                                    System.out.println("The library inventory confirms that the");
                                    System.out.println("manuscript was present at 5:00 PM.");
                                    System.out.println("A later inspection at 6:00 PM confirmed");
                                    System.out.println("that the manuscript was missing.");
                                    System.out.println("No damage was found on the glass cabinet.");

                                    System.out.println("========================================");
                                    System.out.println("          END OF EVIDENCE");
                                    System.out.println("========================================");

                                    break;

                                case 4:

                                    System.out.println("Who is the Culprit?");
                                    String ansM2 = sc.next();

                                    String correctAnswer = "Ethan";

                                    if(ansM2.equalsIgnoreCase(correctAnswer)) {

                                        System.out.println("Congratulations! You have Solved The Mystery");
                                        var = false;

                                    } else {

                                        System.out.println("Incorrect Answer");
                                        System.out.println("Try Again!");
                                    }

                                    break;


                                default:

                                    System.out.println("Invalid Choice");
                            }
                        }

                        break;


                    // CASE 003
                    case 3:

                        System.out.println("========================================");
                        System.out.println("             CASE 003");
                        System.out.println("        THE FORGOTTEN LETTER");
                        System.out.println("========================================");

                        System.out.println("DIFFICULTY: MEDIUM");
                        System.out.println("An important handwritten letter containing confidential family information");
                        System.out.println("has mysteriously disappeared from the study room of an old mansion.");
                        System.out.println("The letter was placed inside a wooden drawer at 4:00 PM");
                        System.out.println("by the mansion owner.");
                        System.out.println("However, when he returned at 7:00 PM, the drawer was open,");
                        System.out.println("and the letter was missing.");
                        System.out.println("Interestingly, the room was locked,");
                        System.out.println("and no signs of forced entry were found.");
                        System.out.println("Your task is to investigate and identify the culprit.");

                        var = true;

                        while(var) {

                            System.out.println("\n1. Read Full Case Story");
                            System.out.println("2. View Suspects");
                            System.out.println("3. Start Investigation");
                            System.out.println("4. Answer the Mystery");
                            System.out.println("5. Return to Case Selection");

                            System.out.println("Enter choice:");
                            int opt1_1_3 = sc.nextInt();

                            switch(opt1_1_3) {

                                case 1:

                                    System.out.println("========================================");
                                    System.out.println("      CASE 003: THE FORGOTTEN LETTER");
                                    System.out.println("========================================");

                                    System.out.println("Blackwood Mansion was an old family property");
                                    System.out.println("known for its historical documents and antiques.");
                                    System.out.println("Among its most important possessions was a");
                                    System.out.println("handwritten letter written by the founder");
                                    System.out.println("of the Blackwood family many years ago.");
                                    System.out.println("The letter contained important family history");
                                    System.out.println("and information about an inheritance agreement.");
                                    System.out.println("The mansion owner, Mr. William, considered");
                                    System.out.println("the letter extremely valuable.");
                                    System.out.println("On Friday afternoon, at approximately 4:00 PM,");
                                    System.out.println("Mr. William placed the letter inside a wooden");
                                    System.out.println("drawer in his private study room.");
                                    System.out.println("He locked the drawer and left the room.");
                                    System.out.println("At around 7:00 PM, Mr. William returned");
                                    System.out.println("to collect the letter.");
                                    System.out.println("However, he discovered that the drawer");
                                    System.out.println("was open and the letter was missing.");
                                    System.out.println("Surprisingly, the study room door was locked");
                                    System.out.println("and there were no signs of forced entry.");
                                    System.out.println("Mr. William immediately informed the");
                                    System.out.println("authorities about the disappearance.");
                                    System.out.println("During the initial investigation, it was");
                                    System.out.println("discovered that four people had been present");
                                    System.out.println("inside the mansion that evening.");
                                    System.out.println("Everyone denied having any involvement");
                                    System.out.println("in the disappearance of the letter.");
                                    System.out.println("The authorities collected household records,");
                                    System.out.println("room access details and other documents.");
                                    System.out.println("Several questions remained unanswered:");
                                    System.out.println("How did the letter disappear from a locked drawer?");
                                    System.out.println("Who had access to the private study?");
                                    System.out.println("Why was the study room found locked?");
                                    System.out.println("Was the disappearance planned in advance?");
                                    System.out.println("Your task is to investigate the incident,");
                                    System.out.println("examine the available evidence, compare");
                                    System.out.println("the statements and uncover the truth.");
                                    System.out.println("========================================");
                                    System.out.println("       CAN YOU SOLVE THE MYSTERY?");
                                    System.out.println("========================================");

                                    break;

                                case 2:

                                    System.out.println("========================================");
                                    System.out.println("             CASE 003");
                                    System.out.println("          SUSPECT DETAILS");
                                    System.out.println("========================================");

                                    System.out.println("SUSPECT 1: CLARA");
                                    System.out.println("ROLE: HOUSEKEEPER");
                                    System.out.println("STATEMENT:");
                                    System.out.println("I was arranging the dining room for dinner.");
                                    System.out.println("I entered the study earlier in the afternoon");
                                    System.out.println("to clean the furniture.");
                                    System.out.println("I did not touch the wooden drawer or the letter.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("SUSPECT 2: HENRY");
                                    System.out.println("ROLE: PERSONAL ASSISTANT");
                                    System.out.println("STATEMENT:");
                                    System.out.println("I was organising Mr. William's official documents.");
                                    System.out.println("I visited the study room to collect some files.");
                                    System.out.println("I did not notice anything unusual in the room.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("SUSPECT 3: EMILY");
                                    System.out.println("ROLE: FAMILY GUEST");
                                    System.out.println("STATEMENT:");
                                    System.out.println("I was sitting in the guest room");
                                    System.out.println("and reading a book.");
                                    System.out.println("I had no reason to enter the private study.");
                                    System.out.println("I only heard about the missing letter later.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("SUSPECT 4: WILLIAM");
                                    System.out.println("ROLE: MANSION OWNER");
                                    System.out.println("STATEMENT:");
                                    System.out.println("I placed the letter inside the drawer at 4:00 PM.");
                                    System.out.println("I locked the drawer before leaving the study.");
                                    System.out.println("When I returned at 7:00 PM, the letter was missing.");

                                    System.out.println("========================================");
                                    System.out.println("       END OF SUSPECT DETAILS");
                                    System.out.println("========================================");

                                    break;

                                case 3:

                                    System.out.println("========================================");
                                    System.out.println("          PHYSICAL EVIDENCE");
                                    System.out.println("========================================");

                                    System.out.println("EVIDENCE 1: THE ROOM ACCESS REGISTER");
                                    System.out.println("The household access register shows that");
                                    System.out.println("Henry entered the private study at 5:15 PM.");
                                    System.out.println("However, Henry claimed that he had collected");
                                    System.out.println("all the required files earlier in the afternoon.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("EVIDENCE 2: THE DUST MARK");
                                    System.out.println("During the examination of the wooden drawer,");
                                    System.out.println("investigators discovered a fresh fingerprint");
                                    System.out.println("smudge on the drawer handle.");
                                    System.out.println("The examination linked the mark to Henry.");

                                    System.out.println("----------------------------------------");

                                    System.out.println("EVIDENCE 3: THE DOCUMENT REGISTER");
                                    System.out.println("The document register showed that Henry had");
                                    System.out.println("requested information about the old inheritance");
                                    System.out.println("agreement two days before the incident.");
                                    System.out.println("This request was not mentioned in his statement.");

                                    System.out.println("========================================");
                                    System.out.println("          END OF EVIDENCE");
                                    System.out.println("========================================");

                                    break;

                                case 4:

                                    System.out.println("Who is the Culprit?");
                                    String ansM3 = sc.next();

                                    String correctAnswer = "Henry";

                                    if(ansM3.equalsIgnoreCase(correctAnswer)) {

                                        System.out.println("Congratulations! You have Solved The Mystery");
                                        var = false;

                                    } else {

                                        System.out.println("Incorrect Answer");
                                        System.out.println("Try Again!");
                                    }

                                    break;

                                default:

                                    System.out.println("Invalid Choice");
                            }
                        }

                        break;

                    default:

                        System.out.println("Invalid Case Choice");
                }

                break;

            case 2:

                System.out.println("HOW TO PLAY");
                System.out.println("Select a mystery case.");
                System.out.println("Read the story.");
                System.out.println("View suspects and evidence.");
                System.out.println("Identify the culprit.");

                break;

            case 3:

                System.out.println("Thank you for playing Digital Detective!");
                break;

            default:

                System.out.println("Invalid Choice");
        }
    }
}
