import java.util.*;
import java.security.SecureRandom;
public class VoteApplication{
	public static Scanner scanner = new Scanner(System.in);
	public static ArrayList<String> votersName = new ArrayList<String>();
	public static ArrayList<Integer> votersAge = new ArrayList<Integer>();
	public static ArrayList<String> nationality = new ArrayList<String>();
	public static ArrayList<Integer> voterCardNumber = new ArrayList<Integer>();
	public static ArrayList<String> partyName = new ArrayList<String>();
	public static ArrayList<String> candidatesName = new ArrayList<String>();
	public static SecureRandom random = new SecureRandom();

	public static void main (String [] args){
		while(true){
			System.out.println(display());
			System.out.println("Choose From The Above Options");
			int userInput = getNumberInput();
			switch(userInput){
			case 1 : registerCandidate();
			break;
			case 2 : registerVoters();
			break;
			case 0 : break;
			default : System.out.println("Invalid Input");
				}
			}

		}
	
	public static boolean isAlpha(String input){
		boolean result = false;
		for(int count = 0; count < input.length();count++){
			char value = input.charAt(count);
			if(Character.isDigit(value)){ result = true;}	
				}
			return result;
			}
	public static boolean isDigit(String input){
		boolean result = false;
		for(int count = 0; count < input.length();count++){
			char value = input.charAt(count);
			if(Character.isLetter(value)){ result = true;}	
				}
			return result;
			}

	public static String getStringInput(){
		String input = scanner.nextLine();
		 boolean checkIfAlpha = isAlpha(input);
		while(true){
			if(input.isBlank() ||checkIfAlpha){
			System.out.println("Invalid Input Must Be a a String");
			input = scanner.nextLine();
			checkIfAlpha = isAlpha(input);
				}
			else break;
			}
		return input.toLowerCase();
			}

	public static int getNumberInput(){
		String input = scanner.nextLine();
		 boolean checkIfDigit = isDigit(input);
		while(true){
			if(input.isBlank() ||checkIfDigit){
			System.out.println("Invalid Input Must Be a Positive Interger");
			input = scanner.nextLine();
			checkIfDigit = isDigit(input);
				}
			else break;
			}
		int userInput = Integer.parseInt(input);
		return userInput;
			}

	public static String addVotersName(ArrayList<String> list){
		System.out.println("Enter Your UserName");
		String userName = getStringInput();
		 list.add(userName);
		return "Added Succesfuly";
			}
	public static String addCandidatesName(ArrayList<String> list){
		System.out.println("Enter Your FullName");
		String userName = getStringInput();
		 list.add(userName);
		return "Added Succesfuly";
			}

	public static String checkage(int expected){
		System.out.println("Enter Your age");
		int age = getNumberInput();
		String result = "null";
		if(age >= expected){
			votersAge.add(age);
			result = "Your Are Elligible To Vote";
			}
		else result = "Your Are not Elligible To Vote";
		return result;

		}
	public static String validateNationality(ArrayList<String> list){
		System.out.println("Enter Your Nationality");
		String nationality = getStringInput();
		String result = "Ab";
		if(nationality.equalsIgnoreCase("nigerian")){
			list.add(nationality);
			result = "You Can Vote";
			}
		else result = "Inelligible To Vote";
		return result;
			}

	public static int generatRandomNumber(){
		int voterCardNo =  random .nextInt(9000,40000);
		return voterCardNo;
		}
	public static int validateAddVoterNo(){
		int cardNo = generatRandomNumber();
		if(voterCardNumber.contains(cardNo)){
			cardNo = generatRandomNumber();
			}
		else voterCardNumber.add(cardNo);
		return cardNo;
			}
	public static String getuserPartyCandidates(ArrayList<String> list){
		System.out.println("Enter Your Party Name");
		String partyName = getStringInput();
		String result = "null";
		if(list.contains(partyName))result = "Party Has Chosen a Candidate";
		else{
			list.add(partyName);
			result =  "Added Succesfuly";}
		return result;
			}

	public static boolean validatecandidateSvc(){
		System.out.println("Enter Your Svc Number");
		int svc = getNumberInput();
		boolean result = false;
		if(svc >= 9000 && svc <= 40000) result = true;
		return result;
		}
	public static void registerVoters(){
		String checKfeedbackAge = checkage(18);
		if(checKfeedbackAge.equalsIgnoreCase("Your Are Elligible To Vote")){
				String chekFeedbackNationality = validateNationality(nationality);
				if(chekFeedbackNationality .equalsIgnoreCase("You Can Vote")){
					addVotersName(votersName);
					int svc = validateAddVoterNo();
					System.out.println("Your Svc Is " +svc );
					}else System.out.println("Inelligible To Vote");
			}else System.out.println("Inelligible To Vote");

			}
	public static void registerCandidate(){
			String checKfeedbackAge =checkage(45);
			if(checKfeedbackAge.equalsIgnoreCase("Your Are Elligible To Vote")){
				boolean checkSvc = validatecandidateSvc();
					if(checkSvc){
					String chekFeedbackNationality = validateNationality(nationality);
						if(chekFeedbackNationality .equalsIgnoreCase("You Can Vote")){
							String partyNameFeedback = getuserPartyCandidates(partyName);
								if(partyNameFeedback.equals("Added Succesfuly")){
									addCandidatesName(candidatesName);
										}
								}else System.out.println("You Can not apply");
					
							}else System.out.println("Inelligible To Apply");
			}else System.out.println("Inelligible Apply for post");

			}
	public static String display(){
		String display = "Welcome to Inec Portal.Wherby Fairness Is The Goal\n1.>>>>> To Register Has A Candidate\n2.>>>>> To Register Has A Voter(Get Pvc)\n3.>>>>> Cast Your Vote\n4.>>>>> Check Live Vote\n5.>>>>> Dislpay Winner";
		return display;
		}
		
	

	}