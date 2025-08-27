
package prelim.exam;

import java.util.Scanner;
public class PrelimExam {

       public static void main(String[] args) {
           Scanner input = new Scanner(System.in);
           System.out.print("Enter price of item: ");
           double price = input.nextDouble();
           
           System.out.print("Enter quantity: ");
           int quantity = input.nextInt();
           
           double total = price * quantity;
           
           System.out.println("Total amount: " + total);
           input.close();
        }
    
}
