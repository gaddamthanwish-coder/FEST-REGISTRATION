package PSTJPROJECT;


	import java.util.Scanner;

	public class FestRegistration {

	    public static void main(String[] args){
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of participants: ");
	        int n = sc.nextInt();
	        String[] names = new String[n];
	        int[] ids = new int[n];
	        double[] fees = new double[n];

	        double feePerPerson = 500;
	        double totalFee = 0;
	        int startingID = 1001;

	      
	        for (int i = 0; i < n ; i++){
	            System.out.println("Enter name of participant " + (i + 1) + ": ");
	            names[i ] = sc.nextLine();
	            sc.nextLine();
	            ids[i] = startingID + i; 
	            fees[i] = feePerPerson;
	            totalFee += feePerPerson;
	        }

	       
	        if (n >= 5) {
	            totalFee = totalFee * 0.9; 
	        }

	       
	        System.out.println("Participant List ");
	        for (int i = 0; i < n; i++) {
	            System.out.println("Name: " + names[i] + ", ID: " + ids[i] + ", Fee: ₹" + fees[i]);
	        }

	        System.out.println("Total Fee to Pay: ₹" + totalFee);
	    }
	}

