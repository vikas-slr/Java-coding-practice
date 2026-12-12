package basics.conditionals;

/*An airline calculates excess baggage fees using three interacting factors: passenger class, weight, and whether it's a connecting flight. 
  You must design (and predict the output of) an if-else if chain with these rules:

Rules:

	1.	Free allowance:
	•	Economy → 20 kg free
	•	Business → 30 kg free
	•	First Class → 40 kg free
	2.	Excess fee (per kg over allowance):
	•	Economy → ₹500/kg
	•	Business → ₹400/kg
	•	First Class → ₹300/kg
	3.	Special override: If the passenger is a Frequent Flyer (regardless of class), they get an extra 10 kg added to their free allowance — 
        but this only applies if their total weight is under 60 kg. 
        If total weight is 60 kg or above, the frequent flyer bonus does not apply, no matter what.
	4.	Connecting flight rule: If it's a connecting flight AND excess fee (after all above rules) is more than ₹5000, apply a flat 15% discount on 
        the excess fee only — not on the whole calculation.
	5.	Hard cap: No matter what class or discounts apply, the excess fee can never exceed ₹20,000. If your calculation goes above that, cap it at ₹20,000.

Your task:
Given: Class = Business, Weight = 65 kg, Frequent Flyer = Yes, Connecting Flight = Yes

Work out the final fee step-by-step before writing any code. Then write the Java program.*/

import java.util.Scanner;

public class AirlineBaggageFeeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Select Class of traveleing by the Passenger from the given option. ");
        System.out.println("- 1 for First ClassClass");
        System.out.println("- 2 for Business Class");
        System.out.println("- 3 for Economy Class");
        int t_class = input.nextInt();
        System.out.println();

        System.out.println("Enter the weight of lugguge in kg : ");
        double weight = input.nextDouble();
        System.out.println();

        System.out.println("Is it Connecting flight or Not. Y/N : ");
        char connecting_Flight = input.next().trim().charAt(0);
        System.out.println();

        System.out.println("Is the passenger is a Frequent Flyer. Y/N : ");
        char frequent_traveller = input.next().trim().charAt(0);
        System.out.println();

        double excess_baggege_fee = 0;

        if (t_class == 1) {
            if (frequent_traveller == 'Y' || frequent_traveller == 'y') {
                if (weight <= 60) {
                    excess_baggege_fee = (weight - (40 + 10)) * 300;
                }

                else {
                    excess_baggege_fee = (weight - 40) * 300;
                }

            }

            else if (frequent_traveller == 'N' || frequent_traveller == 'n') {
                excess_baggege_fee = (weight - 40) * 300;
            }

            else {
                System.out.println("Invailed Input!");
            }

        }

        else if (t_class == 2) {

            if (frequent_traveller == 'Y' || frequent_traveller == 'y') {
                if (weight <= 60) {
                    excess_baggege_fee = (weight - (30 + 10)) * 400;
                } else {
                    excess_baggege_fee = (weight - 30) * 400;
                }

            }

            else if (frequent_traveller == 'N' || frequent_traveller == 'n') {
                excess_baggege_fee = (weight - 30) * 400;
            }

            else {
                System.out.println("Invailed Input!");
            }

            
        }

        else if (t_class == 3) {

            if (frequent_traveller == 'Y' || frequent_traveller == 'y') {

                if (weight <= 60) {
                    excess_baggege_fee = (weight - (20 + 10)) * 500;
                }

                else {
                    excess_baggege_fee = (weight - 20) * 500;
                }

            }

            else if (frequent_traveller == 'N' || frequent_traveller == 'n') {
                excess_baggege_fee = (weight - 20) * 500;
            }

            else {
                System.out.println("Invailed Input!");
            }

        }

        else {
            System.out.println("Invailed input!");
        }

        double excess_baggege_fee_new = 0;

        if (connecting_Flight == 'Y' || connecting_Flight == 'y') {
            if (excess_baggege_fee > 5000) {
                excess_baggege_fee_new = (excess_baggege_fee) - (excess_baggege_fee * 0.15);
            }

            else {
                excess_baggege_fee_new = excess_baggege_fee;
            }

        }

        else if (connecting_Flight == 'N' || connecting_Flight == 'n') {
            excess_baggege_fee_new = excess_baggege_fee;
        }

        else {
            System.out.println("Invailed input!");
        }

        if (excess_baggege_fee_new <= 20000) {
            System.out.println("Your excess baggege fee : " + excess_baggege_fee_new);
        }

        else if (excess_baggege_fee_new > 20000) {
            System.out.println("Your excess baggege fee : " + "20000");
        }

        input.close();
    }

}
